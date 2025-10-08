package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.screen.DaftarScreen
import com.filkom.mycv2.screen.DetailScreen
import com.filkom.mycv2.screen.LoginScreen
import com.filkom.mycv2.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCV2App()
        }
    }
}

@Composable
fun MyCV2App() {
    val navController = rememberNavController()

    MyCV2Theme {
        NavHost(
            navController = navController,
            startDestination = "login"
        ) {
            // Halaman login
            composable("login") {
                LoginScreen(navController)
            }

            // Halaman daftar
            composable("daftar") {
                DaftarScreen(navController)
            }

            // Halaman detail dengan ARGUMEN
            composable(
                route = "detail/{nim}/{nama}/{email}/{alamat}",
                arguments = listOf(
                    navArgument("nim") { type = NavType.StringType },
                    navArgument("nama") { type = NavType.StringType },
                    navArgument("email") { type = NavType.StringType },
                    navArgument("alamat") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val nim = backStackEntry.arguments?.getString("nim") ?: ""
                val nama = backStackEntry.arguments?.getString("nama") ?: ""
                val email = backStackEntry.arguments?.getString("email") ?: ""
                val alamat = backStackEntry.arguments?.getString("alamat") ?: ""

                DetailScreen(navController, nim, nama, email, alamat)
            }
        }
    }
}
