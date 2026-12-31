package com.bankingapp.ui.state

data class LoginUiState(
  val username: String = "",
  val password: String = "",
  val error: String? = null
)
