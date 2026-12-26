package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataProduct
import com.example.projectakhir.repositori.RepositoriDataProduct
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ProdukUiState(
    val daftarProduk: List<DataProduct> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ProdukViewModel(
    private val repositoriDataProduct: RepositoriDataProduct
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProdukUiState())
    val uiState: StateFlow<ProdukUiState> = _uiState.asStateFlow()

    init {
        getDataProduk()
    }
}
