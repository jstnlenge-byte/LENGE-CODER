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
        plannedLessons = 60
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
                if (language.first == "python" && level.id == LevelId.BEGINNER) {
                    level.copy(lessons = pythonBeginnerLessons())
                } else {
                    level
                }
            }
        )
    }
}
