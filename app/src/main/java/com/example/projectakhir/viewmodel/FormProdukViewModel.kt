package com.example.projectakhir.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.ProductRequest
import com.example.projectakhir.repositori.RepositoriDataProduct
import com.example.projectakhir.uicontroller.route.DestinasiFormProduk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FormProdukUiState(
    val namaProduk: String = "",
    val deskripsi: String = "",
    val kategori: String = "",
    val poin: String = "",
    val stok: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class FormProdukViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriDataProduct: RepositoriDataProduct
) : ViewModel() {

    private val idProduk: Int? =
        savedStateHandle[DestinasiFormProduk.itemIdArg]

    val isEditMode: Boolean
        get() = idProduk != null

    private val _uiState = MutableStateFlow(FormProdukUiState())
    val uiState: StateFlow<FormProdukUiState> = _uiState.asStateFlow()

    init {
        if (idProduk != null) {
            getDetailProduk(idProduk)
        }
    }

    fun onNamaProdukChange(value: String) {
        _uiState.value = _uiState.value.copy(
            namaProduk = value,
            errorMessage = null
        )
    }

    fun onDeskripsiChange(value: String) {
        _uiState.value = _uiState.value.copy(
            deskripsi = value,
            errorMessage = null
        )
    }

    fun onKategoriChange(value: String) {
        _uiState.value = _uiState.value.copy(
            kategori = value,
            errorMessage = null
        )
    }

    fun onPoinChange(value: String) {
        _uiState.value = _uiState.value.copy(
            poin = value,
            errorMessage = null
        )
    }

    fun onStokChange(value: String) {
        _uiState.value = _uiState.value.copy(
            stok = value,
            errorMessage = null
        )
    }

    private fun getDetailProduk(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = repositoriDataProduct.getSatuProduct(id)

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        val produk = body.data

                        _uiState.value = _uiState.value.copy(
                            namaProduk = produk.product_name,
                            deskripsi = produk.description,
                            kategori = produk.category,
                            poin = produk.points_required.toString(),
                            stok = produk.stock.toString(),
                            isLoading = false
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = body?.message
                                ?: "Gagal mengambil data produk."
                        )
                    }
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Gagal mengambil produk: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat mengambil produk."
                )
            }
        }
    }
}
