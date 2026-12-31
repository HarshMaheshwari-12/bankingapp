package com.bankingapp.data.model

sealed interface LoginResult {
  data object Success : LoginResult
  data class Error(val message: String) : LoginResult
}
