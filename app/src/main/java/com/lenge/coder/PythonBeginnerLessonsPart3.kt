package com.lenge.coder

fun pythonBeginnerLessonsPart3(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-021",
        title = "Découvrir les tuples",
        objective = "Comprendre comment stocker plusieurs valeurs dans un tuple.",
        explanation = "Un tuple est une collection ordonnée qui peut contenir plusieurs valeurs. Contrairement à une liste, un tuple ne peut pas être modifié après sa création. Il s'écrit généralement entre parenthèses.",
        exampleCode = """
coordonnees = (10, 20)
print(coordonnees)
print(coordonnees[0])
""".trimIndent(),
        codeWalkthrough = "Le tuple contient deux nombres. L'indice 0 permet de récupérer le premier élément, ici 10.",
        exercise = "Crée un tuple contenant trois villes et affiche la deuxième ville.",
        correction = """
villes = ("Lusaka", "Kinshasa", "Paris")
print(villes[1])
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Peut-on modifier directement un élément d'un tuple ?",
                answers = listOf("Oui, toujours", "Non", "Seulement avec append()", "Seulement avec remove()"),
                correctAnswerIndex = 1,
                explanation = "Les tuples sont immuables : leurs éléments ne peuvent pas être remplacés directement."
            )
        ),
        titleEn = "Discovering tuples",
        objectiveEn = "Understand how to store multiple values in a tuple.",
        explanationEn = "A tuple is an ordered collection that can contain multiple values. Unlike a list, it cannot be modified after creation.",
        codeWalkthroughEn = "The tuple contains two numbers. Index 0 retrieves the first item, which is 10.",
        exerciseEn = "Create a tuple containing three cities and display the second city.",
        correctionEn = """
cities = ("Lusaka", "Kinshasa", "Paris")
print(cities[1])
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-022",
        title = "Découvrir les ensembles set",
        objective = "Utiliser un ensemble pour stocker des valeurs uniques.",
        explanation = "Un set est une collection non ordonnée qui ne conserve pas les doublons. Il est utile pour éliminer les répétitions et effectuer des opérations mathématiques sur des groupes de valeurs.",
        exampleCode = """
nombres = {1, 2, 2, 3, 3, 4}
print(nombres)
""".trimIndent(),
        codeWalkthrough = "Les nombres 2 et 3 apparaissent deux fois dans le code, mais un ensemble ne conserve qu'une occurrence de chaque valeur.",
        exercise = "Crée un ensemble contenant 1, 2, 2, 3, 4, 4 et affiche-le.",
        correction = """
valeurs = {1, 2, 2, 3, 4, 4}
print(valeurs)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle propriété caractérise un set ?",
                answers = listOf("Il accepte les doublons", "Il conserve uniquement les valeurs uniques", "Il est toujours trié", "Il ne contient que du texte"),
                correctAnswerIndex = 1,
                explanation = "Un set ne conserve qu'une occurrence de chaque valeur."
            )
        ),
        titleEn = "Discovering sets",
        objectiveEn = "Use a set to store unique values.",
        explanationEn = "A set is an unordered collection that does not keep duplicates. It is useful for removing repeated values.",
        codeWalkthroughEn = "The values 2 and 3 appear twice in the code, but a set keeps only one occurrence of each.",
        exerciseEn = "Create a set containing 1, 2, 2, 3, 4, 4 and display it.",
        correctionEn = """
values = {1, 2, 2, 3, 4, 4}
print(values)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-023",
        title = "Créer des dictionnaires",
        objective = "Stocker des informations sous forme de clés et de valeurs.",
        explanation = "Un dictionnaire associe des clés à des valeurs. Chaque clé permet de retrouver une information. Les dictionnaires sont très utilisés pour représenter des profils, des produits et des données.",
        exampleCode = """
etudiant = {
    "nom": "Justin",
    "age": 20,
    "ville": "Lusaka"
}

print(etudiant)
""".trimIndent(),
        codeWalkthrough = "Le dictionnaire etudiant contient trois paires clé-valeur : nom, age et ville.",
        exercise = "Crée un dictionnaire produit avec les clés nom, prix et stock. Donne-lui des valeurs et affiche-le.",
        correction = """
produit = {
    "nom": "Ordinateur",
    "prix": 500,
    "stock": 10
}

print(produit)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle structure utilise des paires clé-valeur ?",
                answers = listOf("Tuple", "Dictionnaire", "Chaîne", "Entier"),
                correctAnswerIndex = 1,
                explanation = "Un dictionnaire associe chaque clé à une valeur."
            )
        ),
        titleEn = "Creating dictionaries",
        objectiveEn = "Store information using keys and values.",
        explanationEn = "A dictionary maps keys to values. Each key lets you retrieve a piece of information.",
        codeWalkthroughEn = "The student dictionary contains three key-value pairs: name, age and city.",
        exerciseEn = "Create a product dictionary with name, price and stock keys. Assign values and display it.",
        correctionEn = """
product = {
    "name": "Computer",
    "price": 500,
    "stock": 10
}

print(product)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-024",
        title = "Lire les valeurs d'un dictionnaire",
        objective = "Récupérer une valeur à partir de sa clé.",
        explanation = "On accède à une valeur avec dictionnaire[clé]. La méthode get() permet également de récupérer une valeur et de fournir un résultat de remplacement si la clé n'existe pas.",
        exampleCode = """
utilisateur = {
    "nom": "Justin",
    "pays": "RDC"
}

print(utilisateur["nom"])
print(utilisateur.get("pays"))
print(utilisateur.get("email", "Non renseigné"))
""".trimIndent(),
        codeWalkthrough = "Les deux premières instructions récupèrent des valeurs existantes. La troisième affiche Non renseigné parce que la clé email n'existe pas.",
        exercise = "Crée un dictionnaire voiture avec marque et couleur. Affiche la marque avec get().",
        correction = """
voiture = {
    "marque": "Toyota",
    "couleur": "Noir"
}

print(voiture.get("marque"))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle méthode permet de récupérer une valeur sans provoquer directement une erreur si la clé manque ?",
                answers = listOf("append()", "get()", "remove()", "sort()"),
                correctAnswerIndex = 1,
                explanation = "get() peut retourner une valeur par défaut lorsque la clé n'existe pas."
            )
        ),
        titleEn = "Reading dictionary values",
        objectiveEn = "Retrieve a value using its key.",
        explanationEn = "Use dictionary[key] to access a value. The get() method can provide a fallback when a key is missing.",
        codeWalkthroughEn = "The first two statements retrieve existing values. The last one displays Not provided because email is missing.",
        exerciseEn = "Create a car dictionary with brand and color. Display the brand using get().",
        correctionEn = """
car = {
    "brand": "Toyota",
    "color": "Black"
}

print(car.get("brand"))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-025",
        title = "Modifier un dictionnaire",
        objective = "Ajouter, modifier et supprimer des informations.",
        explanation = "On peut ajouter une clé en lui affectant une valeur, modifier une valeur existante ou supprimer une entrée avec pop() ou del.",
        exampleCode = """
compte = {
    "nom": "Justin",
    "solde": 100
}

compte["solde"] = 150
compte["devise"] = "USD"
compte.pop("nom")

print(compte)
""".trimIndent(),
        codeWalkthrough = "Le solde passe de 100 à 150. Une nouvelle clé devise est ajoutée. Ensuite, pop() retire la clé nom.",
        exercise = "Crée un dictionnaire étudiant. Modifie sa note, ajoute une clé matière et affiche le résultat.",
        correction = """
etudiant = {
    "nom": "Alex",
    "note": 12
}

etudiant["note"] = 17
etudiant["matiere"] = "Python"

print(etudiant)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Comment modifier la valeur associée à la clé age ?",
                answers = listOf("personne[age] = 21", "personne.age(21)", "change(age, 21)", "personne.add(age)"),
                correctAnswerIndex = 0,
                explanation = "L'affectation personne[\"age\"] = 21 remplace la valeur associée à la clé age."
            )
        ),
        titleEn = "Modifying dictionaries",
        objectiveEn = "Add, update and delete information.",
        explanationEn = "Assigning a value to a key adds it or updates it. pop() and del can remove entries.",
        codeWalkthroughEn = "The balance changes from 100 to 150. A currency key is added, then pop() removes the name key.",
        exerciseEn = "Create a student dictionary. Update the grade, add a subject key and display the result.",
        correctionEn = """
student = {
    "name": "Alex",
    "grade": 12
}

student["grade"] = 17
student["subject"] = "Python"

print(student)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-026",
        title = "Créer une fonction",
        objective = "Organiser du code réutilisable avec def.",
        explanation = "Une fonction est un bloc de code réutilisable. On la définit avec def, suivi de son nom et de parenthèses. Son contenu est indenté.",
        exampleCode = """
def saluer():
    print("Bienvenue dans LENGE CODER")

saluer()
saluer()
""".trimIndent(),
        codeWalkthrough = "def saluer() définit la fonction. Chaque appel saluer() exécute son contenu. La fonction peut être appelée plusieurs fois.",
        exercise = "Crée une fonction afficher_message qui affiche « Je progresse en Python ». Appelle-la deux fois.",
        correction = """
def afficher_message():
    print("Je progresse en Python")

afficher_message()
afficher_message()
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel mot-clé permet de définir une fonction en Python ?",
                answers = listOf("function", "def", "class", "return"),
                correctAnswerIndex = 1,
                explanation = "Le mot-clé def sert à définir une fonction en Python."
            )
        ),
        titleEn = "Creating a function",
        objectiveEn = "Organize reusable code using def.",
        explanationEn = "A function is a reusable block of code. Define it with def, followed by its name and parentheses.",
        codeWalkthroughEn = "def saluer() defines the function. Each call executes its body, so it can be called more than once.",
        exerciseEn = "Create a function display_message that prints 'I am improving in Python'. Call it twice.",
        correctionEn = """
def display_message():
    print("I am improving in Python")

display_message()
display_message()
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-027",
        title = "Les paramètres et les arguments",
        objective = "Transmettre des informations à une fonction.",
        explanation = "Un paramètre est une variable déclarée dans la définition d'une fonction. Un argument est la valeur transmise lors de l'appel de cette fonction.",
        exampleCode = """
def saluer(nom):
    print("Bonjour", nom)

saluer("Justin")
saluer("Alex")
""".trimIndent(),
        codeWalkthrough = "nom est le paramètre. Justin et Alex sont les arguments transmis lors des deux appels.",
        exercise = "Crée une fonction additionner qui reçoit deux nombres et affiche leur somme.",
        correction = """
def additionner(a, b):
    print(a + b)

additionner(8, 5)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Dans def saluer(nom), que représente nom ?",
                answers = listOf("Un argument", "Un paramètre", "Un module", "Une boucle"),
                correctAnswerIndex = 1,
                explanation = "nom est un paramètre défini dans la déclaration de la fonction."
            )
        ),
        titleEn = "Parameters and arguments",
        objectiveEn = "Pass information into a function.",
        explanationEn = "A parameter is declared in a function definition. An argument is the actual value passed during a call.",
        codeWalkthroughEn = "name is the parameter. Justin and Alex are the arguments passed to the two calls.",
        exerciseEn = "Create an add function that receives two numbers and displays their sum.",
        correctionEn = """
def add(a, b):
    print(a + b)

add(8, 5)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-028",
        title = "Retourner une valeur avec return",
        objective = "Renvoyer un résultat depuis une fonction.",
        explanation = "return termine l'exécution d'une fonction et renvoie une valeur au code qui l'a appelée. Cette valeur peut être stockée dans une variable ou utilisée dans une expression.",
        exampleCode = """
def multiplier(a, b):
    return a * b

resultat = multiplier(4, 5)
print(resultat)
""".trimIndent(),
        codeWalkthrough = "La fonction calcule 4 multiplié par 5 et retourne 20. Le résultat est ensuite stocké dans resultat.",
        exercise = "Crée une fonction carre qui reçoit un nombre et retourne son carré. Affiche le résultat pour 6.",
        correction = """
def carre(nombre):
    return nombre * nombre

resultat = carre(6)
print(resultat)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que fait return dans une fonction ?",
                answers = listOf("Répète le code", "Retourne une valeur", "Crée une liste", "Importe un module"),
                correctAnswerIndex = 1,
                explanation = "return renvoie une valeur et termine l'exécution de la fonction."
            )
        ),
        titleEn = "Returning a value with return",
        objectiveEn = "Return a result from a function.",
        explanationEn = "return ends a function and sends a value back to the calling code.",
        codeWalkthroughEn = "The function calculates 4 multiplied by 5 and returns 20. The result is stored in result.",
        exerciseEn = "Create a square function that receives a number and returns its square. Display the result for 6.",
        correctionEn = """
def square(number):
    return number * number

result = square(6)
print(result)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-029",
        title = "Les paramètres par défaut",
        objective = "Définir une valeur utilisée lorsqu'un argument est omis.",
        explanation = "Un paramètre peut recevoir une valeur par défaut dans la définition d'une fonction. Si aucun argument n'est fourni pour ce paramètre, Python utilise cette valeur.",
        exampleCode = """
def saluer(nom, message="Bonjour"):
    print(message, nom)

saluer("Justin")
saluer("Alex", "Bienvenue")
""".trimIndent(),
        codeWalkthrough = "Le premier appel utilise le message par défaut Bonjour. Le deuxième transmet Bienvenue et remplace cette valeur.",
        exercise = "Crée une fonction presenter qui reçoit un nom et un pays. Donne à pays la valeur par défaut « Zambie ».",
        correction = """
def presenter(nom, pays="Zambie"):
    print(nom, "habite en", pays)

presenter("Justin")
presenter("Alex", "France")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quand Python utilise-t-il un paramètre par défaut ?",
                answers = listOf("Quand l'argument correspondant est omis", "À chaque boucle", "Quand une liste est vide", "Uniquement dans les classes"),
                correctAnswerIndex = 0,
                explanation = "La valeur par défaut est utilisée lorsqu'aucune autre valeur n'est fournie."
            )
        ),
        titleEn = "Default parameters",
        objectiveEn = "Define a value used when an argument is omitted.",
        explanationEn = "A parameter can have a default value. Python uses it when the caller does not provide an argument for that parameter.",
        codeWalkthroughEn = "The first call uses the default greeting. The second call supplies Welcome and overrides it.",
        exerciseEn = "Create a present function with name and country parameters. Give country the default value 'Zambia'.",
        correctionEn = """
def present(name, country="Zambia"):
    print(name, "lives in", country)

present("Justin")
present("Alex", "France")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-030",
        title = "La portée des variables",
        objective = "Comprendre la différence entre variables locales et globales.",
        explanation = "Une variable locale est créée dans une fonction et est normalement accessible uniquement dans cette fonction. Une variable globale est définie en dehors des fonctions et peut être lue depuis leur intérieur.",
        exampleCode = """
nom = "Justin"

def afficher_nom():
    message = "Bonjour " + nom
    print(message)

afficher_nom()
""".trimIndent(),
        codeWalkthrough = "nom est globale car elle est déclarée en dehors de la fonction. message est locale car elle est créée dans afficher_nom().",
        exercise = "Crée une variable globale ville. Écris une fonction qui affiche cette ville avec un message.",
        correction = """
ville = "Lusaka"

def afficher_ville():
    print("Ma ville est", ville)

afficher_ville()
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Où une variable locale est-elle généralement accessible ?",
                answers = listOf("Partout dans le programme", "Uniquement dans sa fonction", "Uniquement dans les fichiers JSON", "Dans tous les modules automatiquement"),
                correctAnswerIndex = 1,
                explanation = "Une variable locale appartient à la portée de la fonction où elle est définie."
            )
        ),
        titleEn = "Variable scope",
        objectiveEn = "Understand the difference between local and global variables.",
        explanationEn = "A local variable is created inside a function and is normally accessible only there. A global variable is defined outside functions.",
        codeWalkthroughEn = "name is global because it is defined outside the function. message is local because it is created inside display_name().",
        exerciseEn = "Create a global city variable. Write a function that displays the city in a message.",
        correctionEn = """
city = "Lusaka"

def display_city():
    print("My city is", city)

display_city()
""".trimIndent()
    )
)
