package com.bankingapp.data

import com.bankingapp.data.remote.api.UserApi
import com.bankingapp.domain.CustomerRepository
import com.bankingapp.domain.model.Customer
import java.io.IOException
import javax.inject.Inject

class NetworkCustomerRepository @Inject constructor(
  private val api: UserApi
) : CustomerRepository {
  override suspend fun getPrimaryCustomer(): Customer {
    val user = try {
      api.getUsers().firstOrNull()
    } catch (error: IOException) {
      throw IOException(
        "Unable to connect. Check your internet connection and try again.",
        error
      )
    } catch (error: Exception) {
      throw IOException("We could not load your details. Please try again.", error)
    }
    if (user == null) throw IOException("No customer information is available right now.")
    return Customer(user.id, user.name, user.username, user.email)
  }
}

