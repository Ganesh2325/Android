package com.example.myfirstapplication
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.tooling.preview.Preview
class CA1 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartLearningScreen()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(showBackground = true)
fun SmartLearningScreen() {
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "AI", "Web", "Android")
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Smart Learning") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                CategoryDropdown(categories, selectedCategory) {
                    selectedCategory = it
                }
            }
            item {
                Text(
                    "Overall Progress",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(8.dp)
                )
                LinearProgressIndicator(
                    progress = 0.7f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                )
            }
            items(5) { index ->
                CourseItem("Course $index")
            }
            item {
                Text(
                    "Featured Technologies",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(8.dp)
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.height(200.dp)
                ) {
                    items(4) {
                        Card(modifier = Modifier.padding(8.dp)) {
                            Text(
                                "Tech $it",
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun CategoryDropdown(
    categories: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Column(modifier = Modifier.padding(8.dp)) {
        Button(onClick = { expanded = true }) {
            Text("Category: $selected")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            categories.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelected(it)
                        expanded = false
                    }
                )
            }
        }
    }
}
@Composable
fun CourseItem(title: String) {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(title, fontSize = 18.sp)
        Row {
            repeat(5) {
                Text("⭐")
            }
        }
    }
}