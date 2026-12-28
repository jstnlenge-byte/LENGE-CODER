package com.lenge.coder

fun pythonBeginnerLessonsPart5(): List<LearningLesson> = listOf(

    LearningLesson(
        id = "python-b-041",
        title = "Gérer les erreurs avec try et except",
        objective = "Éviter qu'une erreur connue arrête brutalement un programme.",
        explanation = "try contient le code susceptible de provoquer une erreur. except permet de gérer une exception précise. Il est préférable de traiter le type d'erreur attendu plutôt que de capturer toutes les erreurs sans distinction.",
        exampleCode = """
try:
    age = int(input("Quel âge as-tu ? "))
    print("Ton âge est", age)
except ValueError:
    print("Entre un nombre entier valide.")
""".trimIndent(),
        codeWalkthrough = "Python essaie de convertir la saisie en entier. Si l'utilisateur entre du texte incompatible, ValueError est interceptée et le message d'aide s'affiche.",
        exercise = "Demande deux nombres à l'utilisateur et affiche leur division. Gère le cas où le deuxième nombre vaut zéro avec ZeroDivisionError.",
        correction = """
try:
    a = float(input("Premier nombre : "))
    b = float(input("Deuxième nombre : "))
    print(a / b)
except ZeroDivisionError:
    print("La division par zéro est impossible.")
except ValueError:
    print("Entre des nombres valides.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel bloc permet de traiter une exception ?",
                answers = listOf("if", "except", "for", "return"),
                correctAnswerIndex = 1,
                explanation = "except permet d'intercepter et de gérer une exception."
            )
        ),
        titleEn = "Handling errors with try and except",
        objectiveEn = "Prevent a known error from abruptly stopping a program.",
        explanationEn = "try contains code that may fail. except handles a specific exception. Handle expected errors instead of hiding every possible error.",
        codeWalkthroughEn = "Python attempts to convert the input into an integer. If the text is invalid, ValueError is caught.",
        exerciseEn = "Ask for two numbers and display their division. Handle the case where the second number is zero using ZeroDivisionError.",
        correctionEn = """
try:
    a = float(input("First number: "))
    b = float(input("Second number: "))
    print(a / b)
except ZeroDivisionError:
    print("Division by zero is impossible.")
except ValueError:
    print("Enter valid numbers.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-042",
        title = "Comprendre finally",
        objective = "Exécuter un bloc de nettoyage même lorsqu'une erreur se produit.",
        explanation = "finally est un bloc associé à try et except. Il s'exécute normalement à la fin, qu'une exception ait été déclenchée ou non. Il est utile pour libérer des ressources ou afficher un message de fin.",
        exampleCode = """
try:
    nombre = int("25")
    print(nombre)
except ValueError:
    print("Conversion impossible")
finally:
    print("Fin du traitement")
""".trimIndent(),
        codeWalkthrough = "La conversion réussit et affiche 25. Ensuite finally affiche toujours le message de fin.",
        exercise = "Essaie de convertir le texte 'bonjour' en entier. Gère ValueError et affiche toujours 'Programme terminé' dans finally.",
        correction = """
try:
    nombre = int("bonjour")
    print(nombre)
except ValueError:
    print("Conversion impossible")
finally:
    print("Programme terminé")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quand le bloc finally est-il normalement exécuté ?",
                answers = listOf("Uniquement si tout réussit", "Uniquement en cas d'erreur", "À la fin du traitement try", "Avant try"),
                correctAnswerIndex = 2,
                explanation = "finally sert à exécuter du code final, qu'une exception se soit produite ou non."
            )
        ),
        titleEn = "Understanding finally",
        objectiveEn = "Run cleanup code even when an error occurs.",
        explanationEn = "finally is associated with try and except. It normally runs at the end whether an exception occurred or not.",
        codeWalkthroughEn = "The conversion succeeds and prints 25. The finally block then prints the final message.",
        exerciseEn = "Try converting 'hello' into an integer. Handle ValueError and always print 'Program finished' in finally.",
        correctionEn = """
try:
    number = int("hello")
    print(number)
except ValueError:
    print("Conversion failed")
finally:
    print("Program finished")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-043",
        title = "Déclencher une erreur avec raise",
        objective = "Signaler volontairement une situation invalide.",
        explanation = "raise permet de déclencher une exception. On l'utilise pour refuser une donnée invalide ou signaler qu'une règle du programme n'est pas respectée.",
        exampleCode = """
age = -3

if age < 0:
    raise ValueError("L'âge ne peut pas être négatif.")
""".trimIndent(),
        codeWalkthrough = "La condition est vraie parce que -3 est inférieur à zéro. Python déclenche donc ValueError avec le message fourni.",
        exercise = "Crée une fonction verifier_note(note). Déclenche ValueError si la note est inférieure à 0 ou supérieure à 20.",
        correction = """
def verifier_note(note):
    if note < 0 or note > 20:
        raise ValueError("La note doit être comprise entre 0 et 20.")
    return note

print(verifier_note(15))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "À quoi sert raise ?",
                answers = listOf("À créer une boucle", "À déclencher une exception", "À trier une liste", "À importer un module"),
                correctAnswerIndex = 1,
                explanation = "raise déclenche volontairement une exception."
            )
        ),
        titleEn = "Raising errors with raise",
        objectiveEn = "Report an invalid situation deliberately.",
        explanationEn = "raise triggers an exception. It is useful for rejecting invalid data or reporting a violated program rule.",
        codeWalkthroughEn = "The condition is true because -3 is below zero. Python raises ValueError with the provided message.",
        exerciseEn = "Create a check_grade function. Raise ValueError if the grade is below 0 or above 20.",
        correctionEn = """
def check_grade(grade):
    if grade < 0 or grade > 20:
        raise ValueError("The grade must be between 0 and 20.")
    return grade

print(check_grade(15))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-044",
        title = "Vérifier un type avec isinstance()",
        objective = "Tester si une valeur appartient à un type de données.",
        explanation = "isinstance(valeur, type) retourne True lorsque la valeur est une instance du type indiqué. Cette fonction peut éviter certaines opérations incompatibles.",
        exampleCode = """
age = 20
nom = "Justin"

print(isinstance(age, int))
print(isinstance(nom, str))
print(isinstance(age, str))
""".trimIndent(),
        codeWalkthrough = "age est un entier, donc le premier résultat est True. nom est une chaîne, donc le deuxième est True. age n'est pas une chaîne, donc le dernier est False.",
        exercise = "Crée une variable prix contenant 19.99. Vérifie si elle est de type float puis affiche un message.",
        correction = """
prix = 19.99

if isinstance(prix, float):
    print("Le prix est un nombre décimal.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que retourne isinstance() ?",
                answers = listOf("Toujours un texte", "Un booléen", "Une liste", "Un fichier"),
                correctAnswerIndex = 1,
                explanation = "isinstance() retourne True ou False selon le type de la valeur."
            )
        ),
        titleEn = "Checking types with isinstance()",
        objectiveEn = "Check whether a value belongs to a data type.",
        explanationEn = "isinstance(value, type) returns True when the value is an instance of the specified type.",
        codeWalkthroughEn = "age is an integer, so the first result is True. name is a string, so the second is True. age is not a string.",
        exerciseEn = "Create a price variable containing 19.99. Check whether it is a float and display a message.",
        correctionEn = """
price = 19.99

if isinstance(price, float):
    print("The price is a decimal number.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-045",
        title = "Lire les saisies de l'utilisateur",
        objective = "Construire un programme interactif avec input().",
        explanation = "input() affiche une question et attend une saisie. La valeur retournée est toujours une chaîne de caractères. Pour effectuer des calculs, il faut convertir cette valeur en int ou float.",
        exampleCode = """
nom = input("Ton nom : ")
age = int(input("Ton âge : "))

print(f"Bonjour {nom}, tu as {age} ans.")
""".trimIndent(),
        codeWalkthrough = "Le programme demande un nom et un âge. Le nom reste du texte. L'âge est converti en entier avant d'être affiché.",
        exercise = "Demande à l'utilisateur son prénom et sa ville. Affiche une phrase contenant les deux réponses.",
        correction = """
prenom = input("Ton prénom : ")
ville = input("Ta ville : ")

print(f"Bonjour {prenom}, tu habites à {ville}.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel type de valeur input() retourne-t-il ?",
                answers = listOf("Toujours int", "Toujours float", "Une chaîne de caractères", "Toujours bool"),
                correctAnswerIndex = 2,
                explanation = "input() retourne une chaîne. Une conversion est nécessaire pour obtenir un nombre."
            )
        ),
        titleEn = "Reading user input",
        objectiveEn = "Build an interactive program using input().",
        explanationEn = "input() displays a prompt and waits for input. Its result is always a string. Convert it to int or float for calculations.",
        codeWalkthroughEn = "The program asks for a name and age. The name remains text, while age is converted to an integer.",
        exerciseEn = "Ask the user for a first name and a city. Display a sentence containing both answers.",
        correctionEn = """
first_name = input("First name: ")
city = input("City: ")

print(f"Hello {first_name}, you live in {city}.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-046",
        title = "Valider une saisie utilisateur",
        objective = "Contrôler les données avant de les utiliser.",
        explanation = "Valider une saisie consiste à vérifier qu'elle respecte les règles attendues. On peut utiliser strip() pour éliminer les espaces, if pour vérifier une valeur et try/except pour contrôler les conversions.",
        exampleCode = """
nom = input("Ton nom : ").strip()

if nom:
    print(f"Bienvenue {nom}")
else:
    print("Le nom est obligatoire.")
""".trimIndent(),
        codeWalkthrough = "strip() retire les espaces au début et à la fin. Une chaîne vide est considérée comme False, donc le programme refuse un nom vide.",
        exercise = "Demande un âge. Vérifie que la conversion en entier réussit et que l'âge est positif. Affiche un message adapté.",
        correction = """
try:
    age = int(input("Ton âge : "))

    if age > 0:
        print("Âge accepté.")
    else:
        print("L'âge doit être positif.")
except ValueError:
    print("Entre un nombre entier valide.")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Pourquoi valider les données saisies ?",
                answers = listOf("Pour décorer le code", "Pour vérifier qu'elles respectent les règles", "Pour ralentir le programme", "Pour supprimer les fonctions"),
                correctAnswerIndex = 1,
                explanation = "La validation évite d'utiliser des données vides ou incorrectes."
            )
        ),
        titleEn = "Validating user input",
        objectiveEn = "Check data before using it.",
        explanationEn = "Input validation checks whether data follows expected rules. Use strip(), conditions and try/except where appropriate.",
        codeWalkthroughEn = "strip() removes surrounding spaces. An empty string is false, so the program rejects a blank name.",
        exerciseEn = "Ask for an age. Check that conversion to an integer succeeds and that the age is positive.",
        correctionEn = """
try:
    age = int(input("Your age: "))

    if age > 0:
        print("Age accepted.")
    else:
        print("Age must be positive.")
except ValueError:
    print("Enter a valid integer.")
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-047",
        title = "Les compréhensions de listes",
        objective = "Créer une liste à partir d'une autre séquence de manière concise.",
        explanation = "Une compréhension de liste permet de construire une nouvelle liste avec une expression et une boucle for. On peut ajouter une condition pour filtrer les éléments.",
        exampleCode = """
nombres = [1, 2, 3, 4, 5, 6]

carres = [n * n for n in nombres]
pairs = [n for n in nombres if n % 2 == 0]

print(carres)
print(pairs)
""".trimIndent(),
        codeWalkthrough = "La première compréhension calcule le carré de chaque nombre. La deuxième conserve uniquement les nombres dont le reste de division par 2 est zéro.",
        exercise = "À partir de la liste [1, 2, 3, 4, 5], crée une nouvelle liste contenant uniquement les nombres supérieurs à 2.",
        correction = """
nombres = [1, 2, 3, 4, 5]
grands = [n for n in nombres if n > 2]

print(grands)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quel est l'avantage d'une compréhension de liste ?",
                answers = listOf("Elle remplace Python", "Elle crée une liste de façon concise", "Elle crée toujours un dictionnaire", "Elle arrête les boucles"),
                correctAnswerIndex = 1,
                explanation = "Une compréhension de liste permet de créer une liste avec une expression et une boucle."
            )
        ),
        titleEn = "List comprehensions",
        objectiveEn = "Build a list from another sequence concisely.",
        explanationEn = "A list comprehension creates a new list using an expression and a for loop. It can include a condition to filter items.",
        codeWalkthroughEn = "The first comprehension calculates every square. The second keeps only numbers divisible by 2.",
        exerciseEn = "From [1, 2, 3, 4, 5], create a new list containing only numbers greater than 2.",
        correctionEn = """
numbers = [1, 2, 3, 4, 5]
large_numbers = [n for n in numbers if n > 2]

print(large_numbers)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-048",
        title = "Trier une liste avec sort() et sorted()",
        objective = "Classer les éléments d'une liste dans un ordre précis.",
        explanation = "sort() trie directement la liste originale. sorted() retourne une nouvelle liste triée sans modifier la séquence d'origine. Le paramètre reverse=True permet un ordre décroissant.",
        exampleCode = """
notes = [14, 8, 19, 12]

croissant = sorted(notes)
notes.sort(reverse=True)

print(croissant)
print(notes)
""".trimIndent(),
        codeWalkthrough = "sorted(notes) crée une nouvelle liste en ordre croissant. sort(reverse=True) modifie ensuite notes pour la classer en ordre décroissant.",
        exercise = "Trie la liste [9, 2, 7, 1, 5] en ordre croissant avec sorted(), puis affiche le résultat.",
        correction = """
nombres = [9, 2, 7, 1, 5]

resultat = sorted(nombres)

print(resultat)
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle différence principale existe entre sort() et sorted() ?",
                answers = listOf("Aucune différence", "sort() modifie la liste, sorted() crée une nouvelle liste", "sorted() supprime les nombres", "sort() retourne toujours un dictionnaire"),
                correctAnswerIndex = 1,
                explanation = "sort() trie la liste sur place alors que sorted() retourne une nouvelle liste triée."
            )
        ),
        titleEn = "Sorting lists with sort() and sorted()",
        objectiveEn = "Arrange list elements in a specific order.",
        explanationEn = "sort() changes the original list. sorted() returns a new sorted list. reverse=True sorts in descending order.",
        codeWalkthroughEn = "sorted(notes) creates a new ascending list. sort(reverse=True) then changes notes into descending order.",
        exerciseEn = "Sort [9, 2, 7, 1, 5] in ascending order using sorted() and display the result.",
        correctionEn = """
numbers = [9, 2, 7, 1, 5]

result = sorted(numbers)

print(result)
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-049",
        title = "Calculer min(), max() et sum()",
        objective = "Obtenir rapidement le minimum, le maximum et la somme d'une collection de nombres.",
        explanation = "min() retourne la plus petite valeur. max() retourne la plus grande. sum() additionne les éléments numériques d'une séquence.",
        exampleCode = """
notes = [12, 15, 9, 18, 16]

print("Minimum :", min(notes))
print("Maximum :", max(notes))
print("Total :", sum(notes))
print("Moyenne :", sum(notes) / len(notes))
""".trimIndent(),
        codeWalkthrough = "min(notes) retourne 9, max(notes) retourne 18 et sum(notes) retourne 70. La moyenne est calculée en divisant le total par le nombre de notes.",
        exercise = "Avec la liste [5, 10, 15, 20], affiche le minimum, le maximum, le total et la moyenne.",
        correction = """
nombres = [5, 10, 15, 20]

print(min(nombres))
print(max(nombres))
print(sum(nombres))
print(sum(nombres) / len(nombres))
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Quelle fonction calcule la somme des nombres d'une liste ?",
                answers = listOf("max()", "min()", "sum()", "len()"),
                correctAnswerIndex = 2,
                explanation = "sum() additionne les éléments numériques d'une séquence."
            )
        ),
        titleEn = "Calculating min(), max() and sum()",
        objectiveEn = "Quickly find the minimum, maximum and total of a numeric collection.",
        explanationEn = "min() returns the smallest value. max() returns the largest. sum() adds numeric elements.",
        codeWalkthroughEn = "min(notes) returns 9, max(notes) returns 18 and sum(notes) returns 70. The average is the total divided by the count.",
        exerciseEn = "Using [5, 10, 15, 20], display the minimum, maximum, total and average.",
        correctionEn = """
numbers = [5, 10, 15, 20]

print(min(numbers))
print(max(numbers))
print(sum(numbers))
print(sum(numbers) / len(numbers))
""".trimIndent()
    ),

    LearningLesson(
        id = "python-b-050",
        title = "Associer des listes avec zip()",
        objective = "Parcourir plusieurs séquences en associant leurs éléments.",
        explanation = "zip() associe les éléments qui occupent la même position dans plusieurs séquences. On l'utilise souvent pour parcourir simultanément des listes de noms et de valeurs.",
        exampleCode = """
noms = ["Justin", "Alex", "Marie"]
notes = [18, 15, 17]

for nom, note in zip(noms, notes):
    print(f"{nom} a obtenu {note}/20")
""".trimIndent(),
        codeWalkthrough = "zip() associe Justin avec 18, Alex avec 15 et Marie avec 17. La boucle reçoit chaque paire dans deux variables.",
        exercise = "Crée deux listes : produits avec trois noms et prix avec trois valeurs. Utilise zip() pour afficher chaque produit et son prix.",
        correction = """
produits = ["Clavier", "Souris", "Écran"]
prix = [25, 10, 120]

for produit, montant in zip(produits, prix):
    print(f"{produit} : {montant} dollars")
""".trimIndent(),
        quiz = listOf(
            QuizQuestion(
                question = "Que fait zip() avec deux listes ?",
                answers = listOf("Il les additionne", "Il associe les éléments de mêmes positions", "Il supprime les doublons", "Il trie les listes"),
                correctAnswerIndex = 1,
                explanation = "zip() regroupe les éléments correspondants de plusieurs séquences."
            )
        ),
        titleEn = "Pairing lists with zip()",
        objectiveEn = "Iterate through multiple sequences by pairing their elements.",
        explanationEn = "zip() pairs elements at the same position in multiple sequences. It is useful for processing names and values together.",
        codeWalkthroughEn = "zip() pairs Justin with 18, Alex with 15 and Marie with 17. The loop receives each pair in two variables.",
        exerciseEn = "Create two lists: products with three names and prices with three values. Use zip() to display each product and its price.",
        correctionEn = """
products = ["Keyboard", "Mouse", "Monitor"]
prices = [25, 10, 120]

for product, amount in zip(products, prices):
    print(f"{product}: {amount} dollars")
""".trimIndent()
    )
)
