package com.example.pruebaexamenmvvm.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.pruebaexamenmvvm.model.producte

@Composable
fun producteCard(
    producte: producte,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
){
    Card() {
        Row() {
            //nombre
            Text(
                producte.nombre
            )

            //precio
            Text(
                "${producte.precio} €"
            )

            Card() {
                //boton editar
                Button(
                    onClick = onEditar
                ) {
                    Text("EDITAR")
                }

                //boton eliminar
                Button(
                    onClick = onEliminar
                ) {
                    Text("ELIMINAR")
                }
            }
        }
    }
}