
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataRedemption
import com.example.projectakhir.modeldata.UpdateRedemptionStatusRequest
import com.example.projectakhir.repositori.RepositoriDataRedemption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AdminTransaksiUiState(
    val daftarTransaksi: List<DataRedemption> = emptyList(),
    val isLoading: Boolean = false,
    val isUpdating: Boolean = false,
    val transaksiSedangDiupdate: Int? = null,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AdminTransaksiViewModel(
    private val repositoriDataRedemption: RepositoriDataRedemption
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminTransaksiUiState())
    val uiState: StateFlow<AdminTransaksiUiState> = _uiState.asStateFlow()

    init {
        getDataTransaksi()
    }

    fun getDataTransaksi() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = repositoriDataRedemption.getDataRedemption()

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        _uiState.value = _uiState.value.copy(
                            daftarTransaksi = body.data,
                            isLoading = false,
                            errorMessage = null
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = body?.message
                                ?: "Gagal mengambil data transaksi."
                        )
                    }
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Gagal mengambil transaksi: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat mengambil transaksi."
                )
            }
        }
    }

    fun selesaikanTransaksi(idTransaksi: Int) {
        if (_uiState.value.isUpdating) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isUpdating = true,
                transaksiSedangDiupdate = idTransaksi,
                errorMessage = null,
                successMessage = null
            )

            try {
                val dataStatus = UpdateRedemptionStatusRequest(
                    status = "Selesai"
                )

                val response = repositoriDataRedemption.editStatusRedemption(
                    id = idTransaksi,
                    dataStatus = dataStatus
                )

                if (response.isSuccessful) {
                    _uiState.value = _uiState.value.copy(
                        isUpdating = false,
                        transaksiSedangDiupdate = null,
                        successMessage = "Transaksi #$idTransaksi berhasil diselesaikan."
                    )

                    getDataTransaksi()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isUpdating = false,
                        transaksiSedangDiupdate = null,
                        errorMessage = "Gagal memperbarui status: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isUpdating = false,
                    transaksiSedangDiupdate = null,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat memperbarui status."
                )
            }
        }
    }

    fun resetMessage() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}
