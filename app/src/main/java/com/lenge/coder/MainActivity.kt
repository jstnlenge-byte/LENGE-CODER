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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF1769FF)
private val Navy = Color(0xFF101B38)
private val Cyan = Color(0xFF16BFE5)
private val Background = Color(0xFFF5F7FC)
private val CardColor = Color.White
private val TextDark = Color(0xFF18233D)
private val Muted = Color(0xFF7C879C)

data class Lesson(
    val title: String,
    val explanation: String,
    val example: String
)

data class Course(
    val name: String,
    val description: String,
    val level: String,
    val progress: Float,
    val lessons: List<Lesson>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LengeCoderApp() }
    }
}

private fun courseData(): List<Course> = listOf(
    Course("Python", "Programmation et automatisation", "Débutant", 0.15f,
        listOf(
            Lesson("Introduction à Python",
                "Python est un langage de programmation utilisé pour créer des applications, automatiser des tâches et analyser des données.",
                "print(\"Bonjour LENGE CODER !\")"),
            Lesson("Les variables",
                "Une variable permet de conserver une information afin de la réutiliser dans un programme.",
                "nom = \"Justin\"\nage = 20\nprint(nom)"),
            Lesson("Les types de données",
                "Python utilise notamment les chaînes de caractères, les nombres entiers, les nombres décimaux et les booléens.",
                "nom = \"Justin\"\nage = 20\nprix = 12.5\nactif = True")
        )
    ),
    Course("HTML", "Création de pages web", "Débutant", 0f,
        listOf(
            Lesson("Introduction au HTML",
                "HTML est le langage de balisage qui organise le contenu d'une page web.",
                "<h1>Bonjour le monde</h1>\n<p>Ma première page web.</p>"),
            Lesson("Structure d'une page",
                "Une page HTML contient généralement html, head et body.",
                "<!DOCTYPE html>\n<html>\n<head>\n  <title>Ma page</title>\n</head>\n<body>\n  <h1>Bienvenue</h1>\n</body>\n</html>"),
            Lesson("Les liens et images",
                "La balise a crée un lien. La balise img affiche une image.",
                "<a href=\"https://example.com\">Visiter</a>\n<img src=\"photo.jpg\" alt=\"Photo\">")
        )
    ),
    Course("CSS", "Design et mise en page web", "Débutant", 0f,
        listOf(
            Lesson("Introduction au CSS",
                "CSS permet de définir les couleurs, les dimensions, les espacements et l'apparence des pages web.",
                "h1 {\n  color: blue;\n  font-size: 32px;\n}"),
            Lesson("Couleurs et arrière-plans",
                "Tu peux modifier la couleur du texte et l'arrière-plan d'un élément.",
                "body {\n  color: #18233D;\n  background: #F5F7FC;\n}"),
            Lesson("Flexbox",
                "Flexbox permet d'aligner et de répartir les éléments dans une interface.",
                ".container {\n  display: flex;\n  justify-content: center;\n  align-items: center;\n}")
        )
    ),
    Course("JavaScript", "Sites web interactifs", "Intermédiaire", 0f,
        listOf(
            Lesson("Introduction à JavaScript",
                "JavaScript permet d'ajouter des interactions et de la logique aux pages web.",
                "console.log(\"Bonjour !\");"),
            Lesson("Variables",
                "Utilise let pour déclarer une variable modifiable et const pour une constante.",
                "let nom = \"Justin\";\nconst pays = \"Zambie\";"),
            Lesson("Les fonctions",
                "Une fonction regroupe des instructions que tu peux exécuter à plusieurs reprises.",
                "function saluer() {\n  return \"Bonjour !\";\n}\nconsole.log(saluer());")
        )
    ),
    Course("SQL", "Bases de données", "Débutant", 0f,
        listOf(
            Lesson("Introduction à SQL",
                "SQL sert à interroger et gérer les données dans une base de données relationnelle.",
                "SELECT * FROM utilisateurs;"),
            Lesson("Créer une table",
                "CREATE TABLE permet de définir une nouvelle table et ses colonnes.",
                "CREATE TABLE etudiants (\n  id INT,\n  nom VARCHAR(100)\n);"),
            Lesson("Ajouter des données",
                "INSERT INTO ajoute de nouvelles lignes dans une table.",
                "INSERT INTO etudiants (id, nom)\nVALUES (1, 'Justin');")
        )
    ),
    Course("C++", "Fondamentaux de programmation", "Intermédiaire", 0f,
        listOf(
            Lesson("Introduction au C++",
                "C++ est un langage utilisé notamment dans les logiciels, les systèmes et les applications performantes.",
                "#include <iostream>\nint main() {\n  std::cout << \"Bonjour !\";\n  return 0;\n}"),
            Lesson("Les variables",
                "Les variables possèdent un type qui détermine les données qu'elles peuvent stocker.",
                "int age = 20;\ndouble prix = 10.5;"),
            Lesson("Les conditions",
                "Une condition permet d'exécuter un bloc de code selon une situation.",
                "if (age >= 18) {\n  std::cout << \"Adulte\";\n}")
        )
    ),
    Course("Java", "Programmation orientée objet", "Intermédiaire", 0f,
        listOf(
            Lesson("Introduction à Java",
                "Java est un langage orienté objet utilisé dans de nombreux logiciels et systèmes.",
                "public class Main {\n  public static void main(String[] args) {\n    System.out.println(\"Bonjour !\");\n  }\n}"),
            Lesson("Les variables",
                "Java demande de déclarer le type d'une variable.",
                "String nom = \"Justin\";\nint age = 20;"),
            Lesson("Les conditions",
                "Les conditions permettent de choisir les instructions à exécuter.",
                "if (age >= 18) {\n  System.out.println(\"Adulte\");\n}")
        )
    ),
    Course("Kotlin", "Développement Android", "Avancé", 0f,
        listOf(
            Lesson("Introduction à Kotlin",
                "Kotlin est un langage moderne utilisé notamment pour développer des applications Android.",
                "fun main() {\n  println(\"Bonjour !\")\n}"),
            Lesson("Variables Kotlin",
                "Utilise val pour une valeur non réassignable et var pour une variable modifiable.",
                "val nom = \"Justin\"\nvar age = 20"),
            Lesson("Créer une fonction",
                "Une fonction commence par le mot-clé fun.",
                "fun saluer(nom: String) {\n  println(\"Bonjour \$nom\")\n}")
        )
    )
)

