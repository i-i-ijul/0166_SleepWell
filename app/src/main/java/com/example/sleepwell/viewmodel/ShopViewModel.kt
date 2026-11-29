package com.example.sleepwell.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.sleepwell.data.*

class ShopViewModel(private val auth: AuthRepository, private val shop: ShopRepository) : BaseViewModel() {
    var me by mutableStateOf<User?>(null)
    var products by mutableStateOf(listOf<Product>())
    var pq by mutableStateOf("")

    fun refreshMe() = exec({ auth.me() }) { me = it }
    fun loadProducts() = exec({ shop.products(pq) }) { products = it }
    fun search(text: String) { pq = text; loadProducts() }
    fun redeem(p: Product) = exec({ shop.redeem(p.id_product) }) { msg = it.message; loadProducts(); refreshMe() }
}
