package com.bankingapp.ui

import androidx.compose.runtime.Composable
import com.bankingapp.ui.navigation.BankingNavigation
import com.bankingapp.ui.theme.BankingappTheme

@Composable
fun BankingApp() {
  BankingappTheme {
    BankingNavigation()
  }
}
