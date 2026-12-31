package com.bankingapp.data.mock

import com.bankingapp.domain.model.Account

object MockAccounts {
  val items = listOf(
    Account("Current Account", "**** 1234", "£5,250.00"),
    Account("Savings Account", "**** 5678", "£12,750.00"),
    Account("Credit Card", "**** 9012", "£1,200.00")
  )
}
