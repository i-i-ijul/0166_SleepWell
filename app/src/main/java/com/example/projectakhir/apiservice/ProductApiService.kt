
package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.ProductRequest
import com.example.projectakhir.modeldata.ProductResponse
import com.example.projectakhir.modeldata.ProductDetailResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApiService {

    @GET("products")
    suspend fun getProduct(): Response<ProductResponse>

    @POST("products")
    suspend fun postProduct(
        @Body dataProduct: ProductRequest
    ): Response<Void>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): Response<ProductDetailResponse>

    @PUT("products/{id}")
    suspend fun putProduct(
        @Path("id") id: Int,
        @Body dataProduct: ProductRequest
    ): Response<Void>

    @DELETE("products/{id}")
    suspend fun deleteProduct(
        @Path("id") id: Int
    ): Response<Void>
}