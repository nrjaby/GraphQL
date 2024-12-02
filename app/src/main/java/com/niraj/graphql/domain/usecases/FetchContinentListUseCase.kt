package com.niraj.graphql.domain.usecases

import com.niraj.graphql.domain.repository.CountryRepo
import com.niraj.graphql.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import src.main.graphql.ContinentFetchingQuery
import src.main.graphql.FetchDetailsQuery
import javax.inject.Inject

class FetchContinentListUseCase @Inject constructor(
    private val countryRepo: CountryRepo
) {

    operator fun invoke(): Flow<NetworkResult<ContinentFetchingQuery.Data>> = flow {
        emit(NetworkResult.Loading())
        val response = countryRepo.getContinents()
        if (response.isSuccess) {
            emit(NetworkResult.Success(data = response.getOrThrow()))
        } else {
            emit(NetworkResult.Error(response.exceptionOrNull()?.message.toString()))
        }
    }.catch {
        emit(NetworkResult.Error(message = it.message.toString()))
    }.flowOn(Dispatchers.IO)

}