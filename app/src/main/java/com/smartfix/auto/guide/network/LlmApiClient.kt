package com.smartfix.auto.guide.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LlmApiClient @Inject constructor(
    private val httpClient: HttpClient,
    private val connectivityChecker: ConnectivityChecker
) {
    companion object {
        // TODO: Configure via build config or remote config
        private const val API_ENDPOINT = "https://api.smartfix-auto.com/v1/qa"
    }

    suspend fun askQuestion(request: LlmRequest): Result<LlmResponse> {
        if (!connectivityChecker.isOnline()) {
            return Result.failure(OfflineException())
        }

        return try {
            val response = httpClient.post(API_ENDPOINT) {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            Result.success(response.body<LlmResponse>())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun isAvailable(): Boolean = connectivityChecker.isOnline()
}

class OfflineException : Exception("オフラインのため質問に回答できません")
