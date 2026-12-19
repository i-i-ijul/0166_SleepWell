package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.ReportApiService
import com.example.projectakhir.modeldata.ReportResponse
import retrofit2.Response

interface RepositoriDataReport {

    suspend fun getWeeklyReport(
        startDate: String,
        endDate: String
    ): Response<ReportResponse>
}

class JaringanRepositoriDataReport(
    private val serviceApiReport: ReportApiService
) : RepositoriDataReport {

    override suspend fun getWeeklyReport(
        startDate: String,
        endDate: String
    ): Response<ReportResponse> =
        serviceApiReport.getWeeklyReport(startDate, endDate)
}
