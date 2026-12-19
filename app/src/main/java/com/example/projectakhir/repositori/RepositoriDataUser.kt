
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

class JaringanRepositoriDataUser(
    private val serviceApiUser: UserApiService
) : RepositoriDataUser {

    override suspend fun postRegister(
        dataRegister: RegisterRequest
    ): Response<Void> =
        serviceApiUser.postRegister(dataRegister)

    override suspend fun postLogin(
        dataLogin: LoginRequest
    ): Response<LoginResponse> =
        serviceApiUser.postLogin(dataLogin)
}
