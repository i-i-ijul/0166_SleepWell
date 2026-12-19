package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CategorySummary(
    @SerialName("Kurang")
    val kurang: Int,

    @SerialName("Ideal")
    val ideal: Int,

    @SerialName("Berlebih")
    val berlebih: Int
)

@Serializable
data class DataReport(
    val start_date: String,
    val end_date: String,
    val total_records: Int,
    val total_duration_minutes: Int,
    val average_duration_minutes: Int,
    val average_duration_hours: Double,
    val total_points: Int,
    val category_summary: CategorySummary,
    val sleep_logs: List<DataSleep>
)

@Serializable
data class ReportResponse(
    val success: Boolean,
    val message: String,
    val data: DataReport
)
