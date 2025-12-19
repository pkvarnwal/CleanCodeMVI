package com.example.cleancodemvi.presentation.search.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cleancodemvi.common.Resource
import com.example.cleancodemvi.domain.useCases.GetImagesUseCase
import com.example.cleancodemvi.presentation.search.SearchEvent
import com.example.cleancodemvi.presentation.search.SearchIntent
import com.example.cleancodemvi.presentation.search.SearchState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ImageViewModel @Inject constructor(private val useCase: GetImagesUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchState())

    val uiState = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")

    private val _event = MutableSharedFlow<SearchEvent>()
    val event = _event.asSharedFlow()


    init {
        viewModelScope.launch {
            _query.filter { it.isNotEmpty() }
                .distinctUntilChanged()
                .debounce(1000)
                .collectLatest { query ->
                    getImages(query)
                }
        }
    }

    fun onAction(intent: SearchIntent) {
        when (intent) {
            is SearchIntent.EnterSearchQuery -> {
                _uiState.update {
                    it.copy(query = intent.query)
                }
                _query.value = intent.query
            }
        }
    }

    fun getImages(query: String) {

        viewModelScope.launch {
            useCase(query).collectLatest { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _event.emit(SearchEvent.ShowError(error = resource.message.orEmpty()))
                    }

                    is Resource.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }

                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                datas = resource.data.orEmpty(),
                                isLoading = false
                            )
                        }
                    }
                }
            }
        }
    }
}