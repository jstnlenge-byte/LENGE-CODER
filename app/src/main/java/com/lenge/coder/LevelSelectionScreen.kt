package com.lenge.coder

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LevelBlue = Color(0xFF1769FF)
private val LevelNavy = Color(0xFF101B38)
private val LevelMuted = Color(0xFF7C879C)
private val LevelBackground = Color(0xFFF5F7FC)

@Composable
fun LevelSelectionScreen(
    curriculum: LanguageCurriculum,
    english: Boolean,
    onBack: () -> Unit
) {
    var selectedLevel by remember { mutableStateOf<LearningLevel?>(null) }
    var selectedLesson by remember { mutableStateOf<LearningLesson?>(null) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var quizSubmitted by remember { mutableStateOf(false) }
    var showCorrection by remember { mutableStateOf(false) }

    Column(
        Modifier.fillMaxSize().background(LevelBackground)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.ArrowBack,
                contentDescription = "Back",
                tint = LevelBlue,
                modifier = Modifier
                    .size(30.dp)
                    .clickable {
                        when {
                            selectedLesson != null -> selectedLesson = null
                            selectedLevel != null -> selectedLevel = null
                            else -> onBack()
                        }
                    }
            )

            Column(Modifier.padding(start = 14.dp)) {
                Text(
                    curriculum.name,
                    color = LevelNavy,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    when {
                        selectedLesson != null ->
                            if (english) "Lesson" else "Leçon"
                        selectedLevel != null ->
                            selectedLevel!!.name
                        else ->
                            if (english) "Choose your level" else "Choisis ton niveau"
                    },
                    color = LevelMuted,
                    fontSize = 13.sp
                )
            }
        }

        when {
            selectedLesson != null -> {
                val lesson = selectedLesson!!
                val question = lesson.quiz.firstOrNull()

                LazyColumn(
                    Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Text(
                            lesson.titleEn.takeIf { english } ?: lesson.title,
                            color = LevelNavy,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            if (english) "LEARNING OBJECTIVE" else "OBJECTIF DE LA LEÇON",
                            color = LevelBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 20.dp)
                        )

                        Text(
                            if (english) lesson.objectiveEn else lesson.objective,
                            color = LevelNavy,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(top = 7.dp)
                        )

                        Text(
                            if (english) "EXPLANATION" else "EXPLICATION",
                            color = LevelBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 20.dp)
                        )

                        Text(
                            if (english) lesson.explanationEn else lesson.explanation,
                            color = LevelNavy,
                            fontSize = 15.sp,
                            lineHeight = 23.sp,
                            modifier = Modifier.padding(top = 7.dp)
                        )

                        Text(
                            if (english) "PRACTICAL CODE" else "EXEMPLE DE CODE",
                            color = LevelBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 20.dp)
                        )

                        CodePanel(lesson.exampleCode)

                        Text(
                            if (english) "HOW THE CODE WORKS" else "COMMENT FONCTIONNE LE CODE",
                            color = LevelBlue,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 18.dp)
                        )

                        Text(
                            if (english) lesson.codeWalkthroughEn else lesson.codeWalkthrough,
                            color = LevelNavy,
                            fontSize = 14.sp,
                            lineHeight = 22.sp
                        )

                        Text(
                            if (english) "YOUR PRACTICAL EXERCISE" else "TON EXERCICE PRATIQUE",
                            color = LevelBlue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 22.dp)
                        )

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(
                                    if (english) lesson.exerciseEn else lesson.exercise,
                                    color = LevelNavy,
                                    fontSize = 14.sp,
                                    lineHeight = 22.sp
                                )

                                Spacer(Modifier.height(12.dp))

                                OutlinedButton(
                                    onClick = { showCorrection = !showCorrection }
                                ) {
                                    Text(
                                        if (showCorrection) {
                                            if (english) "Hide correction" else "Masquer la correction"
                                        } else {
                                            if (english) "Show correction" else "Voir la correction"
                                        }
                                    )
                                }

                                if (showCorrection) {
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        if (english) "SUGGESTED CORRECTION" else "CORRECTION PROPOSÉE",
                                        color = LevelBlue,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                    CodePanel(
                                        if (english) lesson.correctionEn else lesson.correction
                                    )
                                }
                            }
                        }

                        if (question != null) {
                            Text(
                                if (english) "KNOWLEDGE QUIZ" else "QUIZ DE COMPRÉHENSION",
                                color = LevelBlue,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 20.dp)
                            )

                            Text(
                                if (english) question.questionEn else question.question,
                                color = LevelNavy,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            val answers = if (english) question.answersEn else question.answers

                            answers.forEachIndexed { index, answer ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (!quizSubmitted) selectedAnswer = index
                                        },
                                    colors = CardDefaults.cardColors(
                                        containerColor = when {
                                            quizSubmitted && index == question.correctAnswerIndex ->
                                                Color(0xFFE3F7EA)
                                            selectedAnswer == index ->
                                                Color(0xFFEAF1FF)
                                            else -> Color.White
                                        }
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        answer,
                                        color = LevelNavy,
                                        modifier = Modifier.padding(15.dp),
                                        fontSize = 14.sp
                                    )
                                }
                            }

                            Button(
                                onClick = { quizSubmitted = true },
                                enabled = selectedAnswer >= 0 && !quizSubmitted,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LevelBlue
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(if (english) "Check my answer" else "Vérifier ma réponse")
                            }

                            if (quizSubmitted) {
                                val correct = selectedAnswer == question.correctAnswerIndex

                                Text(
                                    if (correct) {
                                        if (english) "Correct! 100%" else "Bonne réponse ! 100 %"
                                    } else {
                                        if (english) "Not quite. 0%" else "Mauvaise réponse. 0 %"
                                    },
                                    color = if (correct) Color(0xFF16834A) else Color(0xFFD04444),
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    if (english) question.explanationEn else question.explanation,
                                    color = LevelNavy,
                                    fontSize = 13.sp
                                )

                                OutlinedButton(
                                    onClick = {
                                        selectedAnswer = -1
                                        quizSubmitted = false
                                    }
                                ) {
                                    Text(if (english) "Try again" else "Réessayer")
                                }
                            }
                        }
                    }
                }
            }

            selectedLevel != null -> {
                val level = selectedLevel!!

                LazyColumn(
                    Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(
                            if (english) "Available lessons" else "Leçons disponibles",
                            color = LevelNavy,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "${level.lessons.size} / ${level.plannedLessons}",
                            color = LevelBlue,
                            modifier = Modifier.padding(top = 5.dp)
                        )
                    }

                    items(level.lessons) { lesson ->
                        Card(
                            Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedLesson = lesson
                                    selectedAnswer = -1
                                    quizSubmitted = false
                                    showCorrection = false
                                },
                            shape = RoundedCornerShape(15.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {
                            Row(
                                Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Outlined.Code,
                                    contentDescription = null,
                                    tint = LevelBlue,
                                    modifier = Modifier.size(26.dp)
                                )
                                Column(
                                    Modifier.weight(1f).padding(start = 12.dp)
                                ) {
                                    Text(
                                        if (english) lesson.titleEn else lesson.title,
                                        color = LevelNavy,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        lesson.id,
                                        color = LevelMuted,
                                        fontSize = 11.sp
                                    )
                                }
                                Text("›", color = LevelBlue, fontSize = 25.sp)
                            }
                        }
                    }

                    if (level.lessons.isEmpty()) {
                        item {
                            Text(
                                if (english)
                                    "Lessons for this level are being prepared."
                                else
                                    "Les leçons de ce niveau sont en préparation.",
                                color = LevelMuted
                            )
                        }
                    }
                }
            }

            else -> {
                LazyColumn(
                    Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(
                            Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFEAF1FF)
                            )
                        ) {
                            Column(Modifier.padding(18.dp)) {
                                Text(
                                    if (english) "YOUR LEARNING PATH" else "TON PARCOURS D'APPRENTISSAGE",
                                    color = LevelBlue,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    if (english)
                                        "4 levels • ${curriculum.plannedLessons} planned lessons"
                                    else
                                        "4 niveaux • ${curriculum.plannedLessons} leçons prévues",
                                    color = LevelNavy,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                Text(
                                    if (english)
                                        "${curriculum.availableLessons} lessons currently available"
                                    else
                                        "${curriculum.availableLessons} leçons actuellement disponibles",
                                    color = LevelMuted,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }

                    items(curriculum.levels) { level ->
                        val levelName = when (level.id) {
                            LevelId.BEGINNER -> if (english) "Beginner" else "Débutant"
                            LevelId.INTERMEDIATE -> if (english) "Intermediate" else "Intermédiaire"
                            LevelId.ADVANCED -> if (english) "Advanced" else "Avancé"
                            LevelId.EXPERT -> "Expert"
                        }

                        Card(
                            Modifier
                                .fillMaxWidth()
                                .clickable { selectedLevel = level },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Column(Modifier.padding(17.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = Color(0xFFEAF1FF),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(
                                            Icons.Outlined.Code,
                                            contentDescription = null,
                                            tint = LevelBlue,
                                            modifier = Modifier.padding(12.dp).size(25.dp)
                                        )
                                    }
                                    Column(
                                        Modifier.weight(1f).padding(start = 13.dp)
                                    ) {
                                        Text(
                                            levelName,
                                            color = LevelNavy,
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            "${level.plannedLessons} ${if (english) "planned lessons" else "leçons prévues"}",
                                            color = LevelBlue,
                                            fontSize = 12.sp
                                        )
                                    }
                                }

                                Spacer(Modifier.height(12.dp))

                                Text(
                                    if (english) {
                                        when (level.id) {
                                            LevelId.BEGINNER -> "Discover the fundamentals and write your first programs."
                                            LevelId.INTERMEDIATE -> "Master programming structures and solve practical problems."
                                            LevelId.ADVANCED -> "Build complex projects and improve your code."
                                            LevelId.EXPERT -> "Master advanced concepts and build challenging projects."
                                        }
                                    } else level.description,
                                    color = LevelMuted,
                                    fontSize = 13.sp
                                )

                                Spacer(Modifier.height(12.dp))

                                LinearProgressIndicator(
                                    progress = {
                                        level.lessons.size.toFloat() / level.plannedLessons
                                    },
                                    modifier = Modifier.fillMaxWidth().height(6.dp),
                                    color = LevelBlue,
                                    trackColor = Color(0xFFE8EDF6)
                                )

                                Text(
                                    "${level.lessons.size} / ${level.plannedLessons} ${if (english) "available" else "disponibles"}",
                                    color = LevelMuted,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(top = 7.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CodePanel(code: String) {
    Surface(
        color = LevelNavy,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            code,
            color = Color(0xFFB8E8FF),
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            lineHeight = 21.sp,
            modifier = Modifier.padding(16.dp)
        )
    }
}
