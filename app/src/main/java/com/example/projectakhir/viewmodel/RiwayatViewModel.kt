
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

}
