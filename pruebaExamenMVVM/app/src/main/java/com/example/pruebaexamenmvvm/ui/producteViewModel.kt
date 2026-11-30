package com.example.pruebaexamenmvvm.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pruebaexamenmvvm.model.producte

class ProducteViewModel : ViewModel() {
    var uiState by mutableStateOf(producteUiState())
        private set

    private var siguienteId = 1

    init {
        val exemples = listOf(
            producte(1, "Teclat", 25.0),
            producte(2, "Ratolí", 15.0),
            producte(3, "Monitor", 150.0)
        )

        uiState = producteUiState(exemples)
        siguienteId = (exemples.maxOfOrNull { it.id } ?: 0) + 1
    }

    fun agregarProducte(
        nombre: String,
        precio: String
    ): Boolean{
        val nombreLimpio = nombre.trim()
        val precio = precio.replace(",",".").toDoubleOrNull()

        if (nombreLimpio.isBlank() || precio == null || precio <= 0){
            return false
        }

        val nuevoProducto = producte (
            id = siguienteId++,
            nombre = nombreLimpio,
            precio = precio
        )

        uiState = uiState.copy(
            productos = uiState.productos +nuevoProducto
        )

        return true
    }

    fun eliminarProducte(
        id: Int
    ){
        uiState = uiState.copy(
            productos = uiState.productos.filterNot {
                it.id == id
            }
        )
    }

    fun editarProducte(
        id: Int,
        nombre: String,
        precio: String
    ): Boolean {
        val nombreLimpio = nombre.trim()
        val precio = precio.replace(",",".").toDoubleOrNull()

        if (nombreLimpio.isBlank() || precio == null || precio <= 0){
            return false
        }

        uiState = uiState.copy(
            productos = uiState.productos.map { producte ->
                if (producte.id == id){
                    producte.copy(
                        nombre = nombreLimpio,
                        precio = precio
                    )
                }
                else{
                    producte
                }
            }
        )

        return true
    }
}