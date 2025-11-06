package com.luisp.exa2.Presentation.NavManager

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.luisp.exa2.Presentation.Views.DashboardScreen
import com.luisp.exa2.Presentation.Views.ThemeScreen
import com.luisp.exa2.Presentation.Views.UserFormScreen
import com.luisp.exa2.ViewModel.ThemeViewModel
import com.luisp.exa2.ViewModel.UserViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    themeViewModel: ThemeViewModel,
    userViewModel: UserViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController)
        }

        composable(Screen.Theme.route) {
            ThemeScreen(navController, themeViewModel)
        }

        composable(Screen.UserForm.route) {
            UserFormScreen(navController, userViewModel)
        }
    }
}