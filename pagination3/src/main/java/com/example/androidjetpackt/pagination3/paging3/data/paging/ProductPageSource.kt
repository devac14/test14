package com.example.androidjetpackt.pagination3.paging3.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.androidjetpackt.pagination3.paging3.data.models.Product
import com.example.androidjetpackt.pagination3.paging3.data.remote.ProductAPI

class ProductPageSource(
    private val productApi: ProductAPI
) : PagingSource<Int, Product>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Product> {
        return try {
            val skip = params.key ?: 0
            val limit = params.loadSize

            val response = productApi.getProducts(limit, skip)

            LoadResult.Page(
                data = response.products,
                prevKey = if (skip==0) null else skip - limit,
                nextKey =  if (skip + response.products.size >= response.total){
                    null
                } else {
                    skip + response.products.size
                }
            )

        } catch (e : Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return null
    }

}