package com.eniecole.eni_shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.eniecole.eni_shop.nav.ArticleFormDestination
import com.eniecole.eni_shop.nav.ArticleListDestination
import com.eniecole.eni_shop.nav.EniShopNavHost
import com.eniecole.eni_shop.ui.common.EniShopAppBar
import com.eniecole.eni_shop.ui.screen.ArticleListFAB
import com.eniecole.eni_shop.ui.theme.Eni_shopTheme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by rememberSaveable { mutableStateOf(false) }
            val context = LocalContext.current

            LaunchedEffect(Unit) {
                DataStoreManager.getDarkTheme(context = context).collect {
                    isDarkTheme = it
                }
            }

            Eni_shopTheme(
                darkTheme = isDarkTheme
            ) {
                EniShopApp()
            }
        }
    }
}

@Composable
fun EniShopApp(modifier: Modifier = Modifier) {

    val navHostController = rememberNavController()
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = { EniShopAppBar(
            canBack = currentRoute != ArticleListDestination.route,
            onNavigateBack = {
                navHostController.popBackStack()
            }
        ) },
        floatingActionButton = {
            if(currentRoute == ArticleListDestination.route){
                ArticleListFAB(
                    onNavigateToArticleForm = {
                        navHostController.navigate(ArticleFormDestination.route)
                    }
                )
            }
        }
    ) {
        Column(modifier = Modifier.padding(it)
        ) {
            EniShopNavHost(navHostController = navHostController)
        }
    }
}



    
