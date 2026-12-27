package com.lenge.coder

fun pythonBeginnerLessons(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-001",
        title = "Découvrir Python",
        objective = "Comprendre le rôle de Python et exécuter un premier programme.",
        explanation = "Python est un langage de programmation polyvalent. Il est utilisé pour automatiser des tâches, créer des applications, analyser des données et travailler dans l'intelligence artificielle. Un programme est une suite d'instructions exécutées par l'ordinateur.",
        exampleCode = """
print("Bonjour LENGE CODER !")
print("Je commence à programmer.")
""".trimIndent(),
        codeWalkthrough = "print() affiche un message dans la console. Les guillemets indiquent que le contenu est du texte. Chaque appel à print() affiche une nouvelle ligne.",
        exercise = "Écris un programme qui affiche trois lignes : ton prénom, ton pays et le nom LENGE CODER.",
        correction = """
print("Justin")
print("RDC")
print("LENGE CODER")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle instruction affiche un message en Python ?",
                listOf("show()", "print()", "displayText()", "echo()"),
                1,
                "print() est la fonction Python utilisée pour afficher une information."
            )
        ),
        titleEn = "Discover Python",
        objectiveEn = "Understand Python and run your first program.",
        explanationEn = "Python is a versatile programming language used for automation, applications, data analysis and artificial intelligence. A program is a sequence of instructions executed by a computer.",
        codeWalkthroughEn = "print() displays a message in the console. Quotation marks identify text. Each print() call displays a new line.",
        exerciseEn = "Write a program that displays three lines: your first name, your country and LENGE CODER.",
        correctionEn = """
print("Justin")
print("DRC")
print("LENGE CODER")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-002",
        title = "Les commentaires",
        objective = "Écrire des commentaires pour expliquer son code.",
        explanation = "Un commentaire est une note destinée aux personnes qui lisent le programme. Python ignore les commentaires qui commencent par le symbole #. Ils permettent de rendre le code plus facile à comprendre.",
        exampleCode = """
# Mon premier commentaire
print("Bonjour")

# Afficher un deuxième message
print("Bienvenue")
""".trimIndent(),
        codeWalkthrough = "Les lignes qui commencent par # sont des commentaires. Elles ne sont pas exécutées. Les deux instructions print() sont exécutées normalement.",
        exercise = "Ajoute un commentaire avant chaque instruction qui explique ce qu'elle fait.",
        correction = """
# Afficher un message de bienvenue
print("Bonjour")

# Afficher le nom de l'application
print("LENGE CODER")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel symbole commence un commentaire Python sur une ligne ?",
                listOf("//", "#", "<!--", "/*"),
                1,
                "Le symbole # commence un commentaire sur une ligne en Python."
            )
        ),
        titleEn = "Comments",
        objectiveEn = "Write comments to explain your code.",
        explanationEn = "A comment is a note for people reading a program. Python ignores comments that begin with #. Comments make code easier to understand.",
        codeWalkthroughEn = "Lines beginning with # are comments and are not executed. The print() instructions run normally.",
        exerciseEn = "Add a comment before each instruction to explain what it does.",
        correctionEn = """
# Display a welcome message
print("Hello")

# Display the application name
print("LENGE CODER")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-003",
        title = "Créer des variables",
        objective = "Stocker des informations dans des variables.",
        explanation = "Une variable est un nom associé à une valeur. Elle permet de conserver une information et de la réutiliser plus tard. En Python, on utilise le signe = pour affecter une valeur à une variable.",
        exampleCode = """
nom = "Justin"
pays = "RDC"
age = 20

print(nom)
print(pays)
print(age)
""".trimIndent(),
        codeWalkthrough = "nom reçoit le texte Justin. pays reçoit le texte RDC. age reçoit le nombre 20. Les trois appels print() affichent les valeurs stockées.",
        exercise = "Crée les variables nom, ville et age. Donne-leur des valeurs puis affiche-les.",
        correction = """
nom = "Justin"
ville = "Lusaka"
age = 20

print(nom)
print(ville)
print(age)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel symbole permet d'affecter une valeur à une variable ?",
                listOf("=", "==", "+", "!="),
                0,
                "Le signe = affecte une valeur à une variable."
            )
        ),
        titleEn = "Creating variables",
        objectiveEn = "Store information in variables.",
        explanationEn = "A variable is a name associated with a value. It stores information that can be reused later. Python uses = to assign a value to a variable.",
        codeWalkthroughEn = "nom receives the text Justin. pays receives RDC. age receives the number 20. The print() calls display these values.",
        exerciseEn = "Create variables named name, city and age. Assign values and display them.",
        correctionEn = """
name = "Justin"
city = "Lusaka"
age = 20

print(name)
print(city)
print(age)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-004",
        title = "Les chaînes de caractères",
        objective = "Manipuler des textes en Python.",
        explanation = "Une chaîne de caractères représente du texte. Elle peut être écrite entre guillemets simples ou doubles. L'opérateur + permet de réunir plusieurs chaînes.",
        exampleCode = """
prenom = "Justin"
nom = "Lenge"

nom_complet = prenom + " " + nom
print(nom_complet)
""".trimIndent(),
        codeWalkthrough = "Les variables prenom et nom contiennent du texte. L'opérateur + assemble les deux textes. La chaîne contenant un espace évite de coller les deux mots.",
        exercise = "Crée deux variables contenant ton prénom et ton nom, puis affiche ton nom complet.",
        correction = """
prenom = "Justin"
nom = "Lenge"

nom_complet = prenom + " " + nom
print(nom_complet)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel type de donnée représente du texte ?",
                listOf("int", "str", "bool", "float"),
                1,
                "str est le type Python utilisé pour les chaînes de caractères."
            )
        ),
        titleEn = "Strings",
        objectiveEn = "Manipulate text in Python.",
        explanationEn = "A string represents text. It can be written between single or double quotation marks. The + operator joins strings.",
        codeWalkthroughEn = "The variables contain text. The + operator joins them. The extra space keeps the words separated.",
        exerciseEn = "Create two variables containing your first and last names, then display your full name.",
        correctionEn = """
first_name = "Justin"
last_name = "Lenge"

full_name = first_name + " " + last_name
print(full_name)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-005",
        title = "Les nombres entiers et décimaux",
        objective = "Utiliser les nombres entiers et les nombres décimaux.",
        explanation = "Python distingue notamment int pour les nombres entiers et float pour les nombres décimaux. Ces types permettent de représenter des âges, des quantités, des prix et des mesures.",
        exampleCode = """
age = 20
prix = 12.5

print(age)
print(prix)
print(type(age))
print(type(prix))
""".trimIndent(),
        codeWalkthrough = "age contient un entier. prix contient un nombre décimal. type() indique le type de la valeur passée en argument.",
        exercise = "Crée une variable pour un nombre d'articles et une autre pour leur prix décimal. Affiche leurs types.",
        correction = """
quantite = 5
prix = 12.5

print(type(quantite))
print(type(prix))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel type représente généralement un nombre décimal ?",
                listOf("str", "bool", "float", "list"),
                2,
                "float représente les nombres à virgule flottante."
            )
        ),
        titleEn = "Integers and decimal numbers",
        objectiveEn = "Use integers and decimal numbers.",
        explanationEn = "Python uses int for integers and float for decimal numbers. These types represent ages, quantities, prices and measurements.",
        codeWalkthroughEn = "age contains an integer. prix contains a decimal number. type() tells you the type of a value.",
        exerciseEn = "Create a variable for an item quantity and another for its decimal price. Display their types.",
        correctionEn = """
quantity = 5
price = 12.5

print(type(quantity))
print(type(price))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-006",
        title = "Les valeurs booléennes",
        objective = "Comprendre les valeurs True et False.",
        explanation = "Le type bool représente une valeur logique : True ou False. Il sert notamment à prendre des décisions dans un programme et à vérifier si une condition est vraie.",
        exampleCode = """
est_etudiant = True
est_connecte = False

print(est_etudiant)
print(est_connecte)
print(type(est_etudiant))
""".trimIndent(),
        codeWalkthrough = "True signifie vrai et False signifie faux. Python distingue les majuscules et les minuscules : il faut écrire exactement True et False.",
        exercise = "Crée trois variables booléennes décrivant si une personne est majeure, inscrite et connectée.",
        correction = """
est_majeur = True
est_inscrit = True
est_connecte = False

print(est_majeur)
print(est_inscrit)
print(est_connecte)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelles sont les deux valeurs booléennes de Python ?",
                listOf("YES et NO", "1 et 0 uniquement", "True et False", "ON et OFF"),
                2,
                "Les deux valeurs booléennes Python sont True et False."
            )
        ),
        titleEn = "Boolean values",
        objectiveEn = "Understand True and False.",
        explanationEn = "The bool type represents a logical value: True or False. It is used to make decisions and test conditions.",
        codeWalkthroughEn = "True means true and False means false. Python is case-sensitive, so write these values exactly as shown.",
        exerciseEn = "Create three Boolean variables describing whether a person is an adult, registered and connected.",
        correctionEn = """
is_adult = True
is_registered = True
is_connected = False

print(is_adult)
print(is_registered)
print(is_connected)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-007",
        title = "Les opérations mathématiques",
        objective = "Effectuer des calculs avec les opérateurs Python.",
        explanation = "Python permet d'effectuer des additions, soustractions, multiplications et divisions. Il propose aussi // pour la division entière, % pour le reste et ** pour la puissance.",
        exampleCode = """
a = 10
b = 3

print(a + b)
print(a - b)
print(a * b)
print(a / b)
print(a // b)
print(a % b)
print(a ** b)
""".trimIndent(),
        codeWalkthrough = "+ additionne, - soustrait, * multiplie, / divise, // effectue une division entière, % donne le reste et ** calcule une puissance.",
        exercise = "Avec a = 15 et b = 4, affiche la somme, le produit et le reste de la division.",
        correction = """
a = 15
b = 4

print(a + b)
print(a * b)
print(a % b)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel opérateur calcule le reste d'une division ?",
                listOf("/", "//", "%", "**"),
                2,
                "L'opérateur % retourne le reste de la division."
            )
        ),
        titleEn = "Mathematical operations",
        objectiveEn = "Perform calculations using Python operators.",
        explanationEn = "Python supports addition, subtraction, multiplication and division. It also provides // for floor division, % for remainder and ** for exponentiation.",
        codeWalkthroughEn = "+ adds, - subtracts, * multiplies, / divides, // performs floor division, % returns the remainder and ** calculates a power.",
        exerciseEn = "With a = 15 and b = 4, display their sum, product and division remainder.",
        correctionEn = """
a = 15
b = 4

print(a + b)
print(a * b)
print(a % b)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-008",
        title = "Recevoir une information avec input()",
        objective = "Demander une information à l'utilisateur.",
        explanation = "input() affiche une demande et attend que l'utilisateur saisisse une information. La valeur retournée est une chaîne de caractères, même si l'utilisateur saisit des chiffres.",
        exampleCode = """
nom = input("Quel est ton nom ? ")
print("Bienvenue " + nom)
""".trimIndent(),
        codeWalkthrough = "Le programme attend une saisie. La réponse est stockée dans nom. Ensuite, print() affiche un message qui utilise cette réponse.",
        exercise = "Demande à l'utilisateur son prénom et sa ville, puis affiche les deux informations.",
        correction = """
prenom = input("Ton prénom : ")
ville = input("Ta ville : ")

print("Bonjour " + prenom)
print("Tu habites à " + ville)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle fonction permet de demander une saisie à l'utilisateur ?",
                listOf("print()", "input()", "type()", "range()"),
                1,
                "input() attend une saisie de l'utilisateur."
            )
        ),
        titleEn = "Getting input with input()",
        objectiveEn = "Ask the user for information.",
        explanationEn = "input() displays a prompt and waits for the user to type something. The returned value is a string, even when the user enters digits.",
        codeWalkthroughEn = "The program waits for input. The response is stored in nom. Then print() displays a message using that response.",
        exerciseEn = "Ask the user for their first name and city, then display both pieces of information.",
        correctionEn = """
first_name = input("Your first name: ")
city = input("Your city: ")

print("Hello " + first_name)
print("You live in " + city)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-009",
        title = "Convertir les types de données",
        objective = "Convertir du texte en nombre et inversement.",
        explanation = "int() convertit une valeur compatible en entier. float() la convertit en nombre décimal. str() convertit une valeur en texte. Ces conversions sont utiles car input() retourne toujours du texte.",
        exampleCode = """
age_texte = input("Ton âge : ")
age = int(age_texte)

annee_prochaine = age + 1
print(annee_prochaine)
""".trimIndent(),
        codeWalkthrough = "input() reçoit le texte saisi. int() transforme ce texte en entier. Le programme peut alors ajouter 1 à l'âge.",
        exercise = "Demande deux nombres à l'utilisateur, convertis-les en entiers et affiche leur somme.",
        correction = """
nombre1 = int(input("Premier nombre : "))
nombre2 = int(input("Deuxième nombre : "))

somme = nombre1 + nombre2
print(somme)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quelle fonction convertit une valeur en entier ?",
                listOf("str()", "float()", "int()", "boolText()"),
                2,
                "int() convertit une valeur compatible en nombre entier."
            )
        ),
        titleEn = "Converting data types",
        objectiveEn = "Convert text into numbers and numbers into text.",
        explanationEn = "int() converts a compatible value to an integer. float() converts it to a decimal number. str() converts a value to text. These conversions are useful because input() always returns text.",
        codeWalkthroughEn = "input() receives text. int() converts it to an integer. The program can then add 1 to the age.",
        exerciseEn = "Ask the user for two numbers, convert them to integers and display their sum.",
        correctionEn = """
number1 = int(input("First number: "))
number2 = int(input("Second number: "))

total = number1 + number2
print(total)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-010",
        title = "Comparer des valeurs",
        objective = "Comparer des nombres et comprendre les résultats booléens.",
        explanation = "Les opérateurs de comparaison permettent de vérifier une relation entre deux valeurs. == teste l'égalité, != teste la différence, > et < comparent la taille, tandis que >= et <= incluent l'égalité.",
        exampleCode = """
age = 20

print(age == 20)
print(age != 18)
print(age > 18)
print(age <= 25)
""".trimIndent(),
        codeWalkthrough = "Chaque comparaison retourne True ou False. Attention : = affecte une valeur, tandis que == compare deux valeurs.",
        exercise = "Crée deux nombres et affiche les résultats des comparaisons : égalité, différence, supérieur et inférieur.",
        correction = """
a = 12
b = 8

print(a == b)
print(a != b)
print(a > b)
print(a < b)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                "Quel opérateur teste si deux valeurs sont égales ?",
                listOf("=", "==", "!=", ">"),
                1,
                "== compare deux valeurs. Le signe = sert à affecter une valeur."
            )
        ),
        titleEn = "Comparing values",
        objectiveEn = "Compare values and understand Boolean results.",
        explanationEn = "Comparison operators test relationships between values. == tests equality, != tests inequality, > and < compare size, while >= and <= include equality.",
        codeWalkthroughEn = "Each comparison returns True or False. Remember: = assigns a value, while == compares two values.",
        exerciseEn = "Create two numbers and display the results of equality, inequality, greater-than and less-than comparisons.",
        correctionEn = """
a = 12
b = 8

print(a == b)
print(a != b)
print(a > b)
print(a < b)
""".trimIndent()
    )
)
