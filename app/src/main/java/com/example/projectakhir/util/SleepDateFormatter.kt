package com.example.projectakhir.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.time.Instant
import java.time.ZoneId

object SleepDateFormatter {

    private val localeIndonesia = Locale("id", "ID")

    @RequiresApi(Build.VERSION_CODES.O)
    private val dateFormatter = DateTimeFormatter
        .ofPattern("dd MMMM yyyy", localeIndonesia)

    @RequiresApi(Build.VERSION_CODES.O)
    private val dateTimeFormatter = DateTimeFormatter
        .ofPattern("dd MMMM yyyy, HH:mm", localeIndonesia)

    @RequiresApi(Build.VERSION_CODES.O)
    private val timeFormatter = DateTimeFormatter
        .ofPattern("HH:mm", localeIndonesia)

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatDate(date: LocalDate): String {
        return date.format(dateFormatter)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatDateTime(dateTime: LocalDateTime): String {
        return dateTime.format(dateTimeFormatter)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatTime(dateTime: LocalDateTime): String {
        return dateTime.format(timeFormatter)
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun formatDateString(date: String): String {
        return formatDate(LocalDate.parse(date))
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatUtcTimeToLocal(utcDateTime: String): String {
        val localDateTime = Instant.parse(utcDateTime)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()

        return formatTime(localDateTime)
    }
}
