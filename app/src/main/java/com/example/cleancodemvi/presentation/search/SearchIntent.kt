package com.example.cleancodemvi.presentation.search

sealed interface SearchIntent {

    data class EnterSearchQuery(val query : String) : SearchIntent
}