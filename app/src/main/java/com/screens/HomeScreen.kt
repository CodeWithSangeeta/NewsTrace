package com.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.practice.newstrace.AuthViewModel
import com.practice.newstrace.ScrapeViewModel
import java.time.LocalDate

@Composable
fun HomeScreen(modifier: Modifier,navController: NavController,viewModel: ScrapeViewModel = viewModel()) {
    val recentSearches = listOf(
        Triple("TechCrunch", "techcrunch.com", "Done" to "12 journalists"),
        Triple("The Verge", "theverge.com", "Done" to "8 journalists"),
        Triple("BBC News", "bbc.com/news", "Processing" to null)
    )

    val today = LocalDate.now()
    val selectedIndex = remember { mutableStateOf(0) }
    var siteName by remember { mutableStateOf("") }
    val response by viewModel.response.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 10.dp,
                modifier = Modifier.height(64.dp)
            ) {
                val items = listOf("Home", "Saved", "Profile")
                val icons = listOf(
                    Icons.Default.Home,
                    Icons.Default.Bookmark,
                    Icons.Default.Person
                )

                items.forEachIndexed { index, label ->
                    NavigationBarItem(
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label) },
                        selected = selectedIndex.value == index,
                        onClick = { selectedIndex.value = index }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            Spacer(Modifier.height(24.dp))
            Text(
                "Welcome Back!",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 18.dp)
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "Track journalists and media intelligence",
                color = Color.Gray,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 18.dp)
            )
            Spacer(Modifier.height(18.dp))

            OutlinedTextField(
                value = siteName,
                onValueChange = { siteName = it },
                modifier = Modifier
                    .padding(horizontal = 18.dp)
                    .fillMaxWidth(),
                placeholder = { Text("Enter news site name(e.g.,The Hindu)") },
                leadingIcon = { Icon(Icons.Default.Public, null) },
                shape = RoundedCornerShape(18.dp),
                singleLine = true
            )

            Spacer(Modifier.height(14.dp))
            Button(
                onClick = { viewModel.fetchJournalists(siteName) },
                modifier = Modifier
                    .padding(horizontal = 18.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2760FF))
            ) {
                Icon(Icons.Default.Search, contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Text("Fetch Data", fontWeight = FontWeight.Medium, color = Color.White)
            }

            when {
                isLoading -> Text("Loading...")
                error != null -> Text("Error: $error", color = Color.Red)
                response != null -> {
                    LazyColumn {
                        items(response!!.journalists) { j ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(j.name, fontWeight = FontWeight.Bold)
                                    Text(j.designation)
                                    j.email?.let { Text(it, color = Color.Gray) }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(30.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Recent Searches", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                        Text(
                            "View All",
                            color = Color(0xFF2760FF),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(Modifier.height(6.dp))
                    Column(Modifier.padding(horizontal = 6.dp)) {
                        recentSearches.forEachIndexed { i, (title, url, statusPair) ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(18.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        Modifier
                                            .size(48.dp)
                                            .background(
                                                Color(0xFF2760FF),
                                                RoundedCornerShape(12.dp)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            when (i) {
                                                0 -> Icons.Default.TrendingUp
                                                1 -> Icons.Default.MyLocation
                                                else -> Icons.Default.Article
                                            },
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }
                                    Spacer(Modifier.width(14.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            title,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 16.sp
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                Icons.Default.Public,
                                                contentDescription = null,
                                                tint = Color(0xFFAAAAAA),
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(url, color = Color.Gray, fontSize = 14.sp)
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                Icons.Default.CalendarToday,
                                                contentDescription = null,
                                                tint = Color(0xFFAAAAAA),
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(
                                                "Oct ${24 - i}, 2025",
                                                color = Color.Gray,
                                                fontSize = 14.sp
                                            )
                                            if (statusPair.second != null) {
                                                Spacer(Modifier.width(14.dp))
                                                Text(
                                                    statusPair.second!!,
                                                    color = Color(0xFF2760FF),
                                                    fontWeight = FontWeight.SemiBold,
                                                    fontSize = 14.sp,
                                                    modifier = Modifier.clickable { }
                                                )
                                            }
                                        }
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        statusPair.first,
                                        color = if (statusPair.first == "Done") Color(0xFF39B87F) else Color(
                                            0xFFFFB266
                                        ),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier
                                            .background(
                                                color = if (statusPair.first == "Done") Color(
                                                    0xFFEDF9F3
                                                ) else Color(0xFFFFFAF3),
                                                shape = RoundedCornerShape(50)
                                            )
                                            .padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(80.dp))
                }
            }

        }
    }
}
