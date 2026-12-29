package com.example.practica06.model
import androidx.annotation.DrawableRes

data class Dog(
    val id: Int,
    val name: String,
    val breed: String,
    val description: String,

    @DrawableRes val image: Int

)
