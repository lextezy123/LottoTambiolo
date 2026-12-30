package com.lextezy.tambiolo.data

import android.content.Context
import com.lextezy.tambiolo.Config
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

/** Downloads the results files and keeps copies on the phone so results show offline. */
class ResultsRepository(context: Context) {
    private val lottoFile = File(context.filesDir, "results.json")
    private val digitsFile = File(context.filesDir, "digits.json")
    private val json = Json { ignoreUnknownKeys = true }
    /** The screen and the background check can refresh at the same time; one at a time keeps the files whole. */
    private val lock = Mutex()

    private fun parseLotto(text: String) = json.decodeFromString<ResultsFile>(text).usable()
    private fun parseDigits(text: String) = json.decodeFromString<DigitsFile>(text).usable()

    suspend fun cached(): ResultsFile? = withContext(Dispatchers.IO) {
        if (!lottoFile.exists()) return@withContext null
        runCatching { parseLotto(lottoFile.readText()) }.getOrNull()
    }

    suspend fun refresh(): ResultsFile = withContext(Dispatchers.IO) {
        lock.withLock { download(Config.RESULTS_URL, lottoFile, ::parseLotto) }
    }

    suspend fun cachedDigits(): DigitsFile? = withContext(Dispatchers.IO) {
        if (!digitsFile.exists()) return@withContext null
        runCatching { parseDigits(digitsFile.readText()) }.getOrNull()
    }

    suspend fun refreshDigits(): DigitsFile = withContext(Dispatchers.IO) {
        lock.withLock { download(Config.DIGITS_URL, digitsFile, ::parseDigits) }
    }

    /**
     * Returns the parsed file, downloading it only if it changed since last time.
     * The server's ETag is saved next to the cached copy; when it still matches,
     * the server answers 304 with no body and the cached copy is used.
     * A download that can't be parsed is thrown away, so it never replaces a good copy.
     */
    private fun <T> download(url: String, cache: File, parse: (String) -> T): T {
        val etagFile = File(cache.path + ".etag")
        val conn = URL(url).openConnection() as HttpURLConnection
        try {
            conn.connectTimeout = 15_000
            conn.readTimeout = 20_000
            if (cache.exists() && etagFile.exists()) {
                conn.setRequestProperty("If-None-Match", etagFile.readText())
            }
            val code = conn.responseCode
            if (code == HttpURLConnection.HTTP_NOT_MODIFIED) {
                // A damaged copy must be downloaded in full next time.
                return try { parse(cache.readText()) } catch (e: Exception) { etagFile.delete(); throw e }
            }
            if (code != HttpURLConnection.HTTP_OK) error("Server returned $code")
            val text = conn.inputStream.bufferedReader().use { it.readText() }
            val parsed = parse(text)
            // Write to a temp file first so a dropped connection never leaves a half-written cache.
            val tmp = File(cache.path + ".tmp")
            tmp.writeText(text)
            if (!tmp.renameTo(cache)) cache.writeText(text)
            val etag = conn.getHeaderField("ETag")
            if (etag != null) etagFile.writeText(etag) else etagFile.delete()
            return parsed
        } finally {
            conn.disconnect()
        }
    }
}
