package com.bankingapp.domain

import com.bankingapp.domain.model.Customer

interface CustomerRepository {
  suspend fun getPrimaryCustomer(): Customer
}
