
package com.example.projectakhir.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataRedemption
import com.example.projectakhir.repositori.RepositoriDataRedemption
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

data class RiwayatUiState(
    val daftarRiwayat: List<DataRedemption> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class RiwayatViewModel(
    private val repositoriDataRedemption: RepositoriDataRedemption
) : ViewModel() {

    var uiStateRiwayat by mutableStateOf(RiwayatUiState())
        private set

    fun getRiwayatRedemption() {
        if (uiStateRiwayat.isLoading) return

        viewModelScope.launch {
            uiStateRiwayat = uiStateRiwayat.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response =
                    repositoriDataRedemption.getRiwayatRedemption()

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        uiStateRiwayat = uiStateRiwayat.copy(
                            daftarRiwayat = body.data,
                            errorMessage = null
                        )
                    } else {
                        uiStateRiwayat = uiStateRiwayat.copy(
                            errorMessage = body?.message
                                ?: "Data riwayat penukaran tidak ditemukan."
                        )
                    }
                } else {
                    uiStateRiwayat = uiStateRiwayat.copy(
                        errorMessage = response.errorBody()?.string()
                            ?: "Gagal mengambil riwayat penukaran."
                    )
                }

            } catch (e: IOException) {
                uiStateRiwayat = uiStateRiwayat.copy(
                    errorMessage = "Terjadi kesalahan jaringan."
                )

            } catch (e: HttpException) {
                uiStateRiwayat = uiStateRiwayat.copy(
                    errorMessage = "Terjadi kesalahan HTTP."
                )

            } catch (e: Exception) {
                uiStateRiwayat = uiStateRiwayat.copy(
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat mengambil riwayat."
                )

            } finally {
                uiStateRiwayat = uiStateRiwayat.copy(
                    isLoading = false
                )
            }
        }
    }
}
