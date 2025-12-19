package com.example.cleancodemvi.presentation.navigation

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

var OMG: String = "jyotsna"

@Composable
fun SignUpScreen(onItemClick: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Something...") },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("This is SignUp screen")

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (text.isNotEmpty()) {
                    onItemClick(text)
                } else {
                    Toast.makeText(context, "Please enter something", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        ) {
            Text("Go to Login Screen")
        }


        Spacer(modifier = Modifier.height(30.dp))

        LazyColumn {
            getLiist()
            items(getLiist()) {
                Text(
                    text = it,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable {
                            onItemClick(it)
                            OMG = it
                        })

            }
        }
    }
}

fun getLiist(): List<String> {

    return listOf(
        "Prinfdsgsu",
        "Anufdgag",
        "Ashadfgu",
        "Amoadfggh",
        "Papdsaa",
        "Masaga",
        "Susagnny"
    )
}


val user1 = User("Prinsu", 33)
val user2 = User("Prinsu2", 34)
val user3 = User("Prinsu3", 35)
val user4 = User("Prinsu4", 36)
var users = listOf(user1, user2, user3, user4)
