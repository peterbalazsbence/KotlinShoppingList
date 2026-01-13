package com.example.kotlinshoppinglist.data

import kotlinx.coroutines.flow.Flow

class ShoppingRepository(private val dao: ShoppingDao) {
    val items: Flow<List<ShoppingItem>> = dao.getAll()

    suspend fun add(name: String, quantity: Int) {
        dao.insert(ShoppingItem(name = name.trim(), quantity = quantity))
    }

    suspend fun update(item: ShoppingItem, newName: String, newQuantity: Int) {
        dao.update(item.copy(name = newName.trim(), quantity = newQuantity))
    }

    suspend fun delete(item: ShoppingItem) {
        dao.delete(item)
    }
}
