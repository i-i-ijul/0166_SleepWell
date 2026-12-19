
package com.example.projectakhir.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataProduct(
    val id_product: Int,
    val product_name: String,
    val description: String,
    val category: String,
    val points_required: Int,
    val stock: Int
)

@Serializable
data class ProductRequest(
    val product_name: String,
    val description: String,
    val category: String,
    val points_required: Int,
    val stock: Int
)

@Serializable
data class ProductResponse(
    val success: Boolean,
    val message: String,
    val data: List<DataProduct>
)

@Serializable
data class ProductDetailResponse(
    val success: Boolean,
    val message: String,
    val data: DataProduct
)
