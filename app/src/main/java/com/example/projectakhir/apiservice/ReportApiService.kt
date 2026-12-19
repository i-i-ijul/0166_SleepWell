
package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.ReportResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ReportApiService {

    // Mengambil laporan tidur mingguan
    @GET("reports/weekly")
    suspend fun getWeeklyReport(
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<ReportResponse>
}
