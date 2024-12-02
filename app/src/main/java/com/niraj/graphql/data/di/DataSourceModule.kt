package com.niraj.graphql.data.di

import com.niraj.graphql.data.repository.RemoteDataSourceImp
import com.niraj.graphql.domain.repository.CountryRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
abstract class DataSourceModule {

    @Binds
    abstract fun bindRemoteDataSource(implements: RemoteDataSourceImp) : CountryRepo
}