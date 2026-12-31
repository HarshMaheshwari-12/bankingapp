package com.bankingapp.domain

data class Customer(
  val id: Int,
  val name: String,
  val username: String,
  val email: String
)

data class Account(
  val type: String,
  val maskedNumber: String,
  val balance: String
)

interface CustomerRepository {
  suspend fun getPrimaryCustomer(): Customer
}
