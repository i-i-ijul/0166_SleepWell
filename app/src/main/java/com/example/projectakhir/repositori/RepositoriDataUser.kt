
package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.UserApiService
import com.example.projectakhir.modeldata.RegisterRequest
import com.example.projectakhir.modeldata.LoginRequest
import com.example.projectakhir.modeldata.LoginResponse
import retrofit2.Response

interface RepositoriDataUser {

    suspend fun postRegister(
        dataRegister: RegisterRequest
    ): Response<Void>

    suspend fun postLogin(
        dataLogin: LoginRequest
    ): Response<LoginResponse>
}

