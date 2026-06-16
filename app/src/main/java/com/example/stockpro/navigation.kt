package com.example.stockpro.navigation

sealed class Screen(val route:String){

    object Login: Screen("login")

    object Catalogo:
        Screen("catalogo/{nombre}"){

        fun createRoute(nombre:String)=
            "catalogo/$nombre"
    }

    object Editar:
        Screen("editar/{id}"){

        fun createRoute(id:Int)=
            "editar/$id"
    }

    object Reporte:
        Screen("reporte")
}