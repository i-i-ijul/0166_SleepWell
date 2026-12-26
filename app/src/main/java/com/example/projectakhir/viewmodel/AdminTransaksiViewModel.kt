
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
}
