package com.example.projectakhir.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataProduct
import com.example.projectakhir.repositori.RepositoriDataProduct
import com.example.projectakhir.uicontroller.route.DestinasiDetailProduk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailProdukUiState(
    val dataProduk: DataProduct? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class DetailProdukViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriDataProduct: RepositoriDataProduct
) : ViewModel() {

    private val idProduk: Int =
        checkNotNull(savedStateHandle[DestinasiDetailProduk.itemIdArg])

    private val _uiState = MutableStateFlow(DetailProdukUiState())
    val uiState: StateFlow<DetailProdukUiState> = _uiState.asStateFlow()

    init {
        getDetailProduk()
    }

    fun getDetailProduk() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = repositoriDataProduct.getSatuProduct(idProduk)

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        _uiState.value = _uiState.value.copy(
                            dataProduk = body.data,
                            isLoading = false,
                            errorMessage = null
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = body?.message
                                ?: "Gagal mengambil detail produk."
                        )
                    }
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Gagal mengambil detail produk: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat mengambil detail produk."
                )
            }
        }
    }
}
