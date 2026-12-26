
package com.example.projectakhir.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataReport
import com.example.projectakhir.repositori.RepositoriDataReport
import java.io.IOException
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class UIStateReport(
    val startDate: String = "",
    val endDate: String = "",
    val dataReport: DataReport? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@RequiresApi(Build.VERSION_CODES.O)
class ReportViewModel(
    private val repositoriDataReport: RepositoriDataReport
) : ViewModel() {

    @RequiresApi(Build.VERSION_CODES.O)
    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE

    @RequiresApi(Build.VERSION_CODES.O)
    private val tanggalHariIni = LocalDate.now()

    @RequiresApi(Build.VERSION_CODES.O)
    private val awalMinggu = tanggalHariIni
        .with(DayOfWeek.MONDAY)

    @RequiresApi(Build.VERSION_CODES.O)
    private val akhirMinggu = tanggalHariIni
        .with(DayOfWeek.SUNDAY)

    var uiStateReport by mutableStateOf(
        UIStateReport(
            startDate = awalMinggu.format(formatter),
            endDate = akhirMinggu.format(formatter)
        )
    )
        private set

    fun updateStartDate(tanggal: String) {
        uiStateReport = uiStateReport.copy(
            startDate = tanggal,
            errorMessage = null
        )
    }

    fun updateEndDate(tanggal: String) {
        uiStateReport = uiStateReport.copy(
            endDate = tanggal,
            errorMessage = null
        )
    }
}
