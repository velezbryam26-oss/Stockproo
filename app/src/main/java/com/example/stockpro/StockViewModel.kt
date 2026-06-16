package com.example.stockpro.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.stockpro.Producto

class StockViewModel : ViewModel() {

    private val _productos = mutableStateListOf(
        Producto(1,"Laptop","Dell Inspiron",800.0,10),
        Producto(2,"Mouse","Logitech",20.0,3),
        Producto(3,"Teclado","Redragon",50.0,8),
        Producto(4,"Monitor","Samsung",250.0,2),
        Producto(5,"Impresora","HP",150.0,0),
        Producto(6,"USB","Kingston 64GB",12.0,4)
    )

    val productos = _productos

    fun obtenerProducto(id:Int): Producto? {
        return _productos.find { it.id == id }
    }

    fun actualizarStock(id:Int, nuevaCantidad:Int) {

        val index = _productos.indexOfFirst {
            it.id == id
        }

        if(index != -1){

            _productos[index] =
                _productos[index].copy(
                    stockActual = nuevaCantidad
                )
        }
    }

    fun calcularValorTotalInventario(): Double {

        return _productos.sumOf {
            it.precio * it.stockActual
        }
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {

        return _productos.filter {
            it.stockActual < 5
        }
    }

    fun totalStockCero(): Int {

        return _productos.count {
            it.stockActual == 0
        }
    }
}