class LengeCoderTheme {
    @Composable
    fun Content(content: @Composable () -> Unit) {
        MaterialTheme(
            colorScheme = lightColorScheme(
                primary = Blue,
                secondary = Cyan,
                background = Background,
                surface = CardColor
            ),
            typography = Typography(
                bodyLarge = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.SansSerif),
                titleLarge = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.SansSerif)
            ),
            content = content
        )
    }
}

@Composable
fun LengeCoderApp() {
    var english by remember { mutableStateOf(false) }
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Course?>(null) }
    var lessonIndex by remember { mutableIntStateOf(0) }
    val courses = remember { courseData() }

    LengeCoderTheme().Content {
        Surface(Modifier.fillMaxSize(), color = Background) {
            if (selected != null) {
                LessonScreen(
                    course = selected!!,
                    lessonIndex = lessonIndex,
                    english = english,
                    onBack = { selected = null },
                    onNext = {
                        if (lessonIndex < selected!!.lessons.lastIndex) lessonIndex++
                    },
                    onPrevious = {
                        if (lessonIndex > 0) lessonIndex--
                    }
                )
            } else {
                Scaffold(
                    containerColor = Background,
                    bottomBar = {
                        NavigationBar(containerColor = Color.White) {
                            val labels = if (english)
                                listOf("Home", "Courses", "Progress", "Profile")
                            else listOf("Accueil", "Cours", "Progrès", "Profil")
                            val icons = listOf(
                                Icons.Outlined.Home,
                                Icons.Outlined.MenuBook,
                                Icons.Outlined.BarChart,
                                Icons.Outlined.Person
                            )
                            labels.forEachIndexed { index, label ->
                                NavigationBarItem(
                                    selected = tab == index,
                                    onClick = { tab = index },
                                    icon = { Icon(icons[index], contentDescription = label) },
                                    label = { Text(label, fontSize = 10.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = Blue,
                                        indicatorColor = Color(0xFFE8F0FF),
                                        selectedTextColor = Blue
                                    )
                                )
                            }
                        }
                    }
                ) { padding ->
                    when (tab) {
                        0 -> HomeScreen(
                            courses, english, padding,
                            onLanguage = { english = !english },
                            onCourse = {
                                selected = it
                                lessonIndex = 0
                            },
                            onAllCourses = { tab = 1 }
                        )
                        1 -> CoursesScreen(courses, english, padding) {
                            selected = it
                            lessonIndex = 0
                        }
                        2 -> ProgressScreen(courses, english, padding)
                        else -> ProfileScreen(english, padding)
                    }
                }
            }
        }
    }
}

