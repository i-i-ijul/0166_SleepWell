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


class JaringanRepositoriDataSleep(
    private val serviceApiSleep: SleepApiService
) : RepositoriDataSleep {

    override suspend fun getDataSleep(): Response<SleepResponse> =
        serviceApiSleep.getSleep()

    override suspend fun postDataSleep(
        dataSleep: SleepRequest
    ): Response<Void> =
        serviceApiSleep.postSleep(dataSleep)

    override suspend fun getSatuSleep(
        id: Int
    ): Response<SleepDetailResponse> =
        serviceApiSleep.getSleepById(id)
}
