
package com.example.projectakhir.repositori

import com.example.projectakhir.apiservice.ProductApiService
import com.example.projectakhir.modeldata.ProductRequest
import com.example.projectakhir.modeldata.ProductResponse
import com.example.projectakhir.modeldata.ProductDetailResponse
import retrofit2.Response

interface RepositoriDataProduct {

    suspend fun getDataProduct(): Response<ProductResponse>

    suspend fun postDataProduct(
        dataProduct: ProductRequest
    ): Response<Void>

    suspend fun getSatuProduct(
        id: Int
    ): Response<ProductDetailResponse>

    suspend fun editSatuProduct(
        id: Int,
        dataProduct: ProductRequest
    ): Response<Void>

    suspend fun hapusSatuProduct(
        id: Int
    ): Response<Void>
}