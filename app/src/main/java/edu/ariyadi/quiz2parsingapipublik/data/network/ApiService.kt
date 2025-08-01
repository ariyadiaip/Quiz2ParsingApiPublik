package edu.ariyadi.quiz2parsingapipublik.data.network

import edu.ariyadi.quiz2parsingapipublik.data.model.Crypto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("coins/markets")
    suspend fun getCryptoMarkets(
        @Query("vs_currency") vsCurrency: String
    ): Response<List<Crypto>>

}