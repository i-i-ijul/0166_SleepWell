
package com.example.projectakhir.apiservice

import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val tokenManager: TokenManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val request = chain.request()
        val path = request.url.encodedPath

        // Login dan register merupakan endpoint publik.
        val isPublicEndpoint =
            path.endsWith("/login") ||
                    path.endsWith("/register")

        val requestBuilder = request.newBuilder()

        if (!isPublicEndpoint) {
            val token = runBlocking {
                tokenManager.getToken()
            }

            if (!token.isNullOrBlank()) {
                requestBuilder.header(
                    "Authorization",
                    "Bearer $token"
                )
            }
        }

        return chain.proceed(requestBuilder.build())
    }
}
