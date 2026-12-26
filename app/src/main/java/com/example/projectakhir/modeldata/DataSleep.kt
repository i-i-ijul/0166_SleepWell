package com.example.projectakhir.modeldata

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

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

@RequiresApi(Build.VERSION_CODES.O)
fun DetailSleep.toSleepRequest(): SleepRequest {

    val tanggalTidur = LocalDate.parse(sleep_date)

    val waktuTidur = LocalTime.parse(bedtime)
    val waktuBangun = LocalTime.parse(wake_time)

    val tanggalBangun = if (waktuBangun <= waktuTidur) {
        tanggalTidur.plusDays(1)
    } else {
        tanggalTidur
    }

    val zonaWaktu = ZoneId.systemDefault()

    val formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME

    val bedtimeISO = tanggalTidur
        .atTime(waktuTidur)
        .atZone(zonaWaktu)
        .format(formatter)

    val wakeTimeISO = tanggalBangun
        .atTime(waktuBangun)
        .atZone(zonaWaktu)
        .format(formatter)

    return SleepRequest(
        sleep_date = sleep_date,
        bedtime = bedtimeISO,
        wake_time = wakeTimeISO
    )
}
