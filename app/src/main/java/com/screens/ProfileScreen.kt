package com.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun ProfileScreen(navController: NavHostController /* pass your navController here */) {
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color(0xFF225FF6), Color(0xFF3583EF))))
                    .height(180.dp),
                contentAlignment = Alignment.TopStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Text("Profile", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Medium)
                }
            }
        },
        containerColor = Color(0xFFF7F9FC)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Top half (profile info)
            Box(
                modifier = Modifier
                    .offset(y = (-60).dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 24.dp, horizontal = 20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Avatar
                            Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(Color(0xFF7A5AFF), Color(0xFF3583EF))
                                        ),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("JD", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text("John Doe", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                                Text("john.doe@example.com", color = Color.Gray, fontSize = 16.sp)
                            }
                        }
                        Spacer(Modifier.height(20.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("47", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("Searches", color = Color.Gray, fontSize = 14.sp)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("234", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("Profiles", color = Color.Gray, fontSize = 14.sp)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("18", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("Saved", color = Color.Gray, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }

            // Lower half (scrollable menu)
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 16.dp, start = 8.dp, end = 8.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Person,
                        title = "Edit Profile",
                        subtitle = "Update your personal information"
                    ) { navController.navigate("editProfileRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Notifications,
                        title = "Notifications",
                        subtitle = "Manage your notification preferences"
                    ) { navController.navigate("notificationsRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Security,
                        title = "Privacy & Security",
                        subtitle = "Control your privacy settings"
                    ) { navController.navigate("privacyRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Star,
                        title = "Subscription",
                        subtitle = "Manage your plan and billing"
                    ) { navController.navigate("subscriptionRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Info,
                        title = "Help & Support",
                        subtitle = "Get help and contact support"
                    ) { navController.navigate("helpRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.List,
                        title = "Terms & Privacy",
                        subtitle = "Read our terms and privacy policy"
                    ) { navController.navigate("privacyPolicyRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Settings,
                        title = "Settings",
                        subtitle = null
                    ) { navController.navigate("settingsRoute") }
                }
                item {
                    ProfileMenuItem(
                        icon = Icons.Default.Logout,
                        title = "Logout",
                        subtitle = null,
                        iconColor = Color.Red,
                        textColor = Color.Red
                    ) { /* Handle logout */ }
                }
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Version 1.0.0",
                        color = Color.Gray,
                        fontSize = 15.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    iconColor: Color = Color(0xFF225FF6),
    textColor: Color = Color.Unspecified,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(1.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 12.dp)
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .background(Color(0x11225FF6), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor)
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Medium, color = textColor, fontSize = 16.sp)
                subtitle?.let {
                    Text(it, color = Color.Gray, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color(0xFFAAAAAA))
        }
    }
}
