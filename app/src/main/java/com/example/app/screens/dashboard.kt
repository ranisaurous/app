package com.example.app.screens

import  android.R.attr.shape
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CheckboxDefaults.colors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.app.data.AuthViewModel

data class DashboardItem(val title: String, val icon: ImageVector, val color: Color)
data class Deadline(val name: String, val date: String, val color: Color)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController) {
    val context=LocalContext.current
    val myauth= AuthViewModel(navController,context)
    val items = listOf(
        DashboardItem("Find", Icons.Default.Search, Color(0xFF2196F3)),
        DashboardItem("Applied", Icons.AutoMirrored.Filled.Assignment, Color(0xFF4CAF50)),
        DashboardItem("Docs", Icons.Default.Folder, Color(0xFF9C27B0)),
        DashboardItem("Eligibility", Icons.Default.VerifiedUser, Color(0xFF00BCD4)),
        DashboardItem("Chat", Icons.AutoMirrored.Filled.Chat, Color(0xFFFF9800)),
        DashboardItem("Guides", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF607D8B)),
        DashboardItem("Profile", Icons.Default.Person, Color(0xFF3F51B5)),
        DashboardItem("Settings", Icons.Default.Settings, Color(0xFF795548))
    )

    val deadlines = listOf(
        Deadline("STEM Grant", "Oct 15", Color(0xFFFF5252)),
        Deadline("Art Award", "Oct 22", Color(0xFFFFD740)),
        Deadline("Women in Tech", "Nov 01", Color(0xFF40C4FF))
    )

    val mainBlue = Color(0xFF0D47A1)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("ScholarDash", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                        Text("Empowering your education", fontSize = 12.sp, fontWeight = FontWeight.Normal)
                    }
                },
                actions = {
                    IconButton(onClick = {myauth.signout()}) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout")
                    }
                    Button(onClick = {},
                    ) {
                        Text(
                            text = "Add Product",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                colors = topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = mainBlue,
                    actionIconContentColor = mainBlue
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Header Welcome
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(mainBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text("KW", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Welcome back,", fontSize = 14.sp, color = Color.Gray)
                    Text("Scholar Student", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            var username by remember { mutableStateOf("Loading") }
            LaunchedEffect(Unit) {
                myauth.getCurrentUserName{
                    username=it
                }
            }
            Text(text="Welcome $username",
                color=Color.Cyan)

            // Featured Scholarship Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = mainBlue)
            ) {
                Box(modifier = Modifier.padding(24.dp)) {
                    Column {
                        Text("Featured Scholarship", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Global Excellence Grant", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Amount: $10,000", color = Color(0xFFFFD740), fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = mainBlue),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Quick Apply", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Upcoming Deadlines Row
            Text("Upcoming Deadlines", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(deadlines) { deadline ->
                    DeadlineCard(deadline)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Grid Menu
            Text("Dashboard", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(items) { item ->
                    DashboardMenuItem(item)
                }
            }
        }
    }
}

@Composable
fun DeadlineCard(deadline: Deadline) {
    Surface(
        color = deadline.color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.width(140.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(deadline.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
            Text(deadline.date, fontSize = 12.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .height(4.dp)
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .background(deadline.color)
            )
        }
    }
}

@Composable
fun DashboardMenuItem(item: DashboardItem) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { }
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = item.color,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(item.title, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.DarkGray)
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    DashboardScreen(rememberNavController())
}
