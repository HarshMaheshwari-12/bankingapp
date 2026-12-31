package com.bankingapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.bankingapp.data.MockSessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SessionViewModel @Inject constructor(
  private val sessionManager: MockSessionManager
) : ViewModel() {
  val isLoggedIn: StateFlow<Boolean> = sessionManager.isLoggedIn

  fun logOut() {
    sessionManager.logOut()
  }
}
