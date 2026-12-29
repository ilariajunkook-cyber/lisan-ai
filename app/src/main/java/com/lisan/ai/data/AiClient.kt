package com.lisan.ai.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class AiClient {
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    suspend fun synthesizeSpeech(
        baseUrl: String,
        apiKey: String,
        model: String,
        voice: String,
        format: String,
        text: String,
        speed: Float = 1f
    ): Result<ByteArray> = withContext(Dispatchers.IO) {
        runCatching {
            val url = baseUrl.trim().trimEnd('/') + "/audio/speech"
            val payload = buildJsonObject {
                put("model", model)
                put("input", text)
                put("voice", voice)
                put("response_format", format)
                if (speed != 1f) put("speed", speed)
            }.toString()
            val builder = Request.Builder()
                .url(url)
                .post(payload.toRequestBody(JSON_MEDIA))
            if (apiKey.isNotBlank()) builder.header("Authorization", "Bearer $apiKey")
            client.newCall(builder.build()).execute().use { resp ->
                val bytes = resp.body?.bytes() ?: ByteArray(0)
                if (!resp.isSuccessful) {
                    throw IllegalStateException("HTTP ${resp.code}: ${String(bytes).take(300)}")
                }
                if (bytes.isEmpty()) throw IllegalStateException("empty audio")
                val contentType = resp.header("Content-Type") ?: ""
                if (contentType.contains("json") || contentType.contains("text/plain")) {
                    throw IllegalStateException(String(bytes).take(300))
                }
                bytes
            }
        }
    }

    suspend fun chatCompletion(
        baseUrl: String,
        apiKey: String,
        model: String,
        messages: List<Pair<String, String>>
    ): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val url = baseUrl.trim().trimEnd('/') + "/chat/completions"
            val payload = buildJsonObject {
                put("model", model)
                put("temperature", 0.7)
                putJsonArray("messages") {
                    messages.forEach { (role, content) ->
                        addJsonObject {
                            put("role", role)
                            put("content", content)
                        }
                    }
                }
            }.toString()
            val builder = Request.Builder()
                .url(url)
                .post(payload.toRequestBody(JSON_MEDIA))
            if (apiKey.isNotBlank()) builder.header("Authorization", "Bearer $apiKey")
            client.newCall(builder.build()).execute().use { resp ->
                val bodyText = resp.body?.string() ?: ""
                if (!resp.isSuccessful) {
                    throw IllegalStateException("HTTP ${resp.code}: ${bodyText.take(300)}")
                }
                val root = Json.parseToJsonElement(bodyText).jsonObject
                val content = root["choices"]?.jsonArray?.firstOrNull()?.jsonObject
                    ?.get("message")?.jsonObject
                    ?.get("content")?.jsonPrimitive?.contentOrNull
                    ?: throw IllegalStateException("unexpected response: ${bodyText.take(200)}")
                content
            }
        }
    }

    companion object {
        private val JSON_MEDIA = "application/json; charset=utf-8".toMediaType()
    }
}
