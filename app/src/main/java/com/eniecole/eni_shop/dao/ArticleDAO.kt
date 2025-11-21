package com.eniecole.eni_shop.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.eniecole.eni_shop.bo.Article

@Dao
interface ArticleDAO {

    @Insert
    suspend fun insert(article: Article): Long

    @Query("SELECT * FROM Article WHERE id = :id")
    suspend fun findById(id: Long): Article?

    @Query("SELECT * FROM Article")
    suspend fun findAll(): MutableList<Article>

    @Delete
    suspend fun delete(article: Article)

}