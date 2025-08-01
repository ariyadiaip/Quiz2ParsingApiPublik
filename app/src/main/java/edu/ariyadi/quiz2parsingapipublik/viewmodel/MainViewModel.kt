package edu.ariyadi.quiz2parsingapipublik.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ariyadi.quiz2parsingapipublik.data.model.Crypto
import edu.ariyadi.quiz2parsingapipublik.repository.CryptoRepository
import edu.ariyadi.quiz2parsingapipublik.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: CryptoRepository
) : ViewModel() {

    private val _cryptoList = MutableStateFlow<Resource<List<Crypto>>>(Resource.Loading())
    val cryptoList: StateFlow<Resource<List<Crypto>>> = _cryptoList

    init {
        fetchCryptoData()
    }

    fun fetchCryptoData() {
        viewModelScope.launch {
            repository.getCryptoList().collect { result ->
                _cryptoList.value = result
            }
        }
    }
}