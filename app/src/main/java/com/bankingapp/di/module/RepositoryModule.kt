package com.bankingapp.di.module

import com.bankingapp.data.NetworkCustomerRepository
import com.bankingapp.domain.CustomerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
  @Binds
  @Singleton
  abstract fun bindCustomerRepository(
    repository: NetworkCustomerRepository
  ): CustomerRepository
}
