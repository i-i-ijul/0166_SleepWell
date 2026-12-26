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

class DetailSleepViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriDataSleep: RepositoriDataSleep
) : ViewModel() {

    private val idTidur: Int =
        checkNotNull(savedStateHandle[DestinasiDetailSleep.itemIdArg])

    private val _uiState = MutableStateFlow(DetailSleepUiState())
    val uiState: StateFlow<DetailSleepUiState> = _uiState.asStateFlow()

    init {
        getSatuSleep()
    }

    fun getSatuSleep() {
        viewModelScope.launch {
            _uiState.value = DetailSleepUiState(isLoading = true)

            try {
                val response = repositoriDataSleep.getSatuSleep(idTidur)

                if (response.isSuccessful) {
                    val detailResponse = response.body()

                    if (detailResponse != null && detailResponse.success) {
                        _uiState.value = DetailSleepUiState(
                            detailSleep = detailResponse.data
                        )
                    } else {
                        _uiState.value = DetailSleepUiState(
                            isError = true,
                            errorMessage = detailResponse?.message
                        )
                    }
                } else {
                    _uiState.value = DetailSleepUiState(
                        isError = true,
                        errorMessage = response.message()
                    )
                }

            } catch (e: Exception) {
                _uiState.value = DetailSleepUiState(
                    isError = true,
                    errorMessage = e.message
                )
            }
        }
    }
}