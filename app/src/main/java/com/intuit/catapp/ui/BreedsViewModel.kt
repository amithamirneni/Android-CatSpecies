package com.intuit.catapp.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.intuit.catapp.data.Breed
import com.intuit.catapp.data.CatService
import com.intuit.catapp.repository.Repository
import com.intuit.catapp.room.BreedDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreedsViewModel @Inject constructor(private val repository: Repository) : ViewModel() {
    private val database: BreedDatabase? = null

    init {
        // Initialize the service for API calls
        //CatService.init()
    }
    /*private val _breedsLiveData = MutableLiveData<BreedsResult>()
    val breedsLiveData: LiveData<BreedsResult>
        get() = _breedsLiveData*/

    private val _allBreeds = mutableListOf<Breed>()
    private val _breedsStateFlow = MutableStateFlow<BreedsResult>(BreedsResult())
    val breedsStateFlow: StateFlow<BreedsResult>
        get() = _breedsStateFlow

    private val searchQuery = MutableStateFlow("")



    fun getBreeds() {
        viewModelScope.launch(Dispatchers.IO) {
            val service = CatService.getService()

            //val apiResult = service.getBreeds()
            val apiResult=repository.getBreeds()
            Log.d(BreedsViewModel::class.simpleName, "$apiResult")

            if (apiResult.isEmpty()) {
                //_breedsLiveData.postValue(BreedsResult(error = "Empty list of breeds retrieved from API"))
                _breedsStateFlow.emit(BreedsResult(error = "Empty list of breeds retrieved from API"))
            } else {
                //_breedsLiveData.postValue(BreedsResult(data = apiResult))
                _allBreeds.addAll(apiResult)
                _breedsStateFlow.emit(BreedsResult(data = apiResult))
            }
        }
    }

    fun onSearchQueryChanged(query: String){
        if(query.isEmpty()){
            _breedsStateFlow.value = BreedsResult(data = _allBreeds)
        }else{
            _breedsStateFlow.value = BreedsResult(data = _allBreeds.filter{it.name.contains(query.trim(),true)})
        }
    }
    data class BreedsResult(val data: List<Breed>? = emptyList(), val error: String? = null)
}