@Composable
fun Header(english: Boolean, onLanguage: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("LENGE CODER", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold,
                color = Navy, letterSpacing = (-0.5).sp)
            Text("LEARN • CODE • BUILD", color = Blue, fontSize = 11.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        }
        Surface(
            onClick = onLanguage,
            color = Blue,
            shape = RoundedCornerShape(15.dp)
        ) {
            Text(if (english) "EN" else "FR",
                color = Color.White, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 17.dp, vertical = 13.dp))
        }
    }
}

@Composable
fun HomeScreen(
    courses: List<Course>,
    english: Boolean,
    padding: PaddingValues,
    onLanguage: () -> Unit,
    onCourse: (Course) -> Unit,
    onAllCourses: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Header(english, onLanguage)
            Column(Modifier.padding(horizontal = 22.dp)) {
                Text(
                    if (english) "Welcome back!" else "Bienvenue dans le monde du code !",
                    color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold
                )
                Text(
                    if (english) "Choose a course and build your skills."
                    else "Choisis une formation et développe tes compétences.",
                    color = Muted, fontSize = 14.sp,
                    modifier = Modifier.padding(top = 7.dp, bottom = 20.dp)
                )
                Surface(
                    color = Color(0xFFEAF1FF),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Blue, shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Outlined.School, null, tint = Color.White,
                                modifier = Modifier.padding(13.dp).size(28.dp))
                        }
                        Spacer(Modifier.width(14.dp))
                        Column {
                            Text(if (english) "Your learning journey" else "Ton parcours d'apprentissage",
                                color = Navy, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(if (english) "Learn step by step, at your pace."
                                else "Apprends étape par étape, à ton rythme.",
                                color = Muted, fontSize = 12.sp)
                        }
                    }
                }
                Spacer(Modifier.height(23.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(if (english) "PROGRAMMING COURSES" else "COURS DE PROGRAMMATION",
                        color = Navy, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(if (english) "See all" else "Tout voir",
                        color = Blue, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable { onAllCourses() })
                }
                Spacer(Modifier.height(12.dp))
            }
        }
        items(courses.take(4)) { course ->
            CourseTile(course, english, Modifier.padding(horizontal = 22.dp, vertical = 6.dp)) {
                onCourse(course)
            }
        }
        item {
            Text(
                if (english) "Powered by LENGE TECHNOLOGIES"
                else "Propulsé par LENGE TECHNOLOGIES",
                color = Blue, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun CourseTile(course: Course, english: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(19.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Color(0xFFEAF1FF), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Outlined.Code, null, tint = Blue,
                    modifier = Modifier.padding(13.dp).size(27.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(course.name, color = Navy, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text(course.description, color = Muted, fontSize = 12.sp,
                    modifier = Modifier.padding(top = 3.dp))
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { course.progress },
                    modifier = Modifier.fillMaxWidth().height(5.dp),
                    color = Blue,
                    trackColor = Color(0xFFE8EDF6)
                )
            }
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Outlined.ChevronRight, null, tint = Blue)
        }
    }
}

@Composable
fun CoursesScreen(
    courses: List<Course>,
    english: Boolean,
    padding: PaddingValues,
    onCourse: (Course) -> Unit
) {
    LazyColumn(Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(bottom = 20.dp)) {
        item {
            Text(if (english) "All courses" else "Toutes les formations",
                color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(22.dp))
        }
        items(courses) { course ->
            CourseTile(course, english, Modifier.padding(horizontal = 18.dp, vertical = 6.dp)) {
                onCourse(course)
            }
        }
    }
}

