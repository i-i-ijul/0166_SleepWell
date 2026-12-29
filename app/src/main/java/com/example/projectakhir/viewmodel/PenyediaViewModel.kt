
package com.example.projectakhir.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.projectakhir.repositori.AplikasiSleepWell

fun CreationExtras.aplikasiSleepWell(): AplikasiSleepWell =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
            as AplikasiSleepWell)

object PenyediaViewModel {
    @RequiresApi(Build.VERSION_CODES.O)
    val Factory = viewModelFactory {
        initializer {
            LoginViewModel(
                repositoriDataUser = aplikasiSleepWell()
                    .container.repositoriDataUser,
                tokenManager = aplikasiSleepWell()
                    .container.tokenManager
            )
        }
        initializer {
            LogoutViewModel(
                repositoriDataUser = aplikasiSleepWell()
                    .container.repositoriDataUser,
                tokenManager = aplikasiSleepWell()
                    .container.tokenManager
            )
        }
        initializer {
            RegisterViewModel(
                repositoriDataAccount = aplikasiSleepWell()
                    .container.repositoriDataUser
            )
        }
        initializer {
            SleepViewModel(
                repositoriDataSleep = aplikasiSleepWell()
                    .container.repositoriDataSleep
            )
        }
        initializer {
            DetailSleepViewModel(
                savedStateHandle = createSavedStateHandle(),
                repositoriDataSleep = aplikasiSleepWell()
                    .container.repositoriDataSleep
            )
        }
        initializer {
            AdminViewModel(
                repositoriDataProduct = aplikasiSleepWell()
                    .container.repositoriDataProduct
            )
        }
        initializer {
            ProdukViewModel(
                repositoriDataProduct = aplikasiSleepWell()
                    .container.repositoriDataProduct
            )
        }
        initializer {
            DetailProdukViewModel(
                savedStateHandle = createSavedStateHandle(),
                repositoriDataProduct = aplikasiSleepWell()
                    .container.repositoriDataProduct
            )
        }
        initializer {
            FormProdukViewModel(
                savedStateHandle = createSavedStateHandle(),
                repositoriDataProduct = aplikasiSleepWell()
                    .container.repositoriDataProduct
            )
        }
        initializer {
            AdminTransaksiViewModel(
                repositoriDataRedemption = aplikasiSleepWell()
                    .container.repositoriDataRedemption
            )
        }
        initializer {
            RedemptionViewModel(
                repositoriDataRedemption = aplikasiSleepWell()
                    .container.repositoriDataRedemption,

                tokenManager =
                    aplikasiSleepWell().container.tokenManager,

                repositoriDataUser =
                    aplikasiSleepWell().container.repositoriDataUser
            )
        }
        initializer {
            ReportViewModel(
                repositoriDataReport = aplikasiSleepWell()
                    .container.repositoriDataReport
            )
        }
        initializer {
            RiwayatViewModel(
                repositoriDataRedemption = aplikasiSleepWell()
                    .container.repositoriDataRedemption
            )
        }
        initializer {
            HomeViewModel(
                tokenManager = aplikasiSleepWell()
                    .container.tokenManager,
                repositoriDataUser = aplikasiSleepWell()
                    .container.repositoriDataUser,
                repositoriDataSleep = aplikasiSleepWell()
                    .container.repositoriDataSleep
            )
        }
    }
}
