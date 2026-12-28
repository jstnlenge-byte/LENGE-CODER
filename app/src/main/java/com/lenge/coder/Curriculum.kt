package com.lenge.coder

enum class LevelId {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED,
    EXPERT
}

data class QuizQuestion(
    val question: String,
    val answers: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String,
    val questionEn: String = question,
    val answersEn: List<String> = answers,
    val explanationEn: String = explanation
)

data class LearningLesson(
    val id: String,
    val title: String,
    val objective: String,
    val explanation: String,
    val exampleCode: String,
    val codeWalkthrough: String,
    val exercise: String,
    val correction: String,
    val quiz: List<QuizQuestion>,
    val titleEn: String = title,
    val objectiveEn: String = objective,
    val explanationEn: String = explanation,
    val codeWalkthroughEn: String = codeWalkthrough,
    val exerciseEn: String = exercise,
    val correctionEn: String = correction
)

data class LearningLevel(
    val id: LevelId,
    val name: String,
    val description: String,
    val plannedLessons: Int,
    val lessons: List<LearningLesson> = emptyList()
) {
    val completedContentCount: Int
        get() = lessons.size

    val isContentComplete: Boolean
        get() = lessons.size == plannedLessons
}

data class LanguageCurriculum(
    val id: String,
    val name: String,
    val description: String,
    val levels: List<LearningLevel>
) {
    val plannedLessons: Int
        get() = levels.sumOf { it.plannedLessons }

    val availableLessons: Int
        get() = levels.sumOf { it.lessons.size }
}

private fun standardLevels(): List<LearningLevel> = listOf(
    LearningLevel(
        id = LevelId.BEGINNER,
        name = "Débutant",
        description = "Découvrir les bases et apprendre à écrire ses premiers programmes.",
        plannedLessons = 60
    ),
    LearningLevel(
        id = LevelId.INTERMEDIATE,
        name = "Intermédiaire",
        description = "Maîtriser les structures et résoudre des problèmes pratiques.",
        plannedLessons = 65
    ),
    LearningLevel(
        id = LevelId.ADVANCED,
        name = "Avancé",
        description = "Construire des projets plus complexes et améliorer son code.",
        plannedLessons = 65
    ),
    LearningLevel(
        id = LevelId.EXPERT,
        name = "Expert",
        description = "Approfondir les concepts et réaliser des projets avancés.",
        plannedLessons = 100
    )
)

fun createCurriculum(): List<LanguageCurriculum> {
    val languages = listOf(
        Triple("python", "Python", "Programmation, automatisation et intelligence artificielle."),
        Triple("html", "HTML", "Structure et contenu des pages web."),
        Triple("css", "CSS", "Design, présentation et interfaces web."),
        Triple("javascript", "JavaScript", "Programmation interactive et développement web."),
        Triple("sql", "SQL", "Bases de données et gestion des informations."),
        Triple("cpp", "C++", "Programmation système et applications performantes."),
        Triple("java", "Java", "Programmation orientée objet et applications."),
        Triple("kotlin", "Kotlin", "Développement Android et applications modernes.")
    )

    return languages.map { language ->
        LanguageCurriculum(
            id = language.first,
            name = language.second,
            description = language.third,
            levels = standardLevels().map { level ->
                if (language.first == "html" && level.id == LevelId.BEGINNER) {
                    level.copy(
                        plannedLessons = 100,
                        lessons = htmlBeginnerLessonsPart1() +
                            htmlBeginnerLessonsPart2() +
                            htmlBeginnerLessonsPart3() +
                            htmlBeginnerLessonsPart4()
                    )
                } else if (language.first == "python" && level.id == LevelId.BEGINNER) {
                    level.copy(
                        lessons = pythonBeginnerLessons() +
                            pythonBeginnerLessonsPart2() +
                            pythonBeginnerLessonsPart3() +
                            pythonBeginnerLessonsPart4() +
                            pythonBeginnerLessonsPart5() +
                            pythonBeginnerLessonsPart6()
                    )
                } else if (language.first == "html" && level.id == LevelId.INTERMEDIATE) {
                    level.copy(
                        plannedLessons = 65,
                        lessons = htmlIntermediateLessonsPart1() +
                            htmlIntermediateLessonsPart2() +
                            htmlIntermediateLessonsPart3()
                    )
                } else if (language.first == "python" && level.id == LevelId.INTERMEDIATE) {
                    level.copy(
                        lessons = pythonIntermediateLessonsPart1() +
                            pythonIntermediateLessonsPart2()
                    )
                } else if (language.first == "html" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 65,
                        lessons = htmlAdvancedLessons()
                    )
                } else if (language.first == "python" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        lessons = pythonAdvancedLessonsPart1() +
                            pythonAdvancedLessonsPart2() +
                            pythonAdvancedLessonsPart3() +
                            pythonAdvancedLessonsPart4() +
                            pythonAdvancedLessonsPart5()
                    )
                } else if (language.first == "css" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = cssAdvancedLessonsPart1() + cssAdvancedLessonsPart2()
                    )
                } else if (language.first == "javascript" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = javascriptAdvancedLessons()
                    )
                } else if (language.first == "sql" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = sqlAdvancedLessons()
                    )
                } else if (language.first == "cpp" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = cppAdvancedLessons()
                    )
                } else if (language.first == "java" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = javaAdvancedLessons()
                    )
                } else if (language.first == "kotlin" && level.id == LevelId.ADVANCED) {
                    level.copy(
                        plannedLessons = 150,
                        lessons = kotlinAdvancedLessons()
                    )
                } else if (language.first == "html" && level.id == LevelId.EXPERT) {
                    level.copy(
                        plannedLessons = 100,
                        lessons = htmlExpertLessons()
                    )
                } else if (language.first == "python" && level.id == LevelId.EXPERT) {
                    level.copy(
                        lessons = pythonExpertLessonsPart1() +
                            pythonExpertLessonsPart2() +
                            pythonExpertLessonsPart3() +
                            pythonExpertLessonsPart4() +
                            pythonExpertLessonsPart5()
                    )
                } else {
                    level
                }
            }
        )
    }
}
