package com.example.cleancodemvi.presentation.search

sealed interface SearchEvent {

    data class ShowError(val error: String) : SearchEvent
}