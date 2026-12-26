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

    fun loadHome() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                // Mengambil profil terbaru dari backend
                val profileResponse = repositoriDataUser.getMe()

                if (profileResponse.isSuccessful) {
                    val profileBody = profileResponse.body()

                    if (profileBody != null && profileBody.success) {
                        val user = profileBody.data

                        // Memperbarui data pengguna di DataStore
                        tokenManager.saveUser(user)

                        // Mengambil catatan tidur
                        val response = repositoriDataSleep.getDataSleep()

                        if (response.isSuccessful) {
                            val body = response.body()

                            if (body != null && body.success) {
                                val latestSleep = body.data
                                    .filter { it.id_user == user.id_user }
                                    .maxByOrNull { it.sleep_date }

                                _uiState.value = HomeUiState(
                                    user = user,
                                    latestSleep = latestSleep
                                )
                            } else {
                                _uiState.value = HomeUiState(
                                    user = user,
                                    errorMessage = body?.message
                                        ?: "Gagal mengambil catatan tidur."
                                )
                            }
                        } else {
                            _uiState.value = HomeUiState(
                                user = user,
                                errorMessage = "Gagal mengambil catatan tidur."
                            )
                        }
                    } else {
                        _uiState.value = HomeUiState(
                            errorMessage = profileBody?.message
                                ?: "Gagal mengambil data pengguna."
                        )
                    }
                } else {
                    _uiState.value = HomeUiState(
                        errorMessage = "Gagal mengambil data pengguna."
                    )
                }

            } catch (e: IOException) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Terjadi kesalahan jaringan."
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat memuat Home."
                )
            } finally {
                _uiState.value = _uiState.value.copy(
                    isLoading = false
                )
            }
        }
    }
}