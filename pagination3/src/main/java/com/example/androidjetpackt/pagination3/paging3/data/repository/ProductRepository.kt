package com.example.androidjetpackt.pagination3.paging3.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.androidjetpackt.pagination3.paging3.data.models.Product
import com.example.androidjetpackt.pagination3.paging3.data.paging.ProductPageSource
import com.example.androidjetpackt.pagination3.paging3.data.remote.ProductAPI
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepository @Inject constructor(private val api: ProductAPI) {
     fun loadProducts(): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10, initialLoadSize = 10
            ), pagingSourceFactory = {
                ProductPageSource(api)
            }
        ).flow
    }
}