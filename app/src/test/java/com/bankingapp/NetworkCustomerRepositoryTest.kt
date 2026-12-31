package com.bankingapp

import com.bankingapp.data.NetworkCustomerRepository
import com.bankingapp.data.model.UserDto
import com.bankingapp.data.remote.api.UserApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.IOException

class NetworkCustomerRepositoryTest {
  @Test
  fun firstApiUserIsMappedToCustomer() = runTest {
    val api = FakeUserApi(
      users = listOf(
        UserDto(1, "Leanne Graham", "Bret", "leanne@example.com"),
        UserDto(2, "Ervin Howell", "Antonette", "ervin@example.com")
      )
    )

    val customer = NetworkCustomerRepository(api).getPrimaryCustomer()

    assertEquals(1, customer.id)
    assertEquals("Leanne Graham", customer.name)
    assertEquals("Bret", customer.username)
    assertEquals("leanne@example.com", customer.email)
  }

  @Test
  fun apiFailureIsConvertedToHelpfulError() = runTest {
    val repository = NetworkCustomerRepository(FakeUserApi(error = IOException("offline")))

    val error = assertThrows(IOException::class.java) {
      kotlinx.coroutines.runBlocking { repository.getPrimaryCustomer() }
    }

    assertEquals(
      "Unable to connect. Check your internet connection and try again.",
      error.message
    )
  }
}

private class FakeUserApi(
  private val users: List<UserDto> = emptyList(),
  private val error: Exception? = null
) : UserApi {
  override suspend fun getUsers(): List<UserDto> {
    error?.let { throw it }
    return users
  }
}
