package com.niraj.graphql.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.niraj.graphql.domain.usecases.FetchCountryDetailUseCase
import com.niraj.graphql.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import src.main.graphql.GetCountryDetailsQuery
import javax.inject.Inject

@HiltViewModel
class FetchDetailsViewModel @Inject constructor(
    private val fetchContinentsUseCase: FetchCountryDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(FetchDetails.UiState())
    val uiState: StateFlow<FetchDetails.UiState> get() = _uiState.asStateFlow()

    fun fetchDetails(code: String) = fetchContinentsUseCase.invoke(code)
        .onEach { networkResult ->
            when (networkResult) {
                is NetworkResult.Error -> _uiState.update { FetchDetails.UiState(error = networkResult.message.toString()) }
                is NetworkResult.Loading -> _uiState.update { FetchDetails.UiState(isLoading = true) }
                is NetworkResult.Success -> _uiState.update { FetchDetails.UiState(data = networkResult.data) }
            }
        }.launchIn(viewModelScope)


}

object FetchDetails {

    data class UiState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: GetCountryDetailsQuery.Data? = null
    )

}
