package com.bye7.animeexplorer.ui.theme.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bye7.animeexplorer.data.AnimeRepository
import com.bye7.animeexplorer.data.model.AnimeDetail
import com.bye7.animeexplorer.data.model.AnimeSummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AnimeViewModel(context: Context) : ViewModel() {
    private val repo = AnimeRepository(context)

    private val _list = MutableStateFlow<List<AnimeSummary>>(emptyList())
    val list: StateFlow<List<AnimeSummary>> = _list

    private val _detail = MutableStateFlow<AnimeDetail?>(null)
    val detail: StateFlow<AnimeDetail?> = _detail

    fun loadList(query: String? = null, fromFile: Boolean = false) {
        viewModelScope.launch {
            _list.value = repo.fetchList(query, fromFile)
        }
    }

    fun loadDetail(id: Int, fromFile: Boolean = false) {
        viewModelScope.launch {
            _detail.value = repo.fetchDetail(id, fromFile)
        }
    }

    class AnimeViewModelFactory(private val context: Context) :
        androidx.lifecycle.ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(AnimeViewModel::class.java)) {
                return AnimeViewModel(context) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }

}