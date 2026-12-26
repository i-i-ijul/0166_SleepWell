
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
}
