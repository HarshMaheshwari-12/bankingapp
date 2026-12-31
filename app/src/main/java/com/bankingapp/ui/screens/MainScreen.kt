package com.bankingapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bankingapp.ui.viewmodel.home.HomeViewModel

private enum class MainTab(
  val route: String,
  val label: String,
  val icon: ImageVector
) {
  Home("home", "Home", Icons.Filled.Home),
  Payments("payments", "Payments", Icons.Filled.AccountBalance),
  Cards("cards", "Cards", Icons.Filled.CreditCard),
  Profile("profile", "Profile", Icons.Filled.Person);

  companion object {
    fun fromRoute(route: String?): MainTab =
      entries.firstOrNull { it.route == route } ?: Home
  }
}

@Composable
fun MainScreen(
  viewModel: HomeViewModel = hiltViewModel(),
  onLogout: () -> Unit
) {
  val tabNavController = rememberNavController()
  val backStackEntry by tabNavController.currentBackStackEntryAsState()
  val selectedTab = MainTab.fromRoute(backStackEntry?.destination?.route)
  val state by viewModel.uiState.collectAsState()

  Scaffold(
    topBar = {
      BankingTopBar(
        selectedTab = selectedTab,
        onRefresh = viewModel::loadCustomer,
        onLogout = onLogout,
        isRefreshEnabled = state.isRefreshEnabled
      )
    },
    bottomBar = {
      NavigationBar {
        MainTab.entries.forEach { tab ->
          NavigationBarItem(
            selected = selectedTab == tab,
            onClick = {
              tabNavController.navigate(tab.route) {
                launchSingleTop = true
                restoreState = true
                popUpTo(MainTab.Home.route) {
                  saveState = true
                  inclusive = false
                }
              }
            },
            icon = { Icon(tab.icon, contentDescription = null) },
            label = { Text(tab.label) }
          )
        }
      }
    }
  ) { padding ->
    Box(Modifier.padding(padding)) {
      NavHost(
        navController = tabNavController,
        startDestination = MainTab.Home.route
      ) {
        composable(MainTab.Home.route) {
          HomeScreen(state, viewModel::loadCustomer)
        }
        composable(MainTab.Payments.route) {
          PaymentsScreen()
        }
        composable(MainTab.Cards.route) {
          CardsScreen()
        }
        composable(MainTab.Profile.route) {
          ProfileScreen(state, viewModel::loadCustomer, onLogout)
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BankingTopBar(
  selectedTab: MainTab,
  onRefresh: () -> Unit,
  onLogout: () -> Unit,
  isRefreshEnabled: Boolean
) {
  TopAppBar(
    title = { Text(selectedTab.label, fontWeight = FontWeight.SemiBold) },
    actions = {
      if (selectedTab == MainTab.Home) {
        IconButton(onClick = onRefresh, enabled = isRefreshEnabled) {
          Icon(Icons.Filled.Refresh, contentDescription = "Refresh customer details")
        }
      }
      IconButton(onClick = onLogout) {
        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Log out")
      }
    }
  )
}
