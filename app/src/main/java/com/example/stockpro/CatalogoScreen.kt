package com.example.stockpro

import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun CatalogoScreen(
    nombre:String,
    navController: NavController,
    vm: StockViewModel
){

    var soloCriticos by remember {
        mutableStateOf(false)
    }

    val productos = if(soloCriticos)
        vm.obtenerProductosEnRiesgo()
    else
        vm.productos

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate("reporte")
                }
            ) {
                Text("R")
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
        ){

            Text(
                "Operario: $nombre",
                fontSize = 20.sp
            )

            Row{

                Button(
                    onClick = {
                        soloCriticos = false
                    }
                ) {
                    Text("Ver Todo")
                }

                Button(
                    onClick = {
                        soloCriticos = true
                    }
                ) {
                    Text("Stock Crítico")
                }
            }

            LazyColumn{

                items(productos){

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {

                                navController.navigate(
                                    "editar/${it.id}"
                                )
                            }
                    ){

                        Column(
                            modifier =
                                Modifier.padding(10.dp)
                        ){

                            Text(it.nombre)

                            Text(
                                "Precio: $${it.precio}"
                            )

                            Text(
                                "Stock: ${it.stockActual}",
                                color =
                                    if(it.stockActual < 5)
                                        Color.Red
                                    else
                                        Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}