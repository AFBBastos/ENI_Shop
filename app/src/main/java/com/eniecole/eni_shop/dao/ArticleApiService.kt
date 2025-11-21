package com.eniecole.eni_shop.dao

import com.eniecole.eni_shop.bo.Article
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Path

interface ArticleApiService {

    @GET("products")
    suspend fun getAllArticle() : List<Article>

    @GET("products/{id}")
    suspend fun getArticleById(@Path("id")id : String) : Article?

    @GET("product/categories")
    suspend fun getCategories(): List<String>
}

object CallArticleApi {

    val BASE_URL = "https://fakestoreapi.com/"

    val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    var retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val retrofitService : ArticleApiService by lazy { retrofit.create(ArticleApiService::class.java) }
}