@Composable
fun ProgressScreen(courses: List<Course>, english: Boolean, padding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(padding).padding(22.dp)) {
        Text(if (english) "My progress" else "Ma progression",
            color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text(if (english) "Learning overview" else "Vue d'ensemble",
                    color = Navy, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Text("8", color = Blue, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
                Text(if (english) "Available courses" else "Formations disponibles", color = Muted)
                Spacer(Modifier.height(14.dp))
                Text(if (english) "Your progress will appear here as you complete lessons."
                    else "Ta progression apparaîtra ici au fur et à mesure des leçons terminées.",
                    color = TextDark, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text(if (english) "Course progress" else "Progression des formations",
            color = Navy, fontWeight = FontWeight.Bold)
        courses.forEach { course ->
            Text(course.name, color = TextDark, modifier = Modifier.padding(top = 12.dp))
            LinearProgressIndicator(progress = { course.progress },
                modifier = Modifier.fillMaxWidth().padding(top = 5.dp).height(6.dp),
                color = Blue, trackColor = Color(0xFFE4EAF4))
        }
    }
}

@Composable
fun ProfileScreen(english: Boolean, padding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(padding).padding(22.dp)) {
        Text(if (english) "My profile" else "Mon profil",
            color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        Surface(color = Color(0xFFEAF1FF), shape = RoundedCornerShape(20.dp)) {
            Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Person, null, tint = Blue, modifier = Modifier.size(38.dp))
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("LENGE CODER", color = Navy, fontWeight = FontWeight.Bold)
                    Text("LEARN • CODE • BUILD", color = Blue, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text(if (english) "Application language" else "Langue de l'application",
            color = TextDark, fontWeight = FontWeight.SemiBold)
        Text(if (english) "English" else "Français",
            color = Muted, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(24.dp))
        Text("LENGE TECHNOLOGIES", color = Blue, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun LessonScreen(
    course: Course,
    lessonIndex: Int,
    english: Boolean,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit
) {
    val lesson = course.lessons[lessonIndex]
    Column(Modifier.fillMaxSize().background(Background)) {
        Row(Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.ArrowBack, contentDescription = "Back",
                tint = Blue, modifier = Modifier.clickable { onBack() }.size(27.dp))
            Spacer(Modifier.width(15.dp))
            Column {
                Text(course.name, color = Navy, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(if (english) "Offline course" else "Cours hors ligne",
                    color = Muted, fontSize = 12.sp)
            }
        }
        LinearProgressIndicator(
            progress = { (lessonIndex + 1).toFloat() / course.lessons.size },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(5.dp),
            color = Blue, trackColor = Color(0xFFE2E8F2)
        )
        Column(Modifier.weight(1f).padding(22.dp)) {
            Text("${if (english) "LESSON" else "LEÇON"} ${lessonIndex + 1} / ${course.lessons.size}",
                color = Blue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text(lesson.title, color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(18.dp))
            Text(lesson.explanation, color = TextDark, fontSize = 16.sp, lineHeight = 25.sp)
            Spacer(Modifier.height(22.dp))
            Text(if (english) "PRACTICAL EXAMPLE" else "EXEMPLE PRATIQUE",
                color = Blue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Surface(color = Navy, shape = RoundedCornerShape(16.dp)) {
                Text(lesson.example, color = Color(0xFFB8E8FF),
                    fontFamily = FontFamily.Monospace, fontSize = 13.sp,
                    modifier = Modifier.fillMaxWidth().padding(18.dp), lineHeight = 21.sp)
            }
            Spacer(Modifier.height(20.dp))
            Text(if (english) "Take your time to understand the example before continuing."
                else "Prends le temps de comprendre cet exemple avant de continuer.",
                color = Muted, fontSize = 13.sp, lineHeight = 20.sp)
        }
        Row(Modifier.fillMaxWidth().padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onPrevious, enabled = lessonIndex > 0,
                modifier = Modifier.weight(1f)) {
                Text(if (english) "Previous" else "Précédent")
            }
            Button(onClick = {
                if (lessonIndex < course.lessons.lastIndex) onNext() else onBack()
            }, modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Blue)) {
                Text(if (lessonIndex < course.lessons.lastIndex)
                    if (english) "Next lesson" else "Leçon suivante"
                    else if (english) "Finish" else "Terminer")
            }
        }
    }
}
