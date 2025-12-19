package com.example.cleancodemvi.presentation.search

import com.example.cleancodemvi.domain.domainModel.DomainImageModel

data class SearchState(
    val query : String = "",
    val datas : List<DomainImageModel> = emptyList(),
    var isLoading : Boolean = false

)