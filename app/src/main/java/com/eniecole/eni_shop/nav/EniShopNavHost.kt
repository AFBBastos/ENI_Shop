package com.eniecole.eni_shop.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.eniecole.eni_shop.ui.screen.ArticleDetailScreen
import com.eniecole.eni_shop.ui.screen.ArticleFormScreen
import com.eniecole.eni_shop.ui.screen.ArticleListScreen

@Composable
fun EniShopNavHost(
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navHostController,
        startDestination = ArticleListDestination.route
    ){
        //Route 01: Page initiale avec des routes
        composable(route = ArticleListDestination.route) {
            ArticleListScreen(
                //Route 01.1:  Routes vers des articles selon leurs Id
                onNavigateToArticleDetail = { articleId ->
                    navHostController.navigate("${ArticleDetailDestination.route}/$articleId")
                }
            )
        }

        //Route 02: Vers le détail article
        composable(
            route = ArticleDetailDestination.routeWithArgs,
            arguments = ArticleDetailDestination.args
        ) {
            val articleId = it.arguments?.getLong(ArticleDetailDestination.articleIdArg) ?: 1
            ArticleDetailScreen(articleId = articleId)
        }

        //Route 03: Vers le formulaire
        composable(route = ArticleFormDestination.route){
            ArticleFormScreen()
        }
    }
}