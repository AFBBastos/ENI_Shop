package com.eniecole.eni_shop.repository

import com.eniecole.eni_shop.bo.Article
import com.eniecole.eni_shop.dao.ArticleDAO
import com.eniecole.eni_shop.dao.DaoType

class ArticleRepository(
    private val articleDaoRoom: ArticleDAO,
    private val articleDaoMemory: ArticleDAO
) {

    suspend fun getArticle(id : Long, type : DaoType = DaoType.MEMORY) : Article?{
        return if(type == DaoType.MEMORY){
            articleDaoMemory.findById(id)
        }else{
            articleDaoRoom.findById(id)
        }
    }

    suspend fun addArticle(article : Article,  type : DaoType = DaoType.MEMORY): Long{
        return if(type == DaoType.MEMORY){
            articleDaoMemory.insert(article)
        }else{
            articleDaoRoom.insert(article)
        }
    }

    suspend fun getAllArticle(): List<Article>{
        return articleDaoMemory.findAll()
    }

    suspend fun deleteArticle(article: Article, type : DaoType = DaoType.MEMORY ){
        return if(type == DaoType.MEMORY){
            articleDaoMemory.delete(article)
        }else{
            articleDaoRoom.delete(article)
        }
    }

}