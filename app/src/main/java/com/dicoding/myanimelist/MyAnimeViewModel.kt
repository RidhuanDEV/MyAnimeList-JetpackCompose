package com.dicoding.myanimelist

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MyAnimeViewModel(private val repository: MyAnimeRepository) : ViewModel() {
    private val _anime = MutableStateFlow(
        repository.getAnime()
            .sortedBy { it.name }
            .groupBy { it.name[0] }
    )
    val anime: StateFlow<Map<Char, List<Anime>>>get() = _anime

    private val _query = mutableStateOf("")
    val query : State<String> get() = _query

    fun search(newQuery : String) {
        _query.value = newQuery
        _anime.value = repository.searchAnime(_query.value)
            .sortedBy { it.name }
            .groupBy { it.name[0] }
    }
}

class ViewModelFactory(private val repository: MyAnimeRepository) : ViewModelProvider.NewInstanceFactory() {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MyAnimeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MyAnimeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }

}