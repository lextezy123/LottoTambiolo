package com.lextezy.tambiolo.data

import android.app.Activity
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.lextezy.tambiolo.Config
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Google Play one-time "remove ads" purchase. */
class BillingManager(private val context: Context, private val prefs: AppPrefs, private val scope: CoroutineScope) {

    private val _price = MutableStateFlow<String?>(null)
    /** Localized price like "₱59.00", or null until Play answers (or if the product isn't set up yet). */
    val price: StateFlow<String?> = _price

    private var product: ProductDetails? = null

    /** A missing purchase is counted at most once per app start (only touched on the main thread). */
    private var missCounted = false

    private val client: BillingClient = BillingClient.newBuilder(context)
        .setListener { result, purchases ->
            when (result.responseCode) {
                BillingClient.BillingResponseCode.OK -> grant(purchases)
                BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> restore()
            }
        }
        .enableAutoServiceReconnection()
        .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
        .build()

    fun connect() {
        if (client.isReady) return
        client.startConnection(object : BillingClientStateListener {
            override fun onBillingSetupFinished(result: BillingResult) {
                if (result.responseCode != BillingClient.BillingResponseCode.OK) return
                loadProduct()
                restore()
            }
            override fun onBillingServiceDisconnected() = Unit
        })
    }

    private fun loadProduct() {
        val params = QueryProductDetailsParams.newBuilder().setProductList(
            listOf(
                QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(Config.PLUS_PRODUCT_ID)
                    .setProductType(BillingClient.ProductType.INAPP)
                    .build()
            )
        ).build()
        // Billing Library 8+: the callback gets a QueryProductDetailsResult instead of a list.
        client.queryProductDetailsAsync(params) { _, result ->
            product = result.productDetailsList.firstOrNull()
            _price.value = product?.oneTimePurchaseOfferDetails?.formattedPrice
        }
    }

    /** Re-checks purchases: on every return to the app, after reinstalling, and after a refund. */
    fun restore() {
        if (!client.isReady) { connect(); return }
        client.queryPurchasesAsync(
            QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build()
        ) { result, purchases ->
            // Any error means "unknown", so the saved state stays as it is.
            if (result.responseCode == BillingClient.BillingResponseCode.OK && !grant(purchases)) countMiss()
        }
    }

    /** Returns false if the product isn't available (not set up in Play Console yet, or offline). */
    fun buy(activity: Activity): Boolean {
        val details = product
        if (details == null) {
            // Play hadn't answered yet (or was offline at start): ask again so the next tap works.
            if (client.isReady) loadProduct() else connect()
            return false
        }
        val params = BillingFlowParams.newBuilder().setProductDetailsParamsList(
            listOf(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(details).build())
        ).build()
        return when (client.launchBillingFlow(activity, params).responseCode) {
            BillingClient.BillingResponseCode.OK -> true
            BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> { restore(); true }
            else -> false
        }
    }

    /** Turns Plus on if [purchases] contains it. Never turns it off. Returns whether Plus was found. */
    private fun grant(purchases: List<Purchase>?): Boolean {
        val owned = purchases.orEmpty().filter {
            it.purchaseState == Purchase.PurchaseState.PURCHASED && Config.PLUS_PRODUCT_ID in it.products
        }
        if (owned.isEmpty()) return false
        scope.launch { prefs.setAdsRemoved(true) }
        owned.filterNot { it.isAcknowledged }.forEach { p ->
            client.acknowledgePurchase(
                AcknowledgePurchaseParams.newBuilder().setPurchaseToken(p.purchaseToken).build()
            ) { } // If this fails, the next restore() sees it is still unacknowledged and tries again.
        }
        return true
    }

    /**
     * Play answered, but this account doesn't own Plus: refunded, or a different Google account.
     * One empty answer can be a fluke, so Plus only ends after two app starts in a row, both online.
     */
    private fun countMiss() {
        scope.launch {
            if (missCounted || !isOnline()) return@launch
            missCounted = true
            prefs.recordPlusMiss()
        }
    }

    private fun isOnline(): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return false
        return cm.getNetworkCapabilities(cm.activeNetwork)
            ?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
    }
}
