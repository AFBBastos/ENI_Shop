package com.eniecole.eni_shop.dao

import com.eniecole.eni_shop.dao.memory.ArticleDAOMemoryImpl

abstract class DaoFactory {
    companion object{
        fun  createArticleDao(type: DaoType) : ArticleDAO{

            return when(type){
                DaoType.MEMORY -> ArticleDAOMemoryImpl()
                else -> TODO()
            }
        }

//        fun  createCategoryDao(type: DaoType) : ArticleDAO{
//
//            return when(type){
//                DaoType.MEMORY -> ArticleDAOMemoryImpl()
//                else -> TODO()
//            }
//        }
    }
}