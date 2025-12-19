package com.example.cleancodemvi.presentation.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(onItemClick:(String) -> Unit, userName: String?) {
    var clickedItem by rememberSaveable { mutableStateOf("")  }

    Column(modifier = Modifier.fillMaxSize()
        .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(20.dp))
        Text("This is home screen: $userName")
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {onItemClick(clickedItem)}) {
            Text("Go to profile screen")
        }

        Spacer(modifier = Modifier.height(30.dp))

        LazyColumn {getList()
            items(getList()) {it ->
                Text( text = it,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable{
                            onItemClick(it)
                            clickedItem = it
                        }
                )
                HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
            }
        }
    }
}

fun getList() : List<String> {
    return listOf("Prinsu", "Anu", "Ashu", "Amogh", "Papa", "Maa", "Sunny")
}