package com.bankingapp.ui.viewmodel.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bankingapp.domain.Customer
import com.bankingapp.domain.CustomerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import javax.inject.Inject

data class HomeUiState(
  val isLoading: Boolean = true,
  val customer: Customer? = null,
  val error: String? = null,
  val isRefreshEnabled: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
  private val repository: CustomerRepository
) : ViewModel() {
  private val _uiState = MutableStateFlow(HomeUiState())
  val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
  private var loadJob: Job? = null
  private var refreshCooldownJob: Job? = null

  init {
    loadCustomer(initialLoad = true)
  }

  fun loadCustomer(initialLoad: Boolean = false) {
    if (!initialLoad && !_uiState.value.isRefreshEnabled) return
    if (loadJob?.isActive == true) return
    refreshCooldownJob?.cancel()
    _uiState.value = _uiState.value.copy(
      isLoading = true,
      error = null,
      isRefreshEnabled = false
    )
    loadJob = viewModelScope.launch {
      runCatching { withTimeout(8_000) { repository.getPrimaryCustomer() } }
        .onSuccess {
          _uiState.value = HomeUiState(
            isLoading = false,
            customer = it
          )
        }
        .onFailure {
          _uiState.value = HomeUiState(
            isLoading = false,
            error = if (it is TimeoutCancellationException) {
              "The request took too long. Check your connection and try again."
            } else {
              it.message ?: "Unable to load your details. Please try again."
            }
          )
        }
      startRefreshCooldown()
    }
  }

  private fun startRefreshCooldown() {
    refreshCooldownJob?.cancel()
    refreshCooldownJob = viewModelScope.launch {
      delay(REFRESH_COOLDOWN_MILLIS)
      _uiState.value = _uiState.value.copy(isRefreshEnabled = true)
    }
  }

  private companion object {
    const val REFRESH_COOLDOWN_MILLIS = 2_000L
  }
}
