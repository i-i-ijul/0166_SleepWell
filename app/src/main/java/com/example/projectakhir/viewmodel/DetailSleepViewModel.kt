package com.example.projectakhir.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataSleep
import com.example.projectakhir.repositori.RepositoriDataSleep
import com.example.projectakhir.uicontroller.route.DestinasiDetailSleep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailSleepUiState(
    val isLoading: Boolean = false,
    val detailSleep: DataSleep? = null,
    val isError: Boolean = false,
    val errorMessage: String? = null
)
}