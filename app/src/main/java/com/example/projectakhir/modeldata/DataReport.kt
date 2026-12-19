package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CategorySummary(
    @SerialName("Kurang")
    val kurang: Int,

    @SerialName("Ideal")
    val ideal: Int,

    @SerialName("Berlebih")
    val berlebih: Int
)
