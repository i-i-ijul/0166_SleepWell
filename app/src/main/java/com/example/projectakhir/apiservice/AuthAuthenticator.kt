package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.RefreshTokenRequest
import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class AuthAuthenticator(
    private val tokenManager: TokenManager,
    private val refreshApi: UserApiService
) : Authenticator {

    override fun authenticate(
        route: Route?,
        response: Response
    ): Request? {

        // Mencegah retry tanpa batas
        if (responseCount(response) >= 2) {
            return null
        }

        synchronized(this) {
            return runBlocking {

                val refreshToken = tokenManager.getRefreshToken()
                    ?: return@runBlocking null

                val currentToken = tokenManager.getToken()

                // Jika request lain sudah memperbarui token,
                // gunakan token terbaru tersebut.
                val previousToken = response.request
                    .header("Authorization")
                    ?.removePrefix("Bearer ")

                if (
                    !currentToken.isNullOrBlank() &&
                    currentToken != previousToken
                ) {
                    return@runBlocking response.request
                        .newBuilder()
                        .header("Authorization", "Bearer $currentToken")
                        .build()
                }

                try {
                    val refreshResponse = refreshApi.postRefreshToken(
                        RefreshTokenRequest(refreshToken)
                    )

                    if (refreshResponse.isSuccessful) {
                        val newTokens = refreshResponse.body()
                            ?: return@runBlocking null

                        tokenManager.saveTokens(
                            token = newTokens.token,
                            refreshToken = newTokens.refreshToken
                        )

                        response.request
                            .newBuilder()
                            .header(
                                "Authorization",
                                "Bearer ${newTokens.token}"
                            )
                            .build()

                    } else {
                        null
                    }

                } catch (e: Exception) {
                    null
                }
            }
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var priorResponse = response.priorResponse

        while (priorResponse != null) {
            count++
            priorResponse = priorResponse.priorResponse
        }

        return count
    }
}
