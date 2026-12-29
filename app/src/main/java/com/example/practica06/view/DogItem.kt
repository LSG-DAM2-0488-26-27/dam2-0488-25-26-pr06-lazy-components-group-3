
package com.example.practica06.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.practica06.model.Dog

@Composable
fun DogItem(
    dog: Dog,
    onSelectedItem: (Int) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onSelectedItem(dog.id)
            }
    ) {

        Row(
            modifier = Modifier.padding(10.dp)
        ) {

            Image(
                painter = painterResource(id = dog.image),
                contentDescription = dog.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(110.dp)
            )

            Column(
                modifier = Modifier
                    .padding(start = 15.dp)
                    .align(androidx.compose.ui.Alignment.CenterVertically)
            ) {

                Text(
                    text = dog.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = dog.breed
                )
            }
        }
    }
}
