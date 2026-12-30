package com.six6.investment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102A43)
private val Blue = Color(0xFF1769AA)
private val Gold = Color(0xFFFFC857)
private val Pale = Color(0xFFF3F7FB)

data class Member(val name: String, val role: String, val contribution: String)
data class Project(val name: String, val type: String, val status: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Six6App() }
    }
}

@Composable
fun Six6App() {
    var page by remember { mutableStateOf("Home") }
    var showLogin by remember { mutableStateOf(true) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Blue, secondary = Gold, background = Pale)
    ) {
        if (showLogin) {
            LoginScreen(username, { username = it }, password, { password = it }) {
                // Demo navigation only. Real authentication will be connected to Firebase next.
                showLogin = false
            }
        } else {
            Scaffold(
                containerColor = Pale,
                topBar = {
                    TopAppBar(
                        title = {
                            Column {
                                Text("SIX-6 Investment", fontWeight = FontWeight.Bold, color = Color.White)
                                Text("TO MAKE DREAMS COME TRUE", fontSize = 10.sp, color = Gold)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Navy),
                        actions = {
                            IconButton(onClick = { showLogin = true }) {
                                Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color.White)
                            }
                        }
                    )
                },
                bottomBar = {
                    NavigationBar(containerColor = Color.White) {
                        listOf("Home", "Members", "Projects", "Accounts").forEach { item ->
                            NavigationBarItem(
                                selected = page == item,
                                onClick = { page = item },
                                icon = {
                                    Icon(
                                        when (item) {
                                            "Home" -> Icons.Default.Dashboard
                                            "Members" -> Icons.Default.Groups
                                            "Projects" -> Icons.Default.Agriculture
                                            else -> Icons.Default.ReceiptLong
                                        }, contentDescription = item
                                    )
                                },
                                label = { Text(item) }
                            )
                        }
                    }
                }
            ) { padding ->
                Box(Modifier.padding(padding).fillMaxSize()) {
                    when (page) {
                        "Home" -> HomeScreen()
                        "Members" -> MembersScreen()
                        "Projects" -> ProjectsScreen()
                        else -> AccountsScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    username: String, onUsername: (String) -> Unit,
    password: String, onPassword: (String) -> Unit,
    onLogin: () -> Unit
) {
    Box(Modifier.fillMaxSize().background(Navy).padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                Modifier.size(92.dp).background(Gold, RoundedCornerShape(26.dp)),
                contentAlignment = Alignment.Center
            ) { Text("6", fontSize = 58.sp, fontWeight = FontWeight.Black, color = Navy) }
            Text("SIX-6 INVESTMENT", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("TO MAKE DREAMS COME TRUE", color = Gold, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = username, onValueChange = onUsername,
                label = { Text("Username") }, singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                    focusedLabelColor = Gold, unfocusedLabelColor = Color.LightGray,
                    focusedBorderColor = Gold, unfocusedBorderColor = Color.LightGray
                ), modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = password, onValueChange = onPassword,
                label = { Text("Password") }, singleLine = true,
                visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                    focusedLabelColor = Gold, unfocusedLabelColor = Color.LightGray,
                    focusedBorderColor = Gold, unfocusedBorderColor = Color.LightGray
                ), modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = onLogin, modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Navy)
            ) { Text("LOGIN", fontWeight = FontWeight.Bold) }
            Text("সদস্যদের জন্য নিরাপদ হিসাব ব্যবস্থাপনা", color = Color.LightGray, fontSize = 12.sp)
            Text("প্রাথমিক UI ডেমো — Firebase login এখনো সংযুক্ত নয়", color = Color(0xFFFFD6D6), fontSize = 10.sp)
        }
    }
}

