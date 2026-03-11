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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidvk_3.data.PreviewData
import com.example.androidvk_3.presentation.AppDetailScreen
import com.example.androidvk_3.presentation.MainScreen
import com.example.androidvk_3.ui.theme.AndroidVK_3Theme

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
    NavHost(navController, startDestination = "main"){
        composable("main"){ MainScreen(onAppClick = { app ->
            navController.navigate("detail/${app.id}")
        }) }
        composable("detail/{appId}") { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId")?.toInt() ?: 0
            val selectedApp = PreviewData.appList.find { it.id == appId }

            if (selectedApp != null) {
                AppDetailScreen(selectedApp, onBackClick = {navController.popBackStack()})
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