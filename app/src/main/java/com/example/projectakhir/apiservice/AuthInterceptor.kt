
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

        val isPublicEndpoint =
            path.endsWith("/login") ||
                    path.endsWith("/register") ||
                    path.endsWith("/refresh")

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
