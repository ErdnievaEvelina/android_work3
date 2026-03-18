package com.example.androidvk_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidvk_3.presentation.AppDetailScreen
import com.example.androidvk_3.presentation.MainScreen
import com.example.androidvk_3.ui.theme.AndroidVK_3Theme
import com.example.androidvk_3.presentation.AppViewModel
import com.example.androidvk_3.presentation.AppsViewModelFactory
import com.example.androidvk_3.presentation.DiModule

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModelFactory = AppsViewModelFactory(
            getAppsUseCase = DiModule.getAppsUseCase,
            getAppByIdUseCase = DiModule.getAppByIdUseCase
        )
        setContent {
            AndroidVK_3Theme {
                Surface(
                    modifier=Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController, startDestination = "main"){
                        composable("main"){
                            val viewModel: AppViewModel = viewModel(
                                factory = viewModelFactory
                            )
                            MainScreen(
                                viewModel = viewModel,
                                onNavigateToDetail = { appId ->
                                    navController.navigate("detail/$appId")
                                })
                        }
                        composable("detail/{appId}") {  backStackEntry ->
                            val appId = backStackEntry.arguments?.getString("appId")?.toInt() ?: 0
                            val viewModel: AppViewModel = viewModel(
                                factory = viewModelFactory
                            )
                            AppDetailScreen(
                                appId = appId,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidVK_3Theme {
    }
}