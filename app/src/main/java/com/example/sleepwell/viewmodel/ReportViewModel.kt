package com.example.sleepwell.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.sleepwell.data.Report
import com.example.sleepwell.data.ReportFileStore
import com.example.sleepwell.data.SleepRepository
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

@RequiresApi(Build.VERSION_CODES.O)
class ReportViewModel(private val sleep: SleepRepository, private val files: ReportFileStore) : BaseViewModel() {
    var report by mutableStateOf<Report?>(null)
    var weekStart by mutableStateOf(LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)))

    fun loadReport() = exec({ sleep.weeklyReport(weekStart.toString()) }) { report = it }
    fun shiftWeek(n: Long) { weekStart = weekStart.plusWeeks(n) }
    fun exportReport(r: Report) { msg = "Tersimpan ke file: ${files.save(r)}" }
    fun readReport(): String? = files.read(weekStart.toString())
}
