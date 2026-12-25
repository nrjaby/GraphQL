package com.niraj.graphql.domain.usecases

import com.niraj.graphql.domain.repository.CountryRepo
import com.niraj.graphql.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import src.main.graphql.GetCountryDetailsQuery
import javax.inject.Inject

class FetchCountryDetailUseCase @Inject constructor(
    private val countryRepo: CountryRepo
) {
    operator fun invoke(code: String): Flow<NetworkResult<GetCountryDetailsQuery.Data>> =
        flow {
            emit(NetworkResult.Loading())
            val response = countryRepo.getCountryDetails(code)
            response.fold(
                onSuccess = { data -> emit(NetworkResult.Success(data = data)) },
                onFailure = { error ->
                    emit(NetworkResult.Error(error.message ?: "Unable to load country details."))
                }
            )
        }.catch {
            emit(NetworkResult.Error(it.message ?: "An unexpected error occurred while loading country details."))
        }.flowOn(Dispatchers.IO)
}
