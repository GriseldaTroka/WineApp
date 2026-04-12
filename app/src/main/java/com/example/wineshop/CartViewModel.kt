package com.example.wineshop

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class CartItem(val wine: Wine, val qty: Int)

class CartViewModel : ViewModel() {

    private val _items = MutableStateFlow<List<CartItem>>(emptyList())
    val items: StateFlow<List<CartItem>> = _items

    fun addToCart(wine: Wine) {
        _items.update { current ->
            val existing = current.firstOrNull { it.wine.id == wine.id }
            if (existing == null) current + CartItem(wine, 1)
            else current.map { if (it.wine.id == wine.id) it.copy(qty = it.qty + 1) else it }
        }
    }

    fun increase(wineId: String) {
        _items.update { current ->
            current.map { if (it.wine.id == wineId) it.copy(qty = it.qty + 1) else it }
        }
    }

    fun decrease(wineId: String) {
        _items.update { current ->
            current.mapNotNull {
                if (it.wine.id != wineId) it
                else {
                    val newQty = it.qty - 1
                    if (newQty <= 0) null else it.copy(qty = newQty)
                }
            }
        }
    }

    fun remove(wineId: String) {
        _items.update { current -> current.filterNot { it.wine.id == wineId } }
    }

    fun clear() {
        _items.value = emptyList()
    }

    fun total(): Double = _items.value.sumOf { it.wine.price * it.qty }

    fun itemCount(): Int = _items.value.sumOf { it.qty }
}