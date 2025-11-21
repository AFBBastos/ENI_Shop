package com.eniecole.eni_shop.viewmodel

import androidx.lifecycle.ViewModel
import com.eniecole.eni_shop.bo.Article
import com.eniecole.eni_shop.repository.ArticleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ArticleFormViewModel(
    private val articleRepository: ArticleRepository
): ViewModel() {
    private val _article = MutableStateFlow<Article?>(null)
    val article = _article.asStateFlow()

}