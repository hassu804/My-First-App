package com.example.hassan_application

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hassan_application.ui.theme.HassanApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HassanApplicationTheme {
                val names = listOf(
                    "Ali", "Sara", "Ahmed", "Zara", "Mubashar", "Hassan",
                    "Ayesha", "Bilal", "Fatima", "Omar", "Sana", "Usman",
                    "Hina", "Hamza", "Zain"
                )
                Scaffold { paddingValues ->
                    Column(modifier = Modifier.padding(paddingValues)) {
                        TitleText("Person List")
                        PersonList(names = names)
                    }
                }
            }
        }
    }
}

@Composable
fun TitleText(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun PersonList(names: List<String>, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var selectedPerson by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(names) { name ->
            PersonCard(
                name = name,
                isSelected = name == selectedPerson,
                onClick = {
                    selectedPerson = name
                    Toast.makeText(context, "$name clicked!", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}

@Composable
fun PersonCard(name: String, isSelected: Boolean = false, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFBBDEFB) else MaterialTheme.colorScheme.surface
        )
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PersonListPreview() {
    HassanApplicationTheme {
        Column {
            TitleText("Person List")
            PersonList(names = listOf(
                "Hassan", "Sara", "Ahmed", "Zara", "Mubashar", "Hassan",
                "Ayesha", "Bilal", "Fatima", "Omar", "Sana", "Usman",
                "Hina", "Hamza", "Zain"
            ))
        }
    }
}
