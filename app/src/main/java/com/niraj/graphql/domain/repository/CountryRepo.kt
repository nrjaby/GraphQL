package com.niraj.graphql.domain.repository

import src.main.graphql.GetAllCountriesQuery
import src.main.graphql.GetCountryDetailsQuery

interface CountryRepo {

    suspend fun getCountries():Result<GetAllCountriesQuery.Data>

    suspend fun getCountryDetails(code:String) : Result<GetCountryDetailsQuery.Data>
}