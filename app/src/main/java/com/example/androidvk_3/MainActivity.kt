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
import com.example.androidvk_3.data.PreviewData
import com.example.androidvk_3.presentation.AppDetailScreen
import com.example.androidvk_3.presentation.MainScreen
import com.example.androidvk_3.ui.theme.AndroidVK_3Theme
import androidx.compose.runtime.collectAsState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidVK_3Theme {
                Surface(
                    modifier=Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                   App()
                }
            }
        }
    }
}
@Composable
fun App(){
    val navController = rememberNavController()
    val appsViewModel: AppViewModel = viewModel()
    NavHost(navController, startDestination = "main"){
        composable("main"){
            MainScreen(
            viewModel = appsViewModel,
            onNavigateToDetail = { appId ->
                navController.navigate("detail/$appId")
            }
        ) }
        composable("detail/{appId}") {  backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId")?.toInt() ?: 0

            val app = appsViewModel.uiState.collectAsState().value.apps.find { it.id == appId }

            if (app != null) {
                AppDetailScreen(
                    appData = app,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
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