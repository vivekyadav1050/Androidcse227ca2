package com.example.ca2aandroidcse227

data class NewsResponse(
    val pagination: Pagination?,
    val data: List<NewsArticle>?
)

data class Pagination(
    val limit: Int,
    val offset: Int,
    val count: Int,
    val total: Int
)

data class NewsArticle(
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val source: String?,
    val category: String?,
    val language: String?,
    val country: String?,
    val published_at: String?
)
