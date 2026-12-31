package com.bankingapp.data.remote.api

import com.bankingapp.data.model.UserDto
import retrofit2.http.GET

interface UserApi {
  @GET("users")
  suspend fun getUsers(): List<UserDto>
}
