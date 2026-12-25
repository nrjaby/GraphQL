package com.niraj.graphql.domain.usecases

import com.niraj.graphql.domain.repository.CountryRepo
import com.niraj.graphql.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import src.main.graphql.GetAllCountriesQuery
import javax.inject.Inject

class FetchAllCountriesUseCase @Inject constructor(
    private val countryRepo: CountryRepo
) {
    operator fun invoke(): Flow<NetworkResult<GetAllCountriesQuery.Data>> = flow {
        emit(NetworkResult.Loading())
        val response = countryRepo.getCountries()
        response.fold(
            onSuccess = { data -> emit(NetworkResult.Success(data = data)) },
            onFailure = { error ->
                emit(NetworkResult.Error(error.message ?: "Unable to load countries."))
            }
        )
    }.catch {
        emit(NetworkResult.Error(message = it.message ?: "An unexpected error occurred while loading countries."))
    }.flowOn(Dispatchers.IO)
}
