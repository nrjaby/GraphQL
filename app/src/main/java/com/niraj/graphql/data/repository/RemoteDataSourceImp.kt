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
            val data = response.data
            if (data != null) {
                Result.success(data)
            } else {
                Result.failure(
                    response.exception
                        ?: IllegalStateException("Countries query returned no data and no exception.")
                )
            }
        }

    override suspend fun getCountryDetails(code: String): Result<GetCountryDetailsQuery.Data> =
        withContext(ioDispatcher) {
            val response = apolloClient.query(GetCountryDetailsQuery(code)).execute()
            val data = response.data
            if (data != null) {
                Result.success(data)
            } else {
                Result.failure(
                    response.exception
                        ?: IllegalStateException("Country details query returned no data and no exception.")
                )
            }
        }
}
