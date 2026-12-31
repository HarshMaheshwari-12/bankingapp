package com.bankingapp.ui.viewmodel.login

import androidx.lifecycle.ViewModel
import com.bankingapp.data.LoginResult
import com.bankingapp.data.MockAuthenticator
import com.bankingapp.data.MockSessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class LoginUiState(
  val username: String = "",
  val password: String = "",
  val error: String? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
  private val authenticator: MockAuthenticator,
  private val sessionManager: MockSessionManager
) : ViewModel() {
  private val _uiState = MutableStateFlow(LoginUiState())
  val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

  fun updateUsername(value: String) {
    _uiState.update { it.copy(username = value, error = null) }
  }

  fun updatePassword(value: String) {
    _uiState.update { it.copy(password = value, error = null) }
  }

  fun login(onSuccess: () -> Unit) {
    when (val result = authenticator.authenticate(uiState.value.username, uiState.value.password)) {
      LoginResult.Success -> {
        sessionManager.logIn()
        _uiState.update { it.copy(password = "", error = null) }
        onSuccess()
      }
      is LoginResult.Error -> _uiState.update { it.copy(error = result.message) }
    }
  }
}
