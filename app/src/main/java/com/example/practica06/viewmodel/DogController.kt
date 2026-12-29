package com.example.practica06.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

import com.example.practica06.R
import com.example.practica06.model.Dog

class DogController : ViewModel() {

    private val _dogs = MutableLiveData<List<Dog>>()

    val dogs: LiveData<List<Dog>> = _dogs

    init {
        loadDogs()
    }

    private fun loadDogs() {

        val dogList = mutableListOf<Dog>()

        dogList.add(
            Dog(
                1,
                "Max",
                "Labrador",
                "És un gos amable, juganer i familiar.",
                R.drawable.dog1
            )
        )

        dogList.add(
            Dog(
                2,
                "Rocky",
                "Beagle",
                "És un gos curiós i molt actiu.",
                R.drawable.dog2
            )
        )

        dogList.add(
            Dog(
                3,
                "Luna",
                "Dalmatian",
                "És conegut pel seu pelatge amb taques.",
                R.drawable.dog3
            )
        )

        dogList.add(
            Dog(
                4,
                "Thor",
                "Husky",
                "És un gos resistent i molt enèrgic.",
                R.drawable.dog4
            )
        )

        dogList.add(
            Dog(
                5,
                "Toby",
                "Pug",
                "És un gos petit, tranquil i afectuós.",
                R.drawable.dog5
            )
        )

        dogList.add(
            Dog(
                6,
                "Bella",
                "Poodle",
                "És intel·ligent i aprèn amb facilitat.",
                R.drawable.dog6
            )
        )

        dogList.add(
            Dog(
                7,
                "Bruno",
                "Bulldog",
                "És tranquil i molt company.",
                R.drawable.dog7
            )
        )

        dogList.add(
            Dog(
                8,
                "Duke",
                "German Shepherd",
                "És intel·ligent, lleial i protector.",
                R.drawable.dog8
            )
        )

        _dogs.value = dogList
    }
}
