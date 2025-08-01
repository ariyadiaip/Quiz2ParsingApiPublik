package edu.ariyadi.quiz2parsingapipublik.repository

import edu.ariyadi.quiz2parsingapipublik.data.model.Crypto
import edu.ariyadi.quiz2parsingapipublik.data.network.ApiService
import edu.ariyadi.quiz2parsingapipublik.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CryptoRepository @Inject constructor(
    private val apiService: ApiService
) {
    fun getCryptoList(): Flow<Resource<List<Crypto>>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.getCryptoMarkets(vsCurrency = "usd")
            if (response.isSuccessful) {
                response.body()?.let { cryptoList ->
                    emit(Resource.Success(cryptoList))
                } ?: emit(Resource.Error("Data is empty"))
            } else {
                emit(Resource.Error("Failed to fetch data: ${response.code()}"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error("Network error: ${e.message()}"))
        } catch (e: IOException) {
            emit(Resource.Error("No internet connection"))
        } catch (e: Exception) {
            emit(Resource.Error("An unknown error occurred"))
        }
    }
}