package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataSleep
import com.example.projectakhir.modeldata.DataUser
import com.example.projectakhir.repositori.RepositoriDataSleep
import com.example.projectakhir.repositori.RepositoriDataUser
import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.IOException

data class HomeUiState(
    val user: DataUser? = null,
    val latestSleep: DataSleep? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class HomeViewModel(
    private val tokenManager: TokenManager,
    private val repositoriDataUser: RepositoriDataUser,
    private val repositoriDataSleep: RepositoriDataSleep
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

}