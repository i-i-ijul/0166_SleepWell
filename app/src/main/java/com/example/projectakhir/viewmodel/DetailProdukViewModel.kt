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

