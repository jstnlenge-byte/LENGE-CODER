package com.lenge.coder

fun pythonBeginnerLessonsPart4(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-031",
        title = "Manipuler les chaînes de caractères",
        objective = "Comprendre comment accéder aux caractères d'une chaîne.",
        explanation = "Une chaîne de caractères est une séquence de caractères. On peut accéder à chaque caractère avec son indice, parcourir la chaîne ou récupérer une partie avec le slicing.",
        exampleCode = """
langage = "Python"

print(langage[0])
print(langage[-1])
print(langage[0:3])
""".trimIndent(),
        codeWalkthrough = "L'indice 0 donne P. L'indice -1 donne le dernier caractère, n. La tranche [0:3] donne les trois premiers caractères : Pyt.",
        exercise = "Crée une variable mot contenant Programmation. Affiche son premier caractère, son dernier caractère et les quatre premiers caractères.",
        correction = """
mot = "Programmation"

print(mot[0])
print(mot[-1])
print(mot[:4])
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que représente l'indice -1 dans une chaîne Python ?",
                answers = listOf("Le premier caractère", "Le deuxième caractère", "Le dernier caractère", "Un espace"),
                correctAnswerIndex = 2,
                explanation = "L'indice -1 désigne le dernier caractère d'une séquence."
            )
        ),
        titleEn = "Working with strings",
        objectiveEn = "Understand how to access characters in a string.",
        explanationEn = "A string is a sequence of characters. You can access characters by index, iterate over the string or extract a slice.",
        codeWalkthroughEn = "Index 0 returns P. Index -1 returns the last character, n. Slice [0:3] returns Pyt.",
        exerciseEn = "Create a variable word containing Programming. Display its first character, last character and first four characters.",
        correctionEn = """
word = "Programming"

print(word[0])
print(word[-1])
print(word[:4])
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-032",
        title = "Mettre un texte en majuscules et minuscules",
        objective = "Transformer la casse d'une chaîne avec upper() et lower().",
        explanation = "upper() retourne une nouvelle chaîne en majuscules. lower() retourne une nouvelle chaîne en minuscules. Ces méthodes ne modifient pas directement la chaîne originale.",
        exampleCode = """
message = "Lenge Coder"

print(message.upper())
print(message.lower())
print(message)
""".trimIndent(),
        codeWalkthrough = "Le premier appel affiche LENGE CODER. Le deuxième affiche lenge coder. La variable message reste inchangée.",
        exercise = "Crée une variable pays contenant Zambie. Affiche-la en majuscules puis en minuscules.",
        correction = """
pays = "Zambie"

print(pays.upper())
print(pays.lower())
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle méthode transforme une chaîne en majuscules ?",
                answers = listOf("lower()", "upper()", "strip()", "split()"),
                correctAnswerIndex = 1,
                explanation = "upper() retourne une version en majuscules."
            )
        ),
        titleEn = "Changing text case",
        objectiveEn = "Change string case using upper() and lower().",
        explanationEn = "upper() returns an uppercase string. lower() returns a lowercase string. Neither changes the original string.",
        codeWalkthroughEn = "The first call displays LENGE CODER. The second displays lenge coder. The original variable remains unchanged.",
        exerciseEn = "Create a country variable containing Zambia. Display it in uppercase and lowercase.",
        correctionEn = """
country = "Zambia"

print(country.upper())
print(country.lower())
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-033",
        title = "Nettoyer un texte avec strip()",
        objective = "Supprimer les espaces inutiles au début et à la fin d'un texte.",
        explanation = "strip() retire les espaces et caractères blancs au début et à la fin d'une chaîne. lstrip() agit à gauche et rstrip() à droite.",
        exampleCode = """
nom = "   Justin   "

print(nom.strip())
print(nom.lstrip())
print(nom.rstrip())
""".trimIndent(),
        codeWalkthrough = "strip() retire les espaces des deux côtés. lstrip() retire seulement ceux de gauche. rstrip() retire ceux de droite.",
        exercise = "Crée une variable email contenant des espaces autour de l'adresse. Utilise strip() pour nettoyer le texte.",
        correction = """
email = "   justin@example.com   "

email_propre = email.strip()
print(email_propre)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que fait strip() ?",
                answers = listOf("Supprime les espaces au milieu", "Retire les espaces au début et à la fin", "Met en majuscules", "Découpe une liste"),
                correctAnswerIndex = 1,
                explanation = "strip() retire les caractères blancs au début et à la fin de la chaîne."
            )
        ),
        titleEn = "Cleaning text with strip()",
        objectiveEn = "Remove unnecessary whitespace at the beginning and end of text.",
        explanationEn = "strip() removes whitespace at both ends. lstrip() works on the left and rstrip() on the right.",
        codeWalkthroughEn = "strip() removes spaces on both sides. lstrip() removes left spaces only. rstrip() removes right spaces only.",
        exerciseEn = "Create an email variable with spaces around the address. Use strip() to clean it.",
        correctionEn = """
email = "   justin@example.com   "

clean_email = email.strip()
print(clean_email)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-034",
        title = "Découper un texte avec split()",
        objective = "Transformer une chaîne en liste de morceaux.",
        explanation = "split() découpe une chaîne en une liste selon un séparateur. Par défaut, les espaces servent de séparateurs. On peut fournir un autre séparateur, comme une virgule.",
        exampleCode = """
phrase = "Apprendre Python est utile"
mots = phrase.split()

print(mots)

langages = "Python,Java,Kotlin"
liste = langages.split(",")

print(liste)
""".trimIndent(),
        codeWalkthrough = "Le premier split() sépare les mots par les espaces. Le deuxième utilise la virgule pour séparer les langages.",
        exercise = "Découpe la chaîne 'rouge;vert;bleu' en une liste avec le point-virgule comme séparateur.",
        correction = """
couleurs = "rouge;vert;bleu"
liste = couleurs.split(";")

print(liste)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel est le résultat habituel de split() ?",
                answers = listOf("Un nombre", "Une liste", "Un dictionnaire", "Un booléen"),
                correctAnswerIndex = 1,
                explanation = "split() retourne une liste contenant les morceaux de la chaîne."
            )
        ),
        titleEn = "Splitting text with split()",
        objectiveEn = "Turn a string into a list of pieces.",
        explanationEn = "split() divides a string into a list using a separator. Spaces are the default separator.",
        codeWalkthroughEn = "The first split() separates words by spaces. The second uses commas to separate programming languages.",
        exerciseEn = "Split the string 'red;green;blue' into a list using the semicolon separator.",
        correctionEn = """
colors = "red;green;blue"
items = colors.split(";")

print(items)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-035",
        title = "Remplacer du texte avec replace()",
        objective = "Remplacer une partie d'une chaîne de caractères.",
        explanation = "replace(ancien, nouveau) retourne une nouvelle chaîne dans laquelle les occurrences de l'ancien texte sont remplacées par le nouveau texte. On peut aussi limiter le nombre de remplacements.",
        exampleCode = """
message = "J'apprends Java"
nouveau = message.replace("Java", "Python")

print(nouveau)
""".trimIndent(),
        codeWalkthrough = "Python cherche Java dans la chaîne et le remplace par Python. La variable originale reste inchangée.",
        exercise = "Dans la phrase 'J'aime le code difficile', remplace difficile par intéressant.",
        correction = """
phrase = "J'aime le code difficile"
resultat = phrase.replace("difficile", "interessant")

print(resultat)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle méthode permet de remplacer un texte par un autre ?",
                answers = listOf("split()", "replace()", "strip()", "upper()"),
                correctAnswerIndex = 1,
                explanation = "replace() remplace les occurrences d'un texte par un autre."
            )
        ),
        titleEn = "Replacing text with replace()",
        objectiveEn = "Replace part of a string.",
        explanationEn = "replace(old, new) returns a new string where occurrences of old text are replaced with new text.",
        codeWalkthroughEn = "Python searches for Java and replaces it with Python. The original variable remains unchanged.",
        exerciseEn = "In the sentence 'I like difficult coding', replace difficult with interesting.",
        correctionEn = """
sentence = "I like difficult coding"
result = sentence.replace("difficult", "interesting")

print(result)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-036",
        title = "Créer des f-strings",
        objective = "Insérer facilement des variables dans un texte.",
        explanation = "Une f-string commence par la lettre f avant les guillemets. Elle permet d'insérer une expression Python entre accolades directement dans le texte.",
        exampleCode = """
nom = "Justin"
age = 20

message = f"Je m'appelle {nom} et j'ai {age} ans."
print(message)
""".trimIndent(),
        codeWalkthrough = "Python remplace {nom} par Justin et {age} par 20 au moment de créer la chaîne.",
        exercise = "Crée les variables produit et prix. Affiche une phrase indiquant le nom du produit et son prix avec une f-string.",
        correction = """
produit = "Ordinateur"
prix = 500

print(f"Le {produit} coûte {prix} dollars.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel caractère permet d'insérer une variable dans une f-string ?",
                answers = listOf("Des crochets []", "Des accolades {}", "Des parenthèses ()", "Des chevrons <>"),
                correctAnswerIndex = 1,
                explanation = "Les expressions à insérer dans une f-string sont placées entre accolades."
            )
        ),
        titleEn = "Creating f-strings",
        objectiveEn = "Easily insert variables into text.",
        explanationEn = "An f-string starts with f before the quotation mark. Python expressions can be inserted inside curly braces.",
        codeWalkthroughEn = "Python replaces {name} with Justin and {age} with 20 when creating the string.",
        exerciseEn = "Create product and price variables. Display a sentence containing both using an f-string.",
        correctionEn = """
product = "Computer"
price = 500

print(f"The {product} costs {price} dollars.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-037",
        title = "Rechercher et vérifier dans une chaîne",
        objective = "Tester la présence d'un texte et vérifier certaines propriétés.",
        explanation = "L'opérateur in vérifie si un élément existe dans une chaîne. Les méthodes startswith() et endswith() vérifient respectivement le début et la fin d'une chaîne.",
        exampleCode = """
email = "justin@example.com"

print("@" in email)
print(email.startswith("justin"))
print(email.endswith(".com"))
""".trimIndent(),
        codeWalkthrough = "Les trois tests renvoient True : le symbole @ existe, l'adresse commence par justin et elle se termine par .com.",
        exercise = "Crée une variable fichier contenant rapport.pdf. Vérifie si elle se termine par .pdf.",
        correction = """
fichier = "rapport.pdf"

if fichier.endswith(".pdf"):
    print("C'est un fichier PDF")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que vérifie startswith() ?",
                answers = listOf("La fin d'une chaîne", "Le début d'une chaîne", "La longueur d'une liste", "Le type d'un nombre"),
                correctAnswerIndex = 1,
                explanation = "startswith() vérifie si une chaîne commence par le texte fourni."
            )
        ),
        titleEn = "Searching and checking strings",
        objectiveEn = "Test whether text is present and check string properties.",
        explanationEn = "The in operator checks whether text exists in a string. startswith() and endswith() check its beginning and ending.",
        codeWalkthroughEn = "All three checks return True: @ exists, the address begins with justin and ends with .com.",
        exerciseEn = "Create a variable file containing report.pdf. Check whether it ends with .pdf.",
        correctionEn = """
file = "report.pdf"

if file.endswith(".pdf"):
    print("This is a PDF file")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-038",
        title = "Les opérations numériques avancées",
        objective = "Utiliser les opérateurs modulo, puissance et division entière.",
        explanation = "L'opérateur % retourne le reste d'une division. ** calcule une puissance. // effectue une division entière en arrondissant vers le bas.",
        exampleCode = """
print(10 % 3)
print(2 ** 4)
print(10 // 3)
""".trimIndent(),
        codeWalkthrough = "10 % 3 donne 1, car il reste 1. 2 ** 4 donne 16. 10 // 3 donne 3.",
        exercise = "Calcule le reste de 17 divisé par 5, le carré de 7 et la division entière de 20 par 3.",
        correction = """
print(17 % 5)
print(7 ** 2)
print(20 // 3)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel opérateur calcule le reste d'une division ?",
                answers = listOf("/", "//", "%", "**"),
                correctAnswerIndex = 2,
                explanation = "% est l'opérateur modulo : il retourne le reste de la division."
            )
        ),
        titleEn = "Advanced numeric operations",
        objectiveEn = "Use modulo, exponentiation and floor division operators.",
        explanationEn = "% returns a division remainder. ** calculates a power. // performs floor division.",
        codeWalkthroughEn = "10 % 3 returns 1. 2 ** 4 returns 16. 10 // 3 returns 3.",
        exerciseEn = "Calculate the remainder of 17 divided by 5, the square of 7 and floor division of 20 by 3.",
        correctionEn = """
print(17 % 5)
print(7 ** 2)
print(20 // 3)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-039",
        title = "Utiliser le module math",
        objective = "Découvrir les fonctions mathématiques fournies par Python.",
        explanation = "Le module math contient des fonctions et constantes mathématiques. On peut importer le module avec import math et utiliser sqrt() pour la racine carrée, ceil() pour arrondir vers le haut et floor() vers le bas.",
        exampleCode = """
import math

print(math.sqrt(25))
print(math.ceil(4.2))
print(math.floor(4.8))
""".trimIndent(),
        codeWalkthrough = "sqrt(25) donne 5.0. ceil(4.2) donne 5. floor(4.8) donne 4.",
        exercise = "Importe math et affiche la racine carrée de 81 ainsi que la valeur arrondie vers le haut de 6.1.",
        correction = """
import math

print(math.sqrt(81))
print(math.ceil(6.1))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle fonction du module math calcule une racine carrée ?",
                answers = listOf("math.power()", "math.sqrt()", "math.root()", "math.square()"),
                correctAnswerIndex = 1,
                explanation = "math.sqrt() calcule la racine carrée d'un nombre."
            )
        ),
        titleEn = "Using the math module",
        objectiveEn = "Discover mathematical functions provided by Python.",
        explanationEn = "The math module contains mathematical functions and constants. Import it with import math. sqrt() calculates square roots.",
        codeWalkthroughEn = "sqrt(25) returns 5.0. ceil(4.2) returns 5. floor(4.8) returns 4.",
        exerciseEn = "Import math and display the square root of 81 and the ceiling of 6.1.",
        correctionEn = """
import math

print(math.sqrt(81))
print(math.ceil(6.1))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-040",
        title = "Convertir les types de données",
        objective = "Convertir correctement des valeurs entre texte, nombres et booléens.",
        explanation = "int() convertit une valeur compatible en entier, float() en nombre décimal et str() en texte. bool() convertit une valeur en booléen. Une conversion impossible, comme int('bonjour'), provoque une erreur.",
        exampleCode = """
texte = "25"
entier = int(texte)
decimal = float(texte)
message = str(entier)

print(entier + 5)
print(decimal)
print(message)
print(bool(0))
""".trimIndent(),
        codeWalkthrough = "Le texte 25 devient un entier et un nombre décimal. str() transforme ensuite l'entier en texte. bool(0) donne False.",
        exercise = "Convertis le texte '45' en entier, ajoute 5 et affiche le résultat. Convertis ensuite le résultat en chaîne.",
        correction = """
texte = "45"
nombre = int(texte)

resultat = nombre + 5
resultat_texte = str(resultat)

print(resultat)
print(resultat_texte)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle fonction convertit une chaîne numérique en entier ?",
                answers = listOf("str()", "float()", "int()", "list()"),
                correctAnswerIndex = 2,
                explanation = "int() convertit une valeur compatible en nombre entier."
            )
        ),
        titleEn = "Converting data types",
        objectiveEn = "Convert values between text, numbers and Booleans.",
        explanationEn = "int() converts compatible values to integers, float() to decimals, str() to text and bool() to Boolean values.",
        codeWalkthroughEn = "The text 25 becomes an integer and a float. str() converts the integer back to text. bool(0) returns False.",
        exerciseEn = "Convert the text '45' into an integer, add 5 and display the result. Then convert the result into a string.",
        correctionEn = """
text_value = "45"
number = int(text_value)

result = number + 5
result_text = str(result)

print(result)
print(result_text)
""".trimIndent()
    )
)
