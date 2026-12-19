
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

    // Mengambil seluruh produk
    @GET("products")
    suspend fun getProduct(): Response<ProductResponse>

    // Mengambil detail produk berdasarkan ID
    @GET("products/{id_product}")
    suspend fun getProductById(
        @Path("id_product") id_product: Int
    ): Response<ProductDetailResponse>

    // Menambahkan produk baru
    @POST("products")
    suspend fun postProduct(
        @Body dataProduct: ProductRequest
    ): Response<Void>

}
