package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.newsapp.ui.theme.NewsAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAPPTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { SearchTopBar() }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NewsPage()
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchTopBar() {
    var searchText by remember { mutableStateOf("") }
    TopAppBar(
        title = {
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                placeholder = { Text("Buscar") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Buscar")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

        }
    )
}

@Composable
fun NewsPage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Tabs
        var selectedTab by remember { mutableStateOf(0) }
        val tabs = listOf("Noticias", "Eventos", "Clima")

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, text ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { if (index == 0) selectedTab = index }, // Solo "Noticias" habilitado
                    enabled = index == 0,
                    text = { Text(text) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
// Últimas noticias
        Text("Últimas noticias", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Box(
                    modifier = Modifier
                        .size(width = 220.dp, height = 120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF7B61FF)),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "El presidente de USA anunció nuevas medidas económicas.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .size(width = 220.dp, height = 120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF7B61FF)),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Se inaugura la feria tecnológica en Silicon Valley.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .size(width = 220.dp, height = 120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF7B61FF)),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Investigadores descubren nueva especie marina.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
        }

// Alrededor del mundo
        Text("Alrededor del mundo", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxHeight()
        ) {
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Protestas en Francia por reformas laborales.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Terremoto sacude la costa de Japón.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Cumbre mundial sobre cambio climático en Alemania.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Avances en la exploración de Marte.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Crisis política en Sudamérica.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Gray),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Innovación tecnológica en energía renovable.",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NewsAPPTheme {
            NewsPage()
    }
}

