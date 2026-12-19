
package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataSleep(
    val id_tidur: Int,
    val id_user: Int,
    val sleep_date: String,
    val bedtime: String,
    val wake_time: String,
    val duration_minutes: Int,
    val sleep_category: String,
    val is_warning: Boolean,
    val points_earned: Int
)

@Serializable
data class SleepRequest(
    val sleep_date: String,
    val bedtime: String,
    val wake_time: String
)

@Serializable
data class SleepResponse(
    val success: Boolean,
    val message: String,
    val data: List<DataSleep>
)

@Serializable
data class SleepDetailResponse(
    val success: Boolean,
    val message: String,
    val data: DataSleep
)


data class UIStateSleep(
    val detailSleep: DetailSleep = DetailSleep(),
    val isEntryValid: Boolean = false
)

data class DetailSleep(
    val sleep_date: String = "",
    val bedtime: String = "",
    val wake_time: String = ""
)

fun DetailSleep.toSleepRequest(): SleepRequest = SleepRequest(
    sleep_date = sleep_date,
    bedtime = bedtime,
    wake_time = wake_time
)