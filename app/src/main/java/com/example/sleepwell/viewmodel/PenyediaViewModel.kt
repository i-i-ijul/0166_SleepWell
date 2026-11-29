package com.example.sleepwell.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sleepwell.data.*

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { AuthViewModel(AuthRepository()) }
        initializer { SleepViewModel(AuthRepository(), SleepRepository()) }
        initializer { ReportViewModel(SleepRepository(), ReportFileStore(aplikasi())) }
        initializer { ShopViewModel(AuthRepository(), ShopRepository()) }
        initializer { HistoryViewModel(ShopRepository()) }
    }
}

fun CreationExtras.aplikasi(): Application = this[APPLICATION_KEY] as Application
