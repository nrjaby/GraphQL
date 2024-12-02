package com.niraj.graphql.data.repository

import com.apollographql.apollo.ApolloClient
import com.niraj.graphql.domain.repository.CountryRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import src.main.graphql.ContinentFetchingQuery
import src.main.graphql.FetchDetailsQuery
import javax.inject.Inject

class RemoteDataSourceImp @Inject constructor(
    private val apolloClient: ApolloClient,
    private val ioDispatcher: CoroutineDispatcher
) : CountryRepo {

    override suspend fun getContinents(): Result<ContinentFetchingQuery.Data> =
        withContext(ioDispatcher) {
            val response = apolloClient.query(ContinentFetchingQuery()).execute()
            response.data?.let {
                Result.success(it)
            } ?: run { Result.failure(response.exception!!) }
        }

    override suspend fun getContinentDetails(code: String): Result<FetchDetailsQuery.Data> =
        withContext(ioDispatcher) {
            val response = apolloClient.query(FetchDetailsQuery(code)).execute()
            response.data?.let {
                Result.success(it)
            } ?: run {
                Result.failure(response.exception!!)
            }
        }
}

