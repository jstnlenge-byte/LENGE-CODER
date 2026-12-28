package com.lenge.coder

fun pythonBeginnerLessonsPart2(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-011",
        title = "Les conditions if",
        objective = "Apprendre à exécuter du code uniquement lorsqu'une condition est vraie.",
        explanation = "Une condition permet à Python de prendre une décision. Le mot-clé if vérifie une expression. Si elle est vraie, Python exécute le bloc indenté.",
        exampleCode = """
age = 20

if age >= 18:
    print("Tu es majeur.")
""".trimIndent(),
        codeWalkthrough = "La variable age contient 20. Python vérifie si age est supérieur ou égal à 18. La condition est vraie, donc le message s'affiche.",
        exercise = "Crée une variable temperature contenant 30. Si la température est supérieure à 25, affiche « Il fait chaud ». ",
        correction = """
temperature = 30

if temperature > 25:
    print("Il fait chaud")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel mot-clé permet de commencer une condition en Python ?",
                answers = listOf("for", "if", "print", "def"),
                correctAnswerIndex = 1,
                explanation = "if commence une instruction conditionnelle."
            )
        ),
        titleEn = "The if statement",
        objectiveEn = "Learn to execute code only when a condition is true.",
        explanationEn = "An if statement checks a condition. When the condition is true, Python executes the indented block.",
        codeWalkthroughEn = "age contains 20. The condition age >= 18 is true, so Python displays the message.",
        exerciseEn = "Create a variable temperature with the value 30. If it is greater than 25, display 'It is hot'.",
        correctionEn = """
temperature = 30

if temperature > 25:
    print("It is hot")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-012",
        title = "Les instructions else et elif",
        objective = "Apprendre à gérer plusieurs possibilités avec if, elif et else.",
        explanation = "elif signifie « sinon si ». else représente le cas où aucune des conditions précédentes n'est vraie.",
        exampleCode = """
note = 14

if note >= 16:
    print("Très bien")
elif note >= 10:
    print("Réussi")
else:
    print("Échec")
""".trimIndent(),
        codeWalkthrough = "Python teste d'abord note >= 16. Cette condition est fausse. Il teste ensuite note >= 10, qui est vraie. Le résultat affiché est Réussi.",
        exercise = "Crée une variable age. Affiche « Enfant » si age est inférieur à 13, « Adolescent » si age est inférieur à 18, sinon « Adulte ».",
        correction = """
age = 16

if age < 13:
    print("Enfant")
elif age < 18:
    print("Adolescent")
else:
    print("Adulte")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "À quoi sert else ?",
                answers = listOf("À répéter le code", "À gérer les autres cas", "À créer une variable", "À importer un module"),
                correctAnswerIndex = 1,
                explanation = "else s'exécute lorsque les conditions précédentes ne sont pas satisfaites."
            )
        ),
        titleEn = "The else and elif statements",
        objectiveEn = "Handle multiple possibilities using if, elif and else.",
        explanationEn = "elif checks another condition. else handles the remaining cases when earlier conditions are false.",
        codeWalkthroughEn = "Python checks the first condition, then the second. Since 14 is at least 10, it displays Passed.",
        exerciseEn = "Create an age variable. Display Child below 13, Teenager below 18, otherwise Adult.",
        correctionEn = """
age = 16

if age < 13:
    print("Child")
elif age < 18:
    print("Teenager")
else:
    print("Adult")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-013",
        title = "Les conditions imbriquées",
        objective = "Comprendre comment placer une condition à l'intérieur d'une autre.",
        explanation = "Une condition imbriquée est une instruction if placée dans un autre bloc conditionnel. L'indentation indique à Python à quel bloc appartient chaque instruction.",
        exampleCode = """
age = 20
a_un_permis = True

if age >= 18:
    if a_un_permis:
        print("Tu peux conduire.")
    else:
        print("Tu dois obtenir un permis.")
else:
    print("Tu es trop jeune.")
""".trimIndent(),
        codeWalkthrough = "Python vérifie d'abord l'âge. Comme age vaut 20, il vérifie ensuite a_un_permis. La valeur True déclenche le premier message.",
        exercise = "Crée deux variables : age = 22 et autorisation = True. Affiche « Accès autorisé » seulement si l'âge est au moins 18 et l'autorisation est vraie. Utilise deux conditions imbriquées.",
        correction = """
age = 22
autorisation = True

if age >= 18:
    if autorisation:
        print("Accès autorisé")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Qu'est-ce qu'une condition imbriquée ?",
                answers = listOf("Une condition dans une autre condition", "Une boucle infinie", "Une fonction sans nom", "Une liste vide"),
                correctAnswerIndex = 0,
                explanation = "Une condition imbriquée est un if placé dans le bloc d'un autre if."
            )
        ),
        titleEn = "Nested conditions",
        objectiveEn = "Understand how to place a condition inside another condition.",
        explanationEn = "A nested condition is an if statement inside another conditional block. Indentation defines the structure.",
        codeWalkthroughEn = "Python checks the age first. Since it is 20, it checks the license value, which is True.",
        exerciseEn = "Create age = 22 and permission = True. Display Access granted only when both checks pass, using nested conditions.",
        correctionEn = """
age = 22
permission = True

if age >= 18:
    if permission:
        print("Access granted")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-014",
        title = "Les opérateurs logiques",
        objective = "Combiner plusieurs conditions avec and, or et not.",
        explanation = "and exige que les deux conditions soient vraies. or exige qu'au moins une soit vraie. not inverse une valeur logique.",
        exampleCode = """
age = 21
a_un_ticket = True

if age >= 18 and a_un_ticket:
    print("Entrée autorisée")

if age < 18 or not a_un_ticket:
    print("Entrée refusée")
""".trimIndent(),
        codeWalkthrough = "La première condition utilise and : les deux éléments doivent être vrais. La deuxième utilise or et not pour tester les cas de refus.",
        exercise = "Crée deux variables : argent = 100 et prix = 80. Affiche « Achat possible » si argent est supérieur ou égal au prix.",
        correction = """
argent = 100
prix = 80

if argent >= prix:
    print("Achat possible")
else:
    print("Argent insuffisant")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel opérateur exige que les deux conditions soient vraies ?",
                answers = listOf("or", "not", "and", "else"),
                correctAnswerIndex = 2,
                explanation = "and retourne True seulement lorsque les deux conditions sont vraies."
            )
        ),
        titleEn = "Logical operators",
        objectiveEn = "Combine conditions using and, or and not.",
        explanationEn = "and requires both conditions to be true. or requires at least one. not reverses a Boolean value.",
        codeWalkthroughEn = "The first condition requires both checks to pass. The second checks refusal cases using or and not.",
        exerciseEn = "Create money = 100 and price = 80. Display Purchase possible if money is at least the price.",
        correctionEn = """
money = 100
price = 80

if money >= price:
    print("Purchase possible")
else:
    print("Not enough money")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-015",
        title = "La boucle while",
        objective = "Répéter des instructions tant qu'une condition reste vraie.",
        explanation = "La boucle while répète son bloc tant que sa condition est vraie. Il faut généralement modifier une variable dans la boucle pour éviter une répétition infinie.",
        exampleCode = """
compteur = 1

while compteur <= 5:
    print(compteur)
    compteur += 1
""".trimIndent(),
        codeWalkthrough = "Le compteur commence à 1. La boucle affiche sa valeur puis l'augmente de 1. Elle s'arrête après avoir affiché 5.",
        exercise = "Écris une boucle while qui affiche les nombres de 1 à 10.",
        correction = """
nombre = 1

while nombre <= 10:
    print(nombre)
    nombre += 1
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quand une boucle while s'arrête-t-elle ?",
                answers = listOf("Quand sa condition devient fausse", "Après une seule instruction", "Quand Python démarre", "Jamais"),
                correctAnswerIndex = 0,
                explanation = "La boucle while continue tant que sa condition est vraie."
            )
        ),
        titleEn = "The while loop",
        objectiveEn = "Repeat instructions while a condition remains true.",
        explanationEn = "A while loop repeats its block as long as its condition is true. Update a variable to avoid an infinite loop.",
        codeWalkthroughEn = "The counter starts at 1. It is printed and increased until it reaches 6, when the loop stops.",
        exerciseEn = "Write a while loop that displays numbers from 1 to 10.",
        correctionEn = """
number = 1

while number <= 10:
    print(number)
    number += 1
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-016",
        title = "La boucle for",
        objective = "Parcourir les éléments d'une collection ou d'une séquence.",
        explanation = "La boucle for permet de parcourir les éléments d'une séquence, par exemple une chaîne de caractères ou une liste.",
        exampleCode = """
fruits = ["pomme", "mangue", "banane"]

for fruit in fruits:
    print(fruit)
""".trimIndent(),
        codeWalkthrough = "Python prend chaque élément de la liste fruits, le place temporairement dans fruit et affiche sa valeur.",
        exercise = "Crée une liste contenant trois villes et affiche chaque ville avec une boucle for.",
        correction = """
villes = ["Lusaka", "Kinshasa", "Paris"]

for ville in villes:
    print(ville)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "À quoi sert principalement une boucle for ?",
                answers = listOf("À parcourir une séquence", "À supprimer Python", "À créer un fichier", "À arrêter le programme"),
                correctAnswerIndex = 0,
                explanation = "for permet de parcourir les éléments d'une séquence."
            )
        ),
        titleEn = "The for loop",
        objectiveEn = "Iterate through the elements of a collection or sequence.",
        explanationEn = "A for loop visits each item in a sequence, such as a string or a list.",
        codeWalkthroughEn = "Python takes each fruit, assigns it to the fruit variable and prints it.",
        exerciseEn = "Create a list of three cities and display each city using a for loop.",
        correctionEn = """
cities = ["Lusaka", "Kinshasa", "Paris"]

for city in cities:
    print(city)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-017",
        title = "Utiliser range()",
        objective = "Générer une séquence de nombres pour contrôler une boucle.",
        explanation = "range() génère une séquence de nombres. Avec range(5), les valeurs vont de 0 à 4. On peut aussi définir un début, une fin et un pas.",
        exampleCode = """
for nombre in range(1, 6):
    print(nombre)
""".trimIndent(),
        codeWalkthrough = "range(1, 6) produit les nombres 1, 2, 3, 4 et 5. La limite finale 6 n'est pas incluse.",
        exercise = "Utilise range() pour afficher les nombres pairs de 2 à 10.",
        correction = """
for nombre in range(2, 11, 2):
    print(nombre)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que produit range(1, 4) ?",
                answers = listOf("1, 2, 3", "1, 2, 3, 4", "0, 1, 2, 3, 4", "4 seulement"),
                correctAnswerIndex = 0,
                explanation = "La borne finale de range() n'est pas incluse."
            )
        ),
        titleEn = "Using range()",
        objectiveEn = "Generate a sequence of numbers to control a loop.",
        explanationEn = "range() generates numbers. range(5) produces 0 through 4. You can also set a start, stop and step.",
        codeWalkthroughEn = "range(1, 6) generates 1, 2, 3, 4 and 5. The ending value 6 is excluded.",
        exerciseEn = "Use range() to display even numbers from 2 to 10.",
        correctionEn = """
for number in range(2, 11, 2):
    print(number)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-018",
        title = "Créer et utiliser des listes",
        objective = "Stocker plusieurs valeurs dans une seule variable.",
        explanation = "Une liste Python est une collection ordonnée et modifiable. Elle est écrite entre crochets et ses éléments sont séparés par des virgules.",
        exampleCode = """
langages = ["Python", "Java", "Kotlin"]

print(langages)
print(langages[0])
print(langages[1])
""".trimIndent(),
        codeWalkthrough = "La liste contient trois langages. Les indices commencent à zéro : langages[0] renvoie Python.",
        exercise = "Crée une liste appelée animaux avec trois animaux. Affiche le premier et le troisième.",
        correction = """
animaux = ["chat", "chien", "lion"]

print(animaux[0])
print(animaux[2])
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel est l'indice du premier élément d'une liste Python ?",
                answers = listOf("1", "-1", "0", "2"),
                correctAnswerIndex = 2,
                explanation = "Les indices d'une liste Python commencent à zéro."
            )
        ),
        titleEn = "Creating and using lists",
        objectiveEn = "Store multiple values in a single variable.",
        explanationEn = "A Python list is an ordered and changeable collection written inside square brackets.",
        codeWalkthroughEn = "The list contains three languages. Indexing starts at zero, so langages[0] returns Python.",
        exerciseEn = "Create a list named animals with three animals. Display the first and third.",
        correctionEn = """
animals = ["cat", "dog", "lion"]

print(animals[0])
print(animals[2])
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-019",
        title = "Ajouter et supprimer des éléments",
        objective = "Modifier une liste en ajoutant ou en retirant des éléments.",
        explanation = "append() ajoute un élément à la fin d'une liste. insert() ajoute un élément à une position précise. remove() supprime une valeur et pop() retire un élément par son indice.",
        exampleCode = """
langages = ["Python", "Java"]

langages.append("Kotlin")
langages.insert(1, "JavaScript")
langages.remove("Java")

print(langages)
""".trimIndent(),
        codeWalkthrough = "Kotlin est ajouté à la fin. JavaScript est inséré à l'indice 1. Ensuite Java est supprimé par sa valeur.",
        exercise = "Crée une liste de trois fruits. Ajoute orange, supprime le deuxième fruit avec pop(1), puis affiche la liste.",
        correction = """
fruits = ["mangue", "pomme", "banane"]

fruits.append("orange")
fruits.pop(1)

print(fruits)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle méthode ajoute un élément à la fin d'une liste ?",
                answers = listOf("remove()", "append()", "pop()", "clear()"),
                correctAnswerIndex = 1,
                explanation = "append() ajoute un nouvel élément à la fin de la liste."
            )
        ),
        titleEn = "Adding and removing list items",
        objectiveEn = "Modify a list by adding or removing elements.",
        explanationEn = "append() adds an item at the end. insert() adds at a position. remove() removes a value and pop() removes by index.",
        codeWalkthroughEn = "Kotlin is appended, JavaScript is inserted at index 1, and Java is removed by value.",
        exerciseEn = "Create a list of three fruits. Append orange, remove the second fruit with pop(1), then display the list.",
        correctionEn = """
fruits = ["mango", "apple", "banana"]

fruits.append("orange")
fruits.pop(1)

print(fruits)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-020",
        title = "Parcourir une liste avec une boucle",
        objective = "Combiner les listes et les boucles pour traiter plusieurs éléments.",
        explanation = "Une boucle for peut parcourir directement une liste. On peut aussi utiliser enumerate() pour obtenir à la fois la position et la valeur de chaque élément.",
        exampleCode = """
notes = [12, 15, 18]

for note in notes:
    print("Note :", note)

for position, note in enumerate(notes):
    print(position, note)
""".trimIndent(),
        codeWalkthrough = "La première boucle affiche chaque note. La deuxième utilise enumerate() pour afficher l'indice et la note correspondante.",
        exercise = "Crée une liste de cinq nombres. Utilise une boucle pour afficher chaque nombre et son double.",
        correction = """
nombres = [2, 4, 6, 8, 10]

for nombre in nombres:
    print(nombre, "x 2 =", nombre * 2)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle fonction permet d'obtenir l'indice et la valeur pendant une boucle ?",
                answers = listOf("range()", "input()", "enumerate()", "type()"),
                correctAnswerIndex = 2,
                explanation = "enumerate() fournit la position et la valeur de chaque élément parcouru."
            )
        ),
        titleEn = "Looping through a list",
        objectiveEn = "Combine lists and loops to process multiple items.",
        explanationEn = "A for loop can iterate directly over a list. enumerate() provides both the index and the value.",
        codeWalkthroughEn = "The first loop displays each grade. The second uses enumerate() to display each index and grade.",
        exerciseEn = "Create a list of five numbers. Use a loop to display each number and its double.",
        correctionEn = """
numbers = [2, 4, 6, 8, 10]

for number in numbers:
    print(number, "x 2 =", number * 2)
""".trimIndent()
    )
)
