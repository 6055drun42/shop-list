package com.example.shoppinglist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.data.ShoppingItem
import com.example.shoppinglist.data.ThemeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingViewModel(application: Application) : AndroidViewModel(application) {

    private val themeRepository = ThemeRepository(application)

    val isDarkTheme: StateFlow<Boolean> = themeRepository.isDarkTheme.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    private val _items = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val items: StateFlow<List<ShoppingItem>> = _items

    fun addItem(name: String) {
        if (name.isBlank()) return
        _items.value = _items.value + ShoppingItem(name = name.trim())
    }

    fun toggleItem(id: Long) {
        _items.value = _items.value.map { item ->
            if (item.id == id) item.copy(isDone = !item.isDone) else item
        }
    }

    fun deleteItem(id: Long) {
        _items.value = _items.value.filter { it.id != id }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            themeRepository.setDarkTheme(enabled)
        }
    }
}
