package com.example.stockpro

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun EditarScreen(
    id:Int,
    vm: StockViewModel,
    navController: NavController
){

    val producto =
        vm.obtenerProducto(id)

    producto?.let {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
        ){

            Text(
                it.nombre,
                fontSize = 28.sp
            )

            Text(it.descripcion)

            Spacer(
                Modifier.height(20.dp)
            )

            Text(
                "Stock: ${it.stockActual}",
                fontSize = 30.sp
            )

            Row{

                Button(
                    onClick = {

                        vm.actualizarStock(
                            it.id,
                            it.stockActual + 1
                        )
                    }
                ) {
                    Text("+1")
                }

                Spacer(
                    Modifier.width(10.dp)
                )

                Button(
                    onClick = {

                        vm.actualizarStock(
                            it.id,
                            it.stockActual - 1
                        )
                    },

                    enabled =
                        it.stockActual > 0
                ) {

                    Text("-1")
                }
            }

            Spacer(
                Modifier.height(20.dp)
            )

            Button(
                onClick = {

                    navController.popBackStack()
                }
            ) {

                Text("Guardar y Volver")
            }
        }
    }
}

