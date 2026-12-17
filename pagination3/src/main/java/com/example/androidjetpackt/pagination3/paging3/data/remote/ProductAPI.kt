package com.example.androidjetpackt.pagination3.paging3.data.remote

import com.example.androidjetpackt.pagination3.paging3.data.models.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductAPI {
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int
    ): ProductResponse
}