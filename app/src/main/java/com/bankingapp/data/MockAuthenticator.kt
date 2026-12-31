package com.bankingapp.data

import javax.inject.Inject

sealed interface LoginResult {
  data object Success : LoginResult
  data class Error(val message: String) : LoginResult
}

class MockAuthenticator @Inject constructor() {
  fun authenticate(username: String, password: String): LoginResult {
    if (username.isBlank()) return LoginResult.Error("Enter your username")
    if (password.isBlank()) return LoginResult.Error("Enter your password")
    if (username != DEMO_USERNAME || password != DEMO_PASSWORD) {
      return LoginResult.Error("Username or password is incorrect")
    }
    return LoginResult.Success
  }

  companion object {
    const val DEMO_USERNAME = "testuser"
    const val DEMO_PASSWORD = "Password123"
  }
}
