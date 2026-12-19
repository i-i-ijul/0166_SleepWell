package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.SleepApiService
import com.example.projectakhir.modeldata.SleepRequest
import com.example.projectakhir.modeldata.SleepResponse
import com.example.projectakhir.modeldata.SleepDetailResponse
import retrofit2.Response

interface RepositoriDataSleep {

    suspend fun getDataSleep(): Response<SleepResponse>

    suspend fun postDataSleep(
        dataSleep: SleepRequest
    ): Response<Void>

    suspend fun getSatuSleep(
        id: Int
    ): Response<SleepDetailResponse>
}
