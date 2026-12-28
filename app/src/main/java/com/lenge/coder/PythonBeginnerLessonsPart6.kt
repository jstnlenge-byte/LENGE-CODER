package com.lenge.coder

fun pythonBeginnerLessonsPart6(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-051",
        title = "Les fonctions lambda",
        objective = "Comprendre et utiliser les fonctions anonymes lambda.",
        explanation = "Une fonction lambda est une petite fonction sans nom. Elle utilise le mot-clé lambda et permet d'écrire une opération simple sur une seule ligne.",
        exampleCode = """
double = lambda nombre: nombre * 2

print(double(5))
print(double(10))
""".trimIndent(),
        codeWalkthrough = "lambda crée une fonction qui reçoit nombre et retourne nombre multiplié par 2. double(5) affiche 10 et double(10) affiche 20.",
        exercise = "Crée une fonction lambda appelée carre qui calcule le carré d'un nombre. Teste-la avec 6.",
        correction = """
carre = lambda nombre: nombre ** 2

print(carre(6))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel mot-clé permet de créer une fonction lambda ?",
                listOf("function", "lambda", "def", "return"),
                1,
                "Le mot-clé lambda crée une fonction anonyme.",
                "Which keyword creates a lambda function?",
                listOf("function", "lambda", "def", "return"),
                "The lambda keyword creates an anonymous function."
            )
        ),
        titleEn = "Lambda functions",
        objectiveEn = "Understand and use anonymous lambda functions.",
        explanationEn = "A lambda is a small anonymous function written on one line using the lambda keyword.",
        codeWalkthroughEn = "lambda creates a function that receives nombre and returns it multiplied by 2. double(5) displays 10.",
        exerciseEn = "Create a lambda function named square that calculates the square of a number. Test it with 6.",
        correctionEn = """
square = lambda number: number ** 2
print(square(6))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-052",
        title = "Importer des modules",
        objective = "Apprendre à importer des fonctionnalités Python.",
        explanation = "Un module est un fichier ou une bibliothèque qui contient des fonctions réutilisables. Le mot-clé import permet de l'utiliser dans ton programme.",
        exampleCode = """
import math

print(math.sqrt(25))
print(math.pi)
""".trimIndent(),
        codeWalkthrough = "import math charge le module math. sqrt(25) calcule la racine carrée de 25. pi donne une approximation de pi.",
        exercise = "Importe le module math et affiche la racine carrée de 81.",
        correction = """
import math

resultat = math.sqrt(81)
print(resultat)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel mot-clé importe un module ?",
                listOf("include", "using", "import", "load"),
                2,
                "Le mot-clé import permet d'importer un module.",
                "Which keyword imports a module?",
                listOf("include", "using", "import", "load"),
                "The import keyword loads a module."
            )
        ),
        titleEn = "Importing modules",
        objectiveEn = "Learn how to import Python features.",
        explanationEn = "A module contains reusable functions. The import keyword makes its features available.",
        codeWalkthroughEn = "import math loads the math module. sqrt(25) calculates the square root of 25.",
        exerciseEn = "Import math and display the square root of 81.",
        correctionEn = """
import math
result = math.sqrt(81)
print(result)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-053",
        title = "Utiliser les alias avec as",
        objective = "Donner un nom court à un module importé.",
        explanation = "Le mot-clé as permet de donner un alias à un module. Cela peut rendre le code plus court et plus facile à lire.",
        exampleCode = """
import math as m

print(m.sqrt(49))
""".trimIndent(),
        codeWalkthrough = "math est importé sous le nom m. On utilise ensuite m.sqrt(49) pour calculer la racine carrée de 49.",
        exercise = "Importe le module random sous le nom hasard et affiche un nombre entier aléatoire entre 1 et 10.",
        correction = """
import random as hasard

nombre = hasard.randint(1, 10)
print(nombre)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel mot-clé permet de créer un alias ?",
                listOf("alias", "as", "name", "from"),
                1,
                "as donne un autre nom au module importé.",
                "Which keyword creates an alias?",
                listOf("alias", "as", "name", "from"),
                "as gives another name to an imported module."
            )
        ),
        titleEn = "Using aliases with as",
        objectiveEn = "Give a shorter name to an imported module.",
        explanationEn = "The as keyword creates an alias for an imported module.",
        codeWalkthroughEn = "math is imported as m. Then m.sqrt(49) calculates the square root of 49.",
        exerciseEn = "Import random as hasard and display a random integer between 1 and 10.",
        correctionEn = """
import random as hasard
number = hasard.randint(1, 10)
print(number)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-054",
        title = "Importer une fonction précise",
        objective = "Importer uniquement une fonction d'un module.",
        explanation = "Avec from et import, tu peux importer directement une fonction sans écrire le nom du module à chaque utilisation.",
        exampleCode = """
from math import sqrt

print(sqrt(64))
""".trimIndent(),
        codeWalkthrough = "from math import sqrt importe directement la fonction sqrt. Tu peux donc écrire sqrt(64) sans math.sqrt(64).",
        exercise = "Importe seulement la fonction pi n'est pas possible car pi est une constante. Importe plutôt ceil du module math et affiche ceil(4.2).",
        correction = """
from math import ceil

print(ceil(4.2))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle syntaxe importe une fonction précise ?",
                listOf("from math import sqrt", "math only sqrt", "import function sqrt", "load math.sqrt"),
                0,
                "from math import sqrt importe directement sqrt.",
                "Which syntax imports a specific function?",
                listOf("from math import sqrt", "math only sqrt", "import function sqrt", "load math.sqrt"),
                "from math import sqrt directly imports sqrt."
            )
        ),
        titleEn = "Importing a specific function",
        objectiveEn = "Import only one function from a module.",
        explanationEn = "The from and import keywords let you import a specific function.",
        codeWalkthroughEn = "from math import sqrt imports sqrt directly, so you can call sqrt(64).",
        exerciseEn = "Import ceil from math and display ceil(4.2).",
        correctionEn = """
from math import ceil
print(ceil(4.2))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-055",
        title = "Lire un fichier texte",
        objective = "Apprendre à ouvrir et lire un fichier.",
        explanation = "La fonction open() permet d'ouvrir un fichier. Le mode r signifie lecture. La méthode read() récupère son contenu. Le fichier doit exister.",
        exampleCode = """
with open("message.txt", "r", encoding="utf-8") as fichier:
    contenu = fichier.read()

print(contenu)
""".trimIndent(),
        codeWalkthrough = "open ouvre message.txt en lecture. with ferme automatiquement le fichier à la fin du bloc. read() récupère tout le texte.",
        exercise = "Écris un programme qui ouvre notes.txt en lecture et affiche son contenu.",
        correction = """
with open("notes.txt", "r", encoding="utf-8") as fichier:
    contenu = fichier.read()

print(contenu)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel mode ouvre un fichier pour le lire ?",
                listOf("w", "a", "r", "x"),
                2,
                "Le mode r signifie read, donc lecture.",
                "Which mode opens a file for reading?",
                listOf("w", "a", "r", "x"),
                "The r mode means read."
            )
        ),
        titleEn = "Reading a text file",
        objectiveEn = "Learn how to open and read a file.",
        explanationEn = "The open() function opens a file. The r mode means reading, and read() retrieves its content.",
        codeWalkthroughEn = "open opens message.txt. The with statement closes the file automatically. read() retrieves its text.",
        exerciseEn = "Write a program that opens notes.txt for reading and displays its content.",
        correctionEn = """
with open("notes.txt", "r", encoding="utf-8") as file:
    content = file.read()
print(content)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-056",
        title = "Écrire dans un fichier",
        objective = "Enregistrer des informations dans un fichier texte.",
        explanation = "Le mode w permet d'écrire dans un fichier. Attention : il remplace le contenu existant. La méthode write() écrit du texte.",
        exampleCode = """
with open("message.txt", "w", encoding="utf-8") as fichier:
    fichier.write("Bonjour LENGE CODER !")
""".trimIndent(),
        codeWalkthrough = "Le fichier est ouvert en mode écriture. write() enregistre le message. Si le fichier n'existe pas, Python le crée.",
        exercise = "Crée un fichier bienvenue.txt et écris dedans : Je commence à programmer avec Python.",
        correction = """
with open("bienvenue.txt", "w", encoding="utf-8") as fichier:
    fichier.write("Je commence à programmer avec Python.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle méthode écrit du texte dans un fichier ?",
                listOf("read()", "write()", "print()", "input()"),
                1,
                "write() écrit du contenu dans un fichier.",
                "Which method writes text into a file?",
                listOf("read()", "write()", "print()", "input()"),
                "write() writes content into a file."
            )
        ),
        titleEn = "Writing to a file",
        objectiveEn = "Save information in a text file.",
        explanationEn = "The w mode writes to a file and replaces existing content. The write() method writes text.",
        codeWalkthroughEn = "The file opens in write mode. write() saves the message. Python creates the file if it does not exist.",
        exerciseEn = "Create welcome.txt and write: I am starting to program with Python.",
        correctionEn = """
with open("welcome.txt", "w", encoding="utf-8") as file:
    file.write("I am starting to program with Python.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-057",
        title = "Ajouter du contenu à un fichier",
        objective = "Ajouter du texte sans effacer les informations existantes.",
        explanation = "Le mode a signifie append. Il ajoute du contenu à la fin d'un fichier sans supprimer les données déjà enregistrées.",
        exampleCode = """
with open("journal.txt", "a", encoding="utf-8") as fichier:
    fichier.write("\\nNouvelle journée de programmation.")
""".trimIndent(),
        codeWalkthrough = "Le mode a ouvre le fichier pour ajouter du texte. Le caractère \\n permet de commencer une nouvelle ligne.",
        exercise = "Ajoute le texte Deuxième séance dans le fichier cours.txt sans effacer son ancien contenu.",
        correction = """
with open("cours.txt", "a", encoding="utf-8") as fichier:
    fichier.write("\\nDeuxième séance")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel mode ajoute du contenu à la fin d'un fichier ?",
                listOf("r", "w", "a", "x"),
                2,
                "Le mode a ajoute du contenu sans effacer l'ancien.",
                "Which mode appends content to a file?",
                listOf("r", "w", "a", "x"),
                "The a mode appends content without deleting previous text."
            )
        ),
        titleEn = "Appending content to a file",
        objectiveEn = "Add text without deleting existing information.",
        explanationEn = "The a mode appends new content to the end of a file.",
        codeWalkthroughEn = "The a mode opens the file for appending. The newline character starts a new line.",
        exerciseEn = "Append the text Second session to cours.txt without deleting its old content.",
        correctionEn = """
with open("cours.txt", "a", encoding="utf-8") as file:
    file.write("\\nSecond session")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-058",
        title = "Gérer les erreurs de fichiers",
        objective = "Éviter l'arrêt du programme lorsqu'un fichier est absent.",
        explanation = "FileNotFoundError apparaît lorsqu'un fichier demandé n'existe pas. try et except permettent de gérer cette situation proprement.",
        exampleCode = """
try:
    with open("inconnu.txt", "r", encoding="utf-8") as fichier:
        print(fichier.read())
except FileNotFoundError:
    print("Le fichier est introuvable.")
""".trimIndent(),
        codeWalkthrough = "Python essaie d'ouvrir le fichier. S'il est absent, except intercepte FileNotFoundError et affiche un message.",
        exercise = "Essaie de lire absent.txt. Si le fichier n'existe pas, affiche Fichier manquant.",
        correction = """
try:
    with open("absent.txt", "r", encoding="utf-8") as fichier:
        print(fichier.read())
except FileNotFoundError:
    print("Fichier manquant")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle erreur indique qu'un fichier est introuvable ?",
                listOf("ValueError", "FileNotFoundError", "NameError", "TypeError"),
                1,
                "FileNotFoundError indique que le fichier demandé est absent.",
                "Which error means that a file cannot be found?",
                listOf("ValueError", "FileNotFoundError", "NameError", "TypeError"),
                "FileNotFoundError means the requested file is missing."
            )
        ),
        titleEn = "Handling file errors",
        objectiveEn = "Prevent a program from stopping when a file is missing.",
        explanationEn = "FileNotFoundError occurs when a requested file does not exist. try and except handle this situation.",
        codeWalkthroughEn = "Python tries to open the file. If it is missing, except catches the error and displays a message.",
        exerciseEn = "Try to read absent.txt. If it does not exist, display File missing.",
        correctionEn = """
try:
    with open("absent.txt", "r", encoding="utf-8") as file:
        print(file.read())
except FileNotFoundError:
    print("File missing")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-059",
        title = "Les listes et dictionnaires imbriqués",
        objective = "Organiser des informations complexes dans des structures Python.",
        explanation = "Une liste peut contenir des dictionnaires. Cette organisation est utile pour représenter plusieurs étudiants avec leurs noms et leurs notes.",
        exampleCode = """
etudiants = [
    {"nom": "Amina", "note": 15},
    {"nom": "David", "note": 18}
]

for etudiant in etudiants:
    print(etudiant["nom"], etudiant["note"])
""".trimIndent(),
        codeWalkthrough = "etudiants est une liste de dictionnaires. La boucle parcourt chaque étudiant et affiche son nom et sa note.",
        exercise = "Crée une liste contenant deux dictionnaires représentant deux produits. Chaque produit doit avoir un nom et un prix. Affiche leurs informations.",
        correction = """
produits = [
    {"nom": "Clavier", "prix": 20},
    {"nom": "Souris", "prix": 10}
]

for produit in produits:
    print(produit["nom"], produit["prix"])
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Comment accéder au nom d'un étudiant dans cette structure ?",
                listOf("etudiants.nom", "etudiants[0][nom]", "etudiants[0][\"nom\"]", "nom.etudiants"),
                2,
                "On accède au premier dictionnaire avec [0], puis à sa clé avec [\"nom\"].",
                "How do you access a student's name in this structure?",
                listOf("etudiants.nom", "etudiants[0][nom]", "etudiants[0][\"nom\"]", "nom.etudiants"),
                "Use [0] to access the first dictionary, then [\"nom\"] for its key."
            )
        ),
        titleEn = "Nested lists and dictionaries",
        objectiveEn = "Organize complex information using Python data structures.",
        explanationEn = "A list can contain dictionaries. This is useful for representing students with names and grades.",
        codeWalkthroughEn = "etudiants is a list of dictionaries. The loop visits each student and displays the name and grade.",
        exerciseEn = "Create a list containing two product dictionaries. Each product must have a name and a price. Display their information.",
        correctionEn = """
products = [
    {"name": "Keyboard", "price": 20},
    {"name": "Mouse", "price": 10}
]
for product in products:
    print(product["name"], product["price"])
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-060",
        title = "Mini-projet : gestion des étudiants",
        objective = "Réunir les connaissances du niveau débutant dans un programme pratique.",
        explanation = "Tu vas créer un petit programme de gestion des étudiants. Il stocke des noms et des notes, calcule une moyenne et affiche les résultats. Ce projet utilise les listes, dictionnaires, boucles, fonctions et conditions.",
        exampleCode = """
etudiants = [
    {"nom": "Amina", "note": 15},
    {"nom": "David", "note": 18},
    {"nom": "Paul", "note": 12}
]

def moyenne(notes):
    return sum(notes) / len(notes)

notes = [e["note"] for e in etudiants]

for etudiant in etudiants:
    statut = "Réussi" if etudiant["note"] >= 10 else "Échec"
    print(etudiant["nom"], etudiant["note"], statut)

print("Moyenne :", moyenne(notes))
""".trimIndent(),
        codeWalkthrough = "La liste contient trois étudiants. La fonction moyenne calcule la moyenne des notes. Une compréhension de liste extrait les notes. La boucle affiche chaque résultat et la condition détermine si l'étudiant a réussi.",
        exercise = "Améliore le projet : ajoute un troisième étudiant de ton choix, calcule la moyenne de la classe et affiche le nom de l'étudiant qui possède la meilleure note.",
        correction = """
etudiants = [
    {"nom": "Amina", "note": 15},
    {"nom": "David", "note": 18},
    {"nom": "Paul", "note": 12},
    {"nom": "Sara", "note": 20}
]

notes = [e["note"] for e in etudiants]
moyenne = sum(notes) / len(notes)

meilleur = max(etudiants, key=lambda e: e["note"])

for etudiant in etudiants:
    statut = "Réussi" if etudiant["note"] >= 10 else "Échec"
    print(etudiant["nom"], etudiant["note"], statut)

print("Moyenne :", moyenne)
print("Meilleur étudiant :", meilleur["nom"])
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle fonction Python calcule la somme des notes ?",
                listOf("max()", "sum()", "len()", "min()"),
                1,
                "sum() additionne les valeurs d'une collection.",
                "Which Python function calculates the sum of grades?",
                listOf("max()", "sum()", "len()", "min()"),
                "sum() adds the values in a collection."
            ),
            QuizQuestion(
                "Quelle fonction trouve la valeur la plus élevée ?",
                listOf("min()", "sort()", "max()", "count()"),
                2,
                "max() retourne la valeur la plus élevée.",
                "Which function finds the highest value?",
                listOf("min()", "sort()", "max()", "count()"),
                "max() returns the highest value."
            )
        ),
        titleEn = "Mini-project: student management",
        objectiveEn = "Combine beginner Python skills in a practical program.",
        explanationEn = "Build a small student management program. It stores names and grades, calculates an average and displays results. It uses lists, dictionaries, loops, functions and conditions.",
        codeWalkthroughEn = "The list contains three students. The average function calculates the mean. A list comprehension extracts grades. The loop displays each result and the condition determines whether the student passed.",
        exerciseEn = "Improve the project: add another student, calculate the class average and display the student with the highest grade.",
        correctionEn = """
students = [
    {"name": "Amina", "grade": 15},
    {"name": "David", "grade": 18},
    {"name": "Paul", "grade": 12},
    {"name": "Sara", "grade": 20}
]

grades = [s["grade"] for s in students]
average = sum(grades) / len(grades)
best = max(students, key=lambda s: s["grade"])

for student in students:
    status = "Passed" if student["grade"] >= 10 else "Failed"
    print(student["name"], student["grade"], status)

print("Average:", average)
print("Best student:", best["name"])
""".trimIndent()
    )
)
