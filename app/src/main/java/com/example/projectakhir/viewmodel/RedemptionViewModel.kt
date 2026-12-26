
package com.example.projectakhir.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataUser
import com.example.projectakhir.modeldata.RedemptionRequest
import com.example.projectakhir.repositori.RepositoriDataRedemption
import com.example.projectakhir.repositori.RepositoriDataUser
import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.launch
import java.io.IOException

data class RedemptionUiState(
    val user: DataUser? = null,
    val isLoadingUser: Boolean = false,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val userErrorMessage: String? = null
)

class RedemptionViewModel(
    private val repositoriDataRedemption: RepositoriDataRedemption,
    private val tokenManager: TokenManager,
    private val repositoriDataUser: RepositoriDataUser
) : ViewModel() {

    var uiStateRedemption by mutableStateOf(RedemptionUiState())
        private set

    init {
        loadUser()
    }

    fun loadUser() {
        viewModelScope.launch {
            // Tampilkan data pengguna yang tersimpan terlebih dahulu.
            val cachedUser = tokenManager.getUser()

            uiStateRedemption = uiStateRedemption.copy(
                user = cachedUser,
                isLoadingUser = true,
                userErrorMessage = null
            )

            refreshUserProfile()
        }
    }
}
