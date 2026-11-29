package com.example.sleepwell.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.sleepwell.data.ShopRepository
import com.example.sleepwell.data.Trx

class HistoryViewModel(private val shop: ShopRepository) : BaseViewModel() {
    var history by mutableStateOf(listOf<Trx>())
    fun loadHistory() = exec({ shop.history() }) { history = it }
}