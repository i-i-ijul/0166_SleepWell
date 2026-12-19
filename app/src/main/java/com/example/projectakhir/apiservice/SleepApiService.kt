
package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.SleepRequest
import com.example.projectakhir.modeldata.SleepResponse
import com.example.projectakhir.modeldata.SleepDetailResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface SleepApiService {

    // Mengambil seluruh catatan tidur user
    @GET("sleep")
    suspend fun getSleep(
    ): Response<SleepResponse>

    // Mengambil detail catatan tidur berdasarkan ID
    @GET("sleep/{id_tidur}")
    suspend fun getSleepById(
        @Path("id_tidur") id_tidur: Int
    ): Response<SleepDetailResponse>

    // Membuat catatan tidur baru
    @POST("sleep")
    suspend fun postSleep(
        @Body dataSleep: SleepRequest
    ): Response<Void>
}
