package com.bankingapp.data.mock

import com.bankingapp.domain.model.Customer

object MockCustomers {
  val primary = Customer(
    id = 1001,
    name = "Demo Customer",
    username = "demo.customer",
    email = "demo.customer@example.com"
  )
}
