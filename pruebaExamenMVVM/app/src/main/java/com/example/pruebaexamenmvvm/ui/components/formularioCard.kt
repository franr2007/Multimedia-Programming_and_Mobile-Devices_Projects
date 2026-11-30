package com.example.pruebaexamenmvvm.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun formularioCard(
    nombre: String,
    precio: String,
    onNombreChange: (String) -> Unit,
    onPrecioChange: (String) -> Unit,
    onGuardar: () -> Unit
){
    Column() {

        //Nombre form
        Text(
            "NOMBRE:"
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            label = {Text("NOMBRE")}
        )

        //precio form
        Text(
            "Precio:"
        )

        OutlinedTextField(
            value = precio,
            onValueChange = onPrecioChange,
            label = {Text("precio")}
        )

        //Boton form
        Button(
            onClick = onGuardar
        ) {
            Text("AÑADIR")
        }
    }
}