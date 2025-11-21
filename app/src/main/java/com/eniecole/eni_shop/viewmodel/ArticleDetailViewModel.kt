package com.eniecole.eni_shop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.eniecole.eni_shop.EniShopDataBase
import com.eniecole.eni_shop.bo.Article
import com.eniecole.eni_shop.dao.ArticleApiService
import com.eniecole.eni_shop.dao.CallArticleApi
import com.eniecole.eni_shop.dao.DaoFactory
import com.eniecole.eni_shop.dao.DaoType
import com.eniecole.eni_shop.repository.ArticleRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ArticleDetailViewModel(
    private val articleRepository: ArticleRepository,
    private val articleApiService: ArticleApiService
): ViewModel() {
    private val _article = MutableStateFlow<Article?>(null)
    val article = _article.asStateFlow()

    private val _isFav = MutableStateFlow(false)
    val isFav = _isFav.asStateFlow()

    fun loadArticle(id: Long){
        viewModelScope.launch(Dispatchers.IO) {
            _article.value = articleApiService.getArticleById(id.toString())
            val articleFav = articleRepository.getArticle(id, DaoType.ROOM)
            if(articleFav != null){
                _isFav.value = true
            }
        }
    }

    fun insertArticle(){
        viewModelScope.launch(Dispatchers.IO) {
            _article.value?.let {
                articleRepository.addArticle(article = it, type = DaoType.ROOM)
                _isFav.value = true
            }
        }
    }

    fun deleteArticle(id: Long){
        viewModelScope.launch(Dispatchers.IO) {
            _article.value?.let {
                articleRepository.addArticle(it)
                _isFav.value = false
            }
        }
    }

    companion object {

        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory{
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                //Get the Appllication object from extras
                val application = checkNotNull(extras[APPLICATION_KEY])
//                // Create a SavedStateHandle for this ViewModel from extras
//                val savedStateHandle = extras.createSavedStateHandle()

                return ArticleDetailViewModel(
                    ArticleRepository(
                        articleDaoMemory = DaoFactory.createArticleDao(DaoType.MEMORY),
                        articleDaoRoom = EniShopDataBase.getInstance(application.applicationContext).getArticleDao()
                    ),
                    CallArticleApi.retrofitService
                ) as T
            }
        }
    }
}