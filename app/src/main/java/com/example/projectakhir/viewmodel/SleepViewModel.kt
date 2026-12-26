
package com.example.projectakhir.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.projectakhir.modeldata.DetailSleep
import com.example.projectakhir.modeldata.UIStateSleep
import com.example.projectakhir.modeldata.toSleepRequest
import com.example.projectakhir.repositori.RepositoriDataSleep
import retrofit2.HttpException
import java.io.IOException

class SleepViewModel(
    private val repositoriDataSleep: RepositoriDataSleep
) : ViewModel() {

    var uiStateSleep by mutableStateOf(UIStateSleep())
        private set

    var isSaving by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    private fun validasiInput(
        uiState: DetailSleep = uiStateSleep.detailSleep
    ): Boolean {
        return with(uiState) {
            sleep_date.isNotBlank() &&
                    bedtime.isNotBlank() &&
                    wake_time.isNotBlank()
        }
    }

    fun updateUiState(detailSleep: DetailSleep) {
        uiStateSleep = UIStateSleep(
            detailSleep = detailSleep,
            isEntryValid = validasiInput(detailSleep)
        )
        errorMessage = null
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun addSleep(): Boolean {
        if (!validasiInput()) return false
        if (isSaving) return false

        isSaving = true
        errorMessage = null

        return try {
            val response = repositoriDataSleep.postDataSleep(
                uiStateSleep.detailSleep.toSleepRequest()
            )

            if (response.isSuccessful) {
                println("Berhasil menambahkan catatan tidur.")
                true
            } else {
                errorMessage = response.errorBody()?.string()
                    ?: "Gagal menyimpan catatan tidur."
                false
            }
        } catch (e: IOException) {
            errorMessage = "Terjadi kesalahan jaringan."
            false
        } catch (e: HttpException) {
            errorMessage = "Terjadi kesalahan HTTP."
            false
        } catch (e: Exception) {
            errorMessage = e.message ?: "Terjadi kesalahan."
            false
        } finally {
            isSaving = false
        }
    }
}