@Composable
fun HomeScreen() {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Navy)
            Text("গ্রুপের সার্বিক আর্থিক অবস্থা", color = Color.Gray)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryCard("মোট বিনিয়োগ", "৳ ০", Modifier.weight(1f), Blue)
                SummaryCard("বর্তমান ফান্ড", "৳ ০", Modifier.weight(1f), Color(0xFF18845B))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryCard("মোট আয়", "৳ ০", Modifier.weight(1f), Color(0xFF7A55B5))
                SummaryCard("মোট ব্যয়", "৳ ০", Modifier.weight(1f), Color(0xFFB45B37))
            }
        }
        item { SectionTitle("দ্রুত তথ্য") }
        item {
            InfoRow(Icons.Default.Groups, "সদস্য", "৬ জন")
            InfoRow(Icons.Default.Business, "প্রজেক্ট", "এখনো যোগ করা হয়নি")
            InfoRow(Icons.Default.History, "সর্বশেষ লেনদেন", "কোনো তথ্য নেই")
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp)) {
                    Text("গুরুত্বপূর্ণ", fontWeight = FontWeight.Bold, color = Navy)
                    Spacer(Modifier.height(6.dp))
                    Text("এটি অ্যাপের প্রথম UI সংস্করণ। বাস্তব হিসাব সংরক্ষণ, অনলাইন Sync এবং Admin অনুমতি Firebase সংযোগের পর চালু হবে।", color = Color.DarkGray, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun SummaryCard(title: String, amount: String, modifier: Modifier, accent: Color) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(Modifier.padding(14.dp)) {
            Box(Modifier.width(34.dp).height(4.dp).background(accent, RoundedCornerShape(4.dp)))
            Spacer(Modifier.height(10.dp))
            Text(title, color = Color.Gray, fontSize = 12.sp)
            Text(amount, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MembersScreen() {
    val members = listOf(
        Member("Md. Rokibul Hasan", "Admin", "৳ ০"),
        Member("Md. Mokarom Hossain", "Member", "৳ ০"),
        Member("Ariful Islam Suzon", "Member", "৳ ০"),
        Member("Sazidur Rahman Bablu", "Member", "৳ ০"),
        Member("Md. Rasheduzzaman", "Member", "৳ ০"),
        Member("Tufazzal Hossen Tuhin", "Member", "৳ ০")
    )
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { SectionTitle("সদস্য তালিকা") }
        items(members) { member ->
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).background(Pale, RoundedCornerShape(50)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Blue)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(member.name, fontWeight = FontWeight.SemiBold, color = Navy)
                        Text(member.role, color = if (member.role == "Admin") Blue else Color.Gray, fontSize = 12.sp)
                    }
                    Text(member.contribution, fontWeight = FontWeight.Bold, color = Navy)
                }
            }
        }
    }
}

@Composable
fun ProjectsScreen() {
    val projects = listOf(
        Project("কৃষি / জমি", "ফসল ও লিজ", "নতুন প্রজেক্ট"),
        Project("গবাদি পশু", "গরু / খামার", "নতুন প্রজেক্ট"),
        Project("পণ্য ও স্টক", "ক্রয়-বিক্রয়", "নতুন প্রজেক্ট"),
        Project("অন্যান্য", "অন্যান্য বিনিয়োগ", "নতুন প্রজেক্ট")
    )
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { SectionTitle("প্রজেক্টসমূহ") }
        item { Text("প্রজেক্টের আয়, ব্যয়, পাওনা ও লাভ-ক্ষতি আলাদাভাবে রাখা হবে।", color = Color.Gray, fontSize = 13.sp) }
        items(projects) { project ->
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(project.name, fontWeight = FontWeight.Bold, color = Navy, fontSize = 17.sp)
                    Text(project.type, color = Color.Gray, fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(project.status, color = Blue, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun AccountsScreen() {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { SectionTitle("হিসাব ও লেনদেন") }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp)) {
                    Text("লেনদেনের ধরন", fontWeight = FontWeight.Bold, color = Navy)
                    Spacer(Modifier.height(10.dp))
                    listOf("প্রাথমিক বিনিয়োগ", "মাসিক জমা", "প্রজেক্টের আয়", "প্রজেক্টের ব্যয়", "সদস্যের কাছে থাকা গ্রুপ ফান্ড", "ক্রেতার কাছ থেকে পাওনা", "লাভ বণ্টন").forEach {
                        Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Circle, contentDescription = null, tint = Blue, modifier = Modifier.size(8.dp))
                            Spacer(Modifier.width(10.dp))
                            Text(it, color = Color.DarkGray, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
        item {
            Text("এখনো কোনো বাস্তব লেনদেন সংরক্ষিত নেই। Firebase সংযোগের পর Admin এখানে তথ্য যোগ করতে পারবেন।", color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(text, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Navy)
}

@Composable
fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Blue)
        Spacer(Modifier.width(12.dp))
        Text(title, modifier = Modifier.weight(1f), color = Color.DarkGray)
        Text(value, color = Navy, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}
