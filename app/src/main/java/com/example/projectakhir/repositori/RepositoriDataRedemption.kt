
package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.RedemptionApiService
import com.example.projectakhir.modeldata.RedemptionRequest
import com.example.projectakhir.modeldata.RedemptionResponse
import com.example.projectakhir.modeldata.UpdateRedemptionStatusRequest
import retrofit2.Response

interface RepositoriDataRedemption {

    // User: menukarkan poin
    suspend fun postRedemption(
        dataRedemption: RedemptionRequest
    ): Response<Void>

    // User: melihat riwayat penukaran
    suspend fun getRiwayatRedemption(): Response<RedemptionResponse>

    // Admin: melihat seluruh transaksi
    suspend fun getDataRedemption(): Response<RedemptionResponse>

    // Admin: mengubah status transaksi
    suspend fun editStatusRedemption(
        id: Int,
        dataStatus: UpdateRedemptionStatusRequest
    ): Response<Void>
}

