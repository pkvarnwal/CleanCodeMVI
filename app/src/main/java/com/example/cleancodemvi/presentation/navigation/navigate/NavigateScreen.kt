package com.example.cleancodemvi.presentation.navigation.navigate

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import android.net.Uri
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cleancodemvi.presentation.navigation.HomeScreen
import com.example.cleancodemvi.presentation.navigation.LoginScreen
import com.example.cleancodemvi.presentation.navigation.ProfileScreen
import com.example.cleancodemvi.presentation.navigation.SignUpScreen
import com.example.cleancodemvi.presentation.navigation.User

@SuppressLint("SuspiciousIndentation")
@Composable
fun NavigateScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "signup"
    ) {
        composable("signup") {
            SignUpScreen(onItemClick = {item->
                navController.navigate("login/${Uri.encode(item)}")
            },
//                onNext = { navController.navigate("login/$OMG") }
            )
        }
        composable("login/{name}") {

            val name = it.arguments?.getString("name")

            LoginScreen(
                onNext = { navController.navigate("home/Prinsu") },name
            )
        }
        composable("home/{username}") { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("username")
            HomeScreen(
                onItemClick = { item ->
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("user", user1)
                    navController.navigate("profile")
                },
                userName = userName
            )
        }
        composable("profile") { backStackEntry ->
            var user = navController
                ?.previousBackStackEntry
                ?.savedStateHandle
                ?.get<User>("user")
                backStackEntry.arguments?.getString("name")
            ProfileScreen(
                navController, user
            )
        }

    }
}


val user1 = User("Prinsu", 33)


