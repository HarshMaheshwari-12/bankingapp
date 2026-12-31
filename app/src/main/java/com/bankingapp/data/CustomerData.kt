package com.bankingapp.data

import com.bankingapp.domain.Account
import com.bankingapp.domain.Customer
import com.bankingapp.domain.CustomerRepository
import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import java.io.IOException
import javax.inject.Inject

data class UserDto(
  @SerializedName("id") val id: Int,
  @SerializedName("name") val name: String,
  @SerializedName("username") val username: String,
  @SerializedName("email") val email: String
)

interface UserApi {
  @GET("users")
  suspend fun getUsers(): List<UserDto>
}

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

object MockAccounts {
  val items = listOf(
    Account("Current Account", "**** 1234", "£5,250.00"),
    Account("Savings Account", "**** 5678", "£12,750.00"),
    Account("Credit Card", "**** 9012", "£1,200.00")
  )
}

object MockCustomers {
  val primary = Customer(
    id = 1001,
    name = "Demo Customer",
    username = "demo.customer",
    email = "demo.customer@example.com"
  )
}
