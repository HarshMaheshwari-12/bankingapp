package com.bankingapp.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockSessionManager @Inject constructor(
  @ApplicationContext context: Context
) {
  private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
  private val _isLoggedIn = MutableStateFlow(
    preferences.getBoolean(LOGGED_IN_KEY, false)
  )
  val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

  fun logIn() {
    preferences.edit().putBoolean(LOGGED_IN_KEY, true).apply()
    _isLoggedIn.value = true
  }

  fun logOut() {
    preferences.edit().remove(LOGGED_IN_KEY).apply()
    _isLoggedIn.value = false
  }

  private companion object {
    const val PREFERENCES_NAME = "mock_banking_session"
    const val LOGGED_IN_KEY = "is_logged_in"
  }
}
