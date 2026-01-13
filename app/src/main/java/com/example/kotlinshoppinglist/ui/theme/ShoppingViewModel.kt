package com.example.kotlinshoppinglist.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinshoppinglist.data.ShoppingItem
import com.example.kotlinshoppinglist.data.ShoppingRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingViewModel(
    private val repo: ShoppingRepository
) : ViewModel() {

    val items: StateFlow<List<ShoppingItem>> =
        repo.items.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addItem(name: String, quantity: Int) {
        viewModelScope.launch { repo.add(name, quantity) }
    }

    fun updateItem(item: ShoppingItem, name: String, quantity: Int) {
        viewModelScope.launch { repo.update(item, name, quantity) }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch { repo.delete(item) }
    }
}
