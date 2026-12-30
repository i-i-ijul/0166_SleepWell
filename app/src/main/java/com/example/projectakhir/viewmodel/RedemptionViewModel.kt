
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

    private suspend fun refreshUserProfile(): Boolean {
        return try {
            val response = repositoriDataUser.getMe()
            val body = response.body()

            if (response.isSuccessful && body != null) {
                val user = body.data

                tokenManager.saveUser(user)

                uiStateRedemption = uiStateRedemption.copy(
                    user = user,
                    isLoadingUser = false,
                    userErrorMessage = null
                )

                true
            } else {
                uiStateRedemption = uiStateRedemption.copy(
                    isLoadingUser = false,
                    userErrorMessage = "Gagal memperbarui data pengguna."
                )

                false
            }
        } catch (e: IOException) {
            uiStateRedemption = uiStateRedemption.copy(
                isLoadingUser = false,
                userErrorMessage = "Tidak dapat memperbarui data pengguna. Periksa koneksi internet."
            )

            false
        } catch (e: Exception) {
            uiStateRedemption = uiStateRedemption.copy(
                isLoadingUser = false,
                userErrorMessage = e.message
                    ?: "Terjadi kesalahan saat mengambil data pengguna."
            )

            false
        }
    }

    fun tukarkanProduk(idProduct: Int) {
        if (idProduct <= 0) {
            uiStateRedemption = uiStateRedemption.copy(
                errorMessage = "ID produk tidak valid."
            )
            return
        }

        if (uiStateRedemption.isLoading) return

        viewModelScope.launch {
            uiStateRedemption = uiStateRedemption.copy(
                isLoading = true,
                isSuccess = false,
                successMessage = null,
                errorMessage = null
            )

            try {
                val request = RedemptionRequest(
                    id_product = idProduct
                )

                val response = repositoriDataRedemption.postRedemption(request)

                if (response.isSuccessful) {
                    // Penukaran berhasil. Perbarui saldo poin dari backend.
                    val profileUpdated = refreshUserProfile()

                    uiStateRedemption = uiStateRedemption.copy(
                        isLoading = false,
                        isSuccess = true,
                        successMessage = if (profileUpdated) {
                            "Penukaran produk berhasil!"
                        } else {
                            "Penukaran berhasil, tetapi saldo poin belum dapat diperbarui."
                        },
                        errorMessage = null
                    )
                } else {
                    uiStateRedemption = uiStateRedemption.copy(
                        isLoading = false,
                        errorMessage = response.errorBody()?.string()
                            ?: "Penukaran produk gagal."
                    )
                }

            } catch (e: IOException) {
                uiStateRedemption = uiStateRedemption.copy(
                    isLoading = false,
                    errorMessage = "Terjadi kesalahan jaringan."
                )

            } catch (e: Exception) {
                uiStateRedemption = uiStateRedemption.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat melakukan penukaran."
                )
            }
        }
    }

    fun resetState() {
        uiStateRedemption = uiStateRedemption.copy(
            isLoading = false,
            isSuccess = false,
            successMessage = null,
            errorMessage = null
        )
    }
}
