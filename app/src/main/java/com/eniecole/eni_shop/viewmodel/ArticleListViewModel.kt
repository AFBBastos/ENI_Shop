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
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ArticleListViewModel(
    private val articleRepository: ArticleRepository,
    private val articleApiService: ArticleApiService
): ViewModel() {

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles : StateFlow<List<Article>> = _articles.asStateFlow()

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories = _categories.asStateFlow()

    init{
        viewModelScope.launch(Dispatchers.IO) {
//            _articles.value = articleRepository.getAllArticle()
            _articles.value = articleApiService.getAllArticle()
            _categories.value = listOf(
                "electronics", "jewelery", "men's clothing", "women's clothing")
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

                return ArticleListViewModel(
                    ArticleRepository(
                        EniShopDataBase.getInstance(application.applicationContext).getArticleDao(),
                        articleDaoMemory = DaoFactory.createArticleDao(DaoType.MEMORY)
                    ),
                    CallArticleApi.retrofitService
                ) as T
            }
        }

    }


}
