package com.eniecole.eni_shop

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.eniecole.eni_shop.bo.Article
import com.eniecole.eni_shop.dao.ArticleDAO
import com.eniecole.eni_shop.utils.DateConverter

@Database(entities = [Article::class], version = 1)
@TypeConverters(DateConverter::class)
abstract class EniShopDataBase : RoomDatabase() {

    //liste de Daos
    abstract fun getArticleDao() : ArticleDAO

    companion object {
        private var INSTANCE: EniShopDataBase? = null
        fun getInstance(context: Context): EniShopDataBase {

            var instance = INSTANCE
            if (instance == null)

            {
                instance = Room.databaseBuilder(
                    context,
                    EniShopDataBase::class.java,
                    "eni_shop.db"
                ).build()
                INSTANCE = instance
            }
            return instance
        }
    }
}