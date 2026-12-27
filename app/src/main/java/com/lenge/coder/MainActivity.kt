package com.lenge.coder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF07152B)
private val Blue = Color(0xFF1769FF)
private val Cyan = Color(0xFF22D3EE)

data class Course(
    val name: String,
    val icon: String,
    val description: String,
    val level: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LengeCoderApp()
        }
    }
}

@Composable
fun LengeCoderApp() {
    var english by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<Course?>(null) }

    val courses = listOf(
        Course("Python", "🐍", "Programming and automation", "Beginner"),
        Course("HTML", "🌐", "Build web pages", "Beginner"),
        Course("CSS", "🎨", "Design beautiful websites", "Beginner"),
        Course("JavaScript", "⚡", "Make websites interactive", "Intermediate"),
        Course("SQL", "🗄️", "Learn databases", "Beginner"),
        Course("C++", "💻", "Programming fundamentals", "Intermediate"),
        Course("Java", "☕", "Object-oriented programming", "Intermediate"),
        Course("Kotlin", "📱", "Android application development", "Advanced")
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("LENGE CODER", color = Color.White,
                            fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        Text("LEARN • CODE • BUILD", color = Cyan, fontSize = 11.sp)
                    }

                    Text(
                        if (english) "EN" else "FR",
                        color = Color.White,
                        modifier = Modifier
                            .background(Blue, RoundedCornerShape(12.dp))
                            .clickable { english = !english }
                            .padding(12.dp)
                    )
                }

                if (selected == null) {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                if (english) "Welcome to coding!" else "Bienvenue dans le monde du code !",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (english) "Choose a language and start learning."
                                else "Choisis un langage et commence à apprendre.",
                                color = Cyan,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }

                        item {
                            Text(
                                if (english) "PROGRAMMING COURSES" else "COURS DE PROGRAMMATION",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        }

                        items(courses) { course ->
                            CourseCard(course) {
                                selected = course
                            }
                        }

                        item {
                            Text(
                                "Powered by LENGE TECHNOLOGIES",
                                color = Cyan,
                                modifier = Modifier.padding(20.dp)
                            )
                        }
                    }
                } else {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            "← " + if (english) "Back to courses" else "Retour aux cours",
                            color = Cyan,
                            modifier = Modifier.clickable { selected = null }
                        )

                        Spacer(Modifier.height(30.dp))

                        Text(selected!!.icon, fontSize = 48.sp)
                        Text(
                            selected!!.name,
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(selected!!.description, color = Cyan)

                        Spacer(Modifier.height(25.dp))

                        Text(
                            if (english) "Your first lesson" else "Ta première leçon",
                            color = Color.White,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            if (english) "Learn the basics, understand the syntax and practice with examples."
                            else "Apprends les bases, comprends la syntaxe et entraîne-toi avec des exemples.",
                            color = Color.LightGray,
                            fontSize = 16.sp
                        )

                        Spacer(Modifier.height(20.dp))

                        Text(
                            "LENGE CODER • ${selected!!.level}",
                            color = Cyan
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CourseCard(course: Course, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF102747), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(course.icon, fontSize = 30.sp)
        Spacer(Modifier.width(15.dp))
        Column {
            Text(course.name, color = Color.White,
                fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(course.description, color = Color.LightGray, fontSize = 12.sp)
        }
        Spacer(Modifier.weight(1f))
        Text("›", color = Cyan, fontSize = 28.sp)
    }
}
