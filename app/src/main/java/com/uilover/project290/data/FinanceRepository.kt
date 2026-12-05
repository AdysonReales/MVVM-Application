package com.uilover.project290.data
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object FinanceRepository {
    // 10.0.2.2 reaches the host from the Android emulator.
    private const val baseUrl = "http://10.0.2.2:3000/transactions"
    suspend fun load(): JSONArray = withContext(Dispatchers.IO) {
        val c = URL(baseUrl).openConnection() as HttpURLConnection
        try {
            c.connectTimeout = 5000; c.readTimeout = 5000
            check(c.responseCode == 200)
            JSONArray(c.inputStream.bufferedReader().use { it.readText() })
        } finally { c.disconnect() }
    }
    suspend fun add(type: String, category: String, note: String, cents: Long) = withContext(Dispatchers.IO) {
        val c = URL(baseUrl).openConnection() as HttpURLConnection
        try {
            c.requestMethod = "POST"; c.connectTimeout = 5000; c.readTimeout = 5000; c.doOutput = true
            c.setRequestProperty("Content-Type", "application/json")
            val body = JSONObject().put("type", type).put("category", category).put("note", note).put("cents", cents)
            c.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            check(c.responseCode == 201)
        } finally { c.disconnect() }
    }
}
