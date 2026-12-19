package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataRedemption(
    val id_transaksi: Int,
    val id_user: Int,
    val id_product: Int,
    val status: String,
    val points_spent: Int
)

@Serializable
data class RedemptionRequest(
    val id_product: Int
)

@Serializable
data class UpdateRedemptionStatusRequest(
    val status: String
)

@Serializable
data class RedemptionResponse(
    val success: Boolean,
    val message: String,
    val data: List<DataRedemption>
)

@Serializable
data class RedemptionDetailResponse(
    val success: Boolean,
    val message: String,
    val data: DataRedemption
)
