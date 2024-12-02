package com.niraj.graphql.domain.usecases

import com.niraj.graphql.domain.repository.CountryRepo
import com.niraj.graphql.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import src.main.graphql.FetchDetailsQuery
import javax.inject.Inject

class FetchContinentDetailUseCase @Inject constructor(
    private val countryRepo: CountryRepo
    ) {
        operator fun invoke(code: String): Flow<NetworkResult<FetchDetailsQuery.Data>> =
            flow<NetworkResult<FetchDetailsQuery.Data>> {
                emit(NetworkResult.Loading())
                val response = countryRepo.getContinentDetails(code)
                if (response.isSuccess) {
                    emit(NetworkResult.Success(data = response.getOrThrow()))
                } else {
                    emit(NetworkResult.Error(message = response.exceptionOrNull()?.message))
                }
            }.catch {
                emit(NetworkResult.Error(it.message))
            }.flowOn(Dispatchers.IO)

    }