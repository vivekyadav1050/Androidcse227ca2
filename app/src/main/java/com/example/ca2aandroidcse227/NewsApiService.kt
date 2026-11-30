package com.example.ca2aandroidcse227

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v1/news")
    fun getNews(
        @Query("access_key") accessKey: String,
        @Query("limit") limit: Int = 10
    ): Call<NewsResponse>
}
