
package com.example.practica06.nav

sealed class Routes(val route: String) {

    object DogList : Routes("DogList")

    object DetailScreen : Routes("DetailScreen/{dogId}") {

        fun createRoute(dogId: Int) =
            "DetailScreen/$dogId"
    }
}
