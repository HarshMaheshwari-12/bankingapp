package com.bankingapp

import com.bankingapp.data.MockAuthenticator
import com.bankingapp.data.model.LoginResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MockAuthenticatorTest {
  private val authenticator = MockAuthenticator()

  @Test
  fun validDemoCredentialsAuthenticate() {
    assertEquals(
      LoginResult.Success,
      authenticator.authenticate("testuser", "Password123")
    )
  }

  @Test
  fun blankUsernameReturnsSpecificValidationError() {
    val result = authenticator.authenticate("", "Password123")

    assertTrue(result is LoginResult.Error)
    assertEquals("Enter your username", (result as LoginResult.Error).message)
  }

  @Test
  fun incorrectCredentialsAreRejected() {
    val result = authenticator.authenticate("testuser", "wrong-password")

    assertTrue(result is LoginResult.Error)
    assertEquals(
      "Username or password is incorrect",
      (result as LoginResult.Error).message
    )
  }
}
