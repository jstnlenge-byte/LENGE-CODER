package com.lenge.coder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    Column(
        Modifier
            .fillMaxSize()
            .background(LevelBackground)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = LevelBlue
                )
            }

            Column(Modifier.padding(start = 8.dp)) {
                Text(
                    curriculum.name,
                    color = LevelNavy,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (english) "Choose your level" else "Choisis ton niveau",
                    color = LevelMuted,
                    fontSize = 13.sp
                )
            }
        }

        Card(
            Modifier.fillMaxWidth().padding(horizontal = 18.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF1FF))
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    if (english) "YOUR LEARNING PATH" else "TON PARCOURS D'APPRENTISSAGE",
                    color = LevelBlue,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    if (english)
                        "4 levels and ${curriculum.plannedLessons} planned lessons"
                    else
                        "4 niveaux et ${curriculum.plannedLessons} leçons prévues",
                    color = LevelNavy,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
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

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(curriculum.levels) { level ->
                val levelName = when (level.id) {
                    LevelId.BEGINNER -> if (english) "Beginner" else "Débutant"
                    LevelId.INTERMEDIATE -> if (english) "Intermediate" else "Intermédiaire"
                    LevelId.ADVANCED -> if (english) "Advanced" else "Avancé"
                    LevelId.EXPERT -> "Expert"
                }

                val description = when (level.id) {
                    LevelId.BEGINNER ->
                        if (english) "Discover the fundamentals and write your first programs."
                        else level.description
                    LevelId.INTERMEDIATE ->
                        if (english) "Master programming structures and solve practical problems."
                        else level.description
                    LevelId.ADVANCED ->
                        if (english) "Build complex projects and improve your code."
                        else level.description
                    LevelId.EXPERT ->
                        if (english) "Master advanced concepts and build challenging projects."
                        else level.description
                }

                Card(
                    Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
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
                                    if (english)
                                        "${level.plannedLessons} planned lessons"
                                    else
                                        "${level.plannedLessons} leçons prévues",
                                    color = LevelBlue,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        Text(
                            description,
                            color = LevelMuted,
                            fontSize = 13.sp
                        )

                        Spacer(Modifier.height(13.dp))

                        LinearProgressIndicator(
                            progress = {
                                if (level.plannedLessons == 0) 0f
                                else level.lessons.size.toFloat() / level.plannedLessons
                            },
                            modifier = Modifier.fillMaxWidth().height(6.dp),
                            color = LevelBlue,
                            trackColor = Color(0xFFE8EDF6)
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            if (english)
                                "${level.lessons.size} / ${level.plannedLessons} lessons available"
                            else
                                "${level.lessons.size} / ${level.plannedLessons} leçons disponibles",
                            color = LevelMuted,
                            fontSize = 11.sp
                        )

                        Text(
                            if (english)
                                "Learning content is being prepared."
                            else
                                "Le contenu pédagogique de ce niveau est en préparation.",
                            color = LevelBlue,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}
