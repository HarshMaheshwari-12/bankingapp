package com.bankingapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.bankingapp.ui.screens.PaymentsScreen
import com.bankingapp.ui.theme.BankingappTheme
import org.junit.Rule
import org.junit.Test

class PaymentsScreenTest {
  @get:Rule
  val composeRule = createComposeRule()

  @Test
  fun placeholderMessageIsDisplayed() {
    composeRule.setContent {
      BankingappTheme {
        PaymentsScreen()
      }
    }

    composeRule
      .onNodeWithText("Pay a friend or manage bill payments in a future release.")
      .assertIsDisplayed()
  }
}
