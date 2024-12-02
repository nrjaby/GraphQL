package com.niraj.graphql.data.repository

import com.apollographql.apollo.ApolloClient
import com.niraj.graphql.domain.repository.CountryRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import src.main.graphql.GetAllCountriesQuery
import src.main.graphql.GetCountryDetailsQuery
import javax.inject.Inject

class RemoteDataSourceImp @Inject constructor(
    private val apolloClient: ApolloClient,
    private val ioDispatcher: CoroutineDispatcher
) : CountryRepo {

    override suspend fun getCountries(): Result<GetAllCountriesQuery.Data> =
        withContext(ioDispatcher) {
            val response = apolloClient.query(GetAllCountriesQuery()).execute()
            response.data?.let {
                Result.success(it)
            } ?: run { Result.failure(response.exception!!) }
        }

    override suspend fun getCountryDetails(code: String): Result<GetCountryDetailsQuery.Data> =
        withContext(ioDispatcher) {
            val response = apolloClient.query(GetCountryDetailsQuery(code)).execute()
            response.data?.let {
                Result.success(it)
            } ?: run {
                Result.failure(response.exception!!)
            }
        }
}

