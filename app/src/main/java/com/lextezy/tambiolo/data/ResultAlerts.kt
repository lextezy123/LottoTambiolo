package com.lextezy.tambiolo.data

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.lextezy.tambiolo.MainActivity
import com.lextezy.tambiolo.R
import com.lextezy.tambiolo.TambioloApplication
import com.lextezy.tambiolo.ui.i18n.stringsFor
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit

/**
 * Result and jackpot alerts. About once an hour, while alerts are on, the phone checks the
 * results files and shows one notification listing any draws it hasn't seen yet.
 * Everything happens on the phone: no account, no push server.
 */
object ResultAlerts {
    private const val CHANNEL_ID = "results"
    private const val WORK_NAME = "results-check"
    private const val NOTIFICATION_ID = 1001
    private const val JACKPOT_CHANNEL_ID = "jackpots"
    private const val JACKPOT_NOTIFICATION_ID = 1002

    fun canNotify(context: Context): Boolean =
        Build.VERSION.SDK_INT < 33 ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    /** Runs the hourly check while result alerts or any jackpot alert is on, and stops it otherwise. */
    suspend fun sync(context: Context, prefs: AppPrefs) {
        if (prefs.alertsEnabled.first() || prefs.jackpotLimits.first().isNotEmpty()) schedule(context) else cancel(context)
    }

    private fun schedule(context: Context) {
        val request = PeriodicWorkRequestBuilder<ResultsCheckWorker>(1, TimeUnit.HOURS)
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()
        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.KEEP, request)
    }

    private fun cancel(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }

    fun showResults(context: Context, text: AlertText, channelName: String) =
        show(context, text, CHANNEL_ID, channelName, NOTIFICATION_ID)

    fun showJackpots(context: Context, text: AlertText, channelName: String) =
        show(context, text, JACKPOT_CHANNEL_ID, channelName, JACKPOT_NOTIFICATION_ID)

    private fun show(context: Context, text: AlertText, channelId: String, channelName: String, notificationId: Int) {
        if (!canNotify(context) || text.lines.isEmpty()) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(
            NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_DEFAULT)
        )
        val open = Intent(context, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val pending = PendingIntent.getActivity(
            context, 0, open, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        // Results usually land between 10 PM and early morning. Never make a sound while people sleep.
        val hour = manilaNow().hour
        val quiet = hour >= 22 || hour < 7
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_stat_tambiolo)
            .setContentTitle(text.title)
            .setContentText(text.lines.first())
            .setStyle(NotificationCompat.BigTextStyle().bigText(text.lines.joinToString("\n")))
            .setContentIntent(pending)
            .setAutoCancel(true)
            .setSilent(quiet)
            .build()
        try {
            NotificationManagerCompat.from(context).notify(notificationId, notification)
        } catch (e: SecurityException) {
            // Permission was taken away between the check and the call; nothing to do.
        }
    }
}

class ResultsCheckWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val app = applicationContext as? TambioloApplication ?: return Result.success()
        val prefs = app.prefs
        val resultsOn = prefs.alertsEnabled.first()
        val limits = prefs.jackpotLimits.first()
        if (!resultsOn && limits.isEmpty()) return Result.success()

        val lotto = try {
            app.results.refresh().draws
        } catch (e: Exception) {
            return Result.retry()
        }
        val today = manilaNow().toLocalDate()
        if (limits.isNotEmpty()) {
            val check = checkJackpots(lotto, limits, prefs.jackpotAbove.first(), today)
            if (check.announce.isNotEmpty()) {
                val s = stringsFor(prefs.language.first())
                ResultAlerts.showJackpots(applicationContext, jackpotText(check.announce, s), s.jackpotChannel)
            }
            prefs.setJackpotAbove(check.above)
        }
        if (!resultsOn) return Result.success()

        // Null when the download failed; the lotto results are still worth announcing.
        val digits = runCatching { app.results.refreshDigits().draws }.getOrNull()

        val seen = prefs.seenDraws.first()
        if (seen != null) {
            val fresh = findNewResults(lotto, digits.orEmpty(), seen, prefs.alertGames.first(), today)
            if (!fresh.isEmpty) {
                val s = stringsFor(prefs.language.first())
                ResultAlerts.showResults(applicationContext, alertText(fresh, prefs.combos.first(), s), s.alertChannel)
            }
        }
        // First run just records what exists, so turning alerts on never announces old draws.
        // Without fresh digits, keep the old keys, or the next run would announce those draws again.
        val keys = recentKeys(lotto, digits.orEmpty(), today)
        prefs.setSeenDraws(if (digits == null) keys + seen.orEmpty() else keys)
        return Result.success()
    }
}
