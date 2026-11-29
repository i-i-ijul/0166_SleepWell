package com.example.sleepwell.data

import android.content.Context
import java.io.File

class AuthRepository(private val api: Api = Net.api) {
    suspend fun login(email: String, pw: String) =
        call { api.login(mapOf("email" to email, "password" to pw)) }.onSuccess { Session.save(it.token, it.refresh_token) }

}
