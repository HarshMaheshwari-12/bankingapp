package com.bankingapp.ui.state

import com.bankingapp.domain.model.Customer

data class HomeUiState(
  val isLoading: Boolean = true,
  val customer: Customer? = null,
  val error: String? = null,
  val isRefreshEnabled: Boolean = false
)
