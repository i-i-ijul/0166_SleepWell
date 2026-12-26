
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

    fun getWeeklyReport() {
        val startDate = uiStateReport.startDate
        val endDate = uiStateReport.endDate

        if (startDate.isBlank() || endDate.isBlank()) {
            uiStateReport = uiStateReport.copy(
                errorMessage = "Tanggal awal dan akhir wajib dipilih."
            )
            return
        }

        if (startDate > endDate) {
            uiStateReport = uiStateReport.copy(
                errorMessage = "Tanggal awal tidak boleh melebihi tanggal akhir."
            )
            return
        }

        if (uiStateReport.isLoading) return

        viewModelScope.launch {
            uiStateReport = uiStateReport.copy(
                isLoading = true,
                errorMessage = null,
                dataReport = null
            )

            try {
                val response = repositoriDataReport.getWeeklyReport(
                    startDate = startDate,
                    endDate = endDate
                )

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        uiStateReport = uiStateReport.copy(
                            dataReport = body.data
                        )
                    } else {
                        uiStateReport = uiStateReport.copy(
                            errorMessage = body?.message
                                ?: "Data laporan tidak ditemukan."
                        )
                    }
                } else {
                    uiStateReport = uiStateReport.copy(
                        errorMessage = response.errorBody()?.string()
                            ?: "Gagal mengambil laporan tidur."
                    )
                }
            } catch (e: IOException) {
                uiStateReport = uiStateReport.copy(
                    errorMessage = "Terjadi kesalahan jaringan."
                )
            } catch (e: HttpException) {
                uiStateReport = uiStateReport.copy(
                    errorMessage = "Terjadi kesalahan HTTP."
                )
            } catch (e: Exception) {
                uiStateReport = uiStateReport.copy(
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat mengambil laporan."
                )
            } finally {
                uiStateReport = uiStateReport.copy(
                    isLoading = false
                )
            }
        }
    }
}
