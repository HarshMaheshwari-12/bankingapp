package com.bankingapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bankingapp.ui.screens.LoginScreen
import com.bankingapp.ui.screens.MainScreen
import com.bankingapp.ui.viewmodel.SessionViewModel

private object Routes {
  const val LOGIN = "login"
  const val MAIN = "main"
}

@Composable
fun BankingNavigation() {
  val navController = rememberNavController()
  val sessionViewModel: SessionViewModel = hiltViewModel()
  val isLoggedIn by sessionViewModel.isLoggedIn.collectAsState()

  NavHost(
    navController = navController,
    startDestination = if (isLoggedIn) Routes.MAIN else Routes.LOGIN
  ) {
    composable(Routes.LOGIN) {
      LoginScreen {
        navController.navigate(Routes.MAIN) {
          popUpTo(Routes.LOGIN) { inclusive = true }
        }
      }
    }
    composable(Routes.MAIN) {
      MainScreen {
        sessionViewModel.logOut()
        navController.navigate(Routes.LOGIN) {
          popUpTo(Routes.MAIN) { inclusive = true }
        }
      }
    }
  }
}
