package com.example.pruebaexamenmvvm.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pruebaexamenmvvm.ui.ProducteViewModel
import com.example.pruebaexamenmvvm.ui.components.formularioCard
import com.example.pruebaexamenmvvm.ui.components.producteCard

@Composable
fun producteScreen() {

    val viewModel: ProducteViewModel = viewModel()
    val estado = viewModel.uiState

    var nombre by rememberSaveable { mutableStateOf("") }
    var precio by rememberSaveable { mutableStateOf("") }
    var idEnEdicion by rememberSaveable { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Gestión de productos",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        item {
            formularioCard(
                nombre = nombre,
                precio = precio,
                onNombreChange = {nombre = it},
                onPrecioChange = {precio = it},
                onGuardar = {
                    val correcto = if (idEnEdicion == null) {
                        viewModel.agregarProducte(nombre,precio)
                    } else {
                        viewModel.editarProducte(
                            idEnEdicion!!,
                            nombre,
                            precio
                        )
                    }

                    if (correcto) {
                        nombre = ""
                        precio = ""
                        idEnEdicion = null
                    }
                }
            )
        }

        item {
            Text(
                text = "Productos creados:",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items (
            items = estado.productos,
            key = {it.id}
        ) { producte ->
            producteCard(
                producte = producte,
                onEditar = {
                    nombre = producte.nombre
                    precio = producte.precio.toString()
                    idEnEdicion = producte.id
                },
                onEliminar = {
                    viewModel.eliminarProducte(producte.id)
                }
            )
        }
    }
}