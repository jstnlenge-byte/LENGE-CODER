package com.lenge.coder

fun intermediateLesson(
    id: String,
    title: String,
    titleEn: String,
    objective: String,
    objectiveEn: String,
    explanation: String,
    explanationEn: String,
    code: String,
    walkthrough: String,
    walkthroughEn: String,
    exercise: String,
    exerciseEn: String,
    correction: String,
    correctionEn: String,
    question: String,
    answers: List<String>,
    correct: Int,
    quizExplanation: String,
    questionEn: String,
    answersEn: List<String>,
    quizExplanationEn: String
) = LearningLesson(
    id = id,
    title = title,
    titleEn = titleEn,
    objective = objective,
    objectiveEn = objectiveEn,
    explanation = explanation,
    explanationEn = explanationEn,
    exampleCode = code.trimIndent(),
    codeWalkthrough = walkthrough,
    codeWalkthroughEn = walkthroughEn,
    exercise = exercise,
    exerciseEn = exerciseEn,
    correction = correction.trimIndent(),
    correctionEn = correctionEn.trimIndent(),
    quiz = listOf(
        QuizQuestion(
            question = question,
            answers = answers,
            correctAnswerIndex = correct,
            explanation = quizExplanation,
            questionEn = questionEn,
            answersEn = answersEn,
            explanationEn = quizExplanationEn
        )
    )
)


// Surcharge compatible avec les leçons intermédiaires courtes.
fun intermediateLesson(
    id: String,
    title: String,
    objective: String,
    explanation: String,
    code: String,
    walkthrough: String,
    exercise: String,
    correction: String,
    question: String,
    answers: List<String>,
    correct: Int,
    quizExplanation: String
) = LearningLesson(
    id = id,
    title = title,
    titleEn = title,
    objective = objective,
    objectiveEn = objective,
    explanation = explanation,
    explanationEn = explanation,
    exampleCode = code.trimIndent(),
    codeWalkthrough = walkthrough,
    codeWalkthroughEn = walkthrough,
    exercise = exercise,
    exerciseEn = exercise,
    correction = correction.trimIndent(),
    correctionEn = correction.trimIndent(),
    quiz = listOf(
        QuizQuestion(
            question = question,
            answers = answers,
            correctAnswerIndex = correct,
            explanation = quizExplanation,
            questionEn = question,
            answersEn = answers,
            explanationEn = quizExplanation
        )
    )
)

fun pythonIntermediateLessonsPart1(): List<LearningLesson> = listOf(

    intermediateLesson(
        "python-i-001", "Les paramètres *args", "The *args parameters",
        "Accepter un nombre variable d'arguments.", "Accept a variable number of arguments.",
        "*args permet à une fonction de recevoir plusieurs arguments positionnels. Les valeurs sont regroupées dans un tuple.",
        "*args allows a function to receive multiple positional arguments. Values are collected in a tuple.",
        """
        def addition(*nombres):
            return sum(nombres)

        print(addition(2, 4, 6))
        print(addition(1, 3, 5, 7))
        """,
        "addition reçoit plusieurs nombres dans un tuple puis sum() calcule leur somme.",
        "addition receives several numbers in a tuple and sum() calculates their total.",
        "Crée une fonction moyenne(*notes) qui retourne la moyenne de ses arguments.",
        "Create a moyenne(*grades) function that returns the average of its arguments.",
        """
        def moyenne(*notes):
            return sum(notes) / len(notes)

        print(moyenne(12, 15, 18))
        """,
        """
        def average(*grades):
            return sum(grades) / len(grades)

        print(average(12, 15, 18))
        """,
        "Que contient le paramètre *args ?", listOf("Un dictionnaire", "Un tuple", "Une chaîne", "Un fichier"), 1,
        "*args regroupe les arguments positionnels dans un tuple.",
        "What does *args contain?", listOf("A dictionary", "A tuple", "A string", "A file"),
        "*args collects positional arguments in a tuple."
    ),

    intermediateLesson(
        "python-i-002", "Les paramètres **kwargs", "The **kwargs parameters",
        "Recevoir des arguments nommés variables.", "Receive variable keyword arguments.",
        "**kwargs regroupe les arguments nommés dans un dictionnaire. Chaque argument possède une clé et une valeur.",
        "**kwargs collects keyword arguments in a dictionary. Each argument has a key and a value.",
        """
        def afficher_profil(**infos):
            for cle, valeur in infos.items():
                print(cle, ":", valeur)

        afficher_profil(nom="Amina", age=22, ville="Lusaka")
        """,
        "infos est un dictionnaire. items() permet de parcourir ses clés et ses valeurs.",
        "infos is a dictionary. items() lets us loop through its keys and values.",
        "Crée une fonction qui accepte un nom, un métier et un pays avec **kwargs.",
        "Create a function that accepts a name, profession and country using **kwargs.",
        """
        def profil(**infos):
            for cle, valeur in infos.items():
                print(cle, valeur)

        profil(nom="Justin", metier="Developpeur", pays="Zambie")
        """,
        """
        def profile(**info):
            for key, value in info.items():
                print(key, value)

        profile(name="Justin", profession="Developer", country="Zambia")
        """,
        "Quel type de données représente **kwargs ?", listOf("Liste", "Tuple", "Dictionnaire", "Entier"), 2,
        "**kwargs crée un dictionnaire d'arguments nommés.",
        "Which data type represents **kwargs?", listOf("List", "Tuple", "Dictionary", "Integer"),
        "**kwargs creates a dictionary of keyword arguments."
    ),

    intermediateLesson(
        "python-i-003", "Déballage des arguments", "Argument unpacking",
        "Décomposer une collection en arguments.", "Expand a collection into arguments.",
        "L'opérateur * décompose une liste ou un tuple lorsqu'on appelle une fonction. ** décompose un dictionnaire en arguments nommés.",
        "The * operator expands a list or tuple when calling a function. ** expands a dictionary into keyword arguments.",
        """
        def presenter(nom, age):
            print(nom, age)

        donnees = ["Amina", 21]
        presenter(*donnees)

        profil = {"nom": "Paul", "age": 25}
        presenter(**profil)
        """,
        "*donnees fournit deux arguments positionnels. **profil fournit les arguments nommés.",
        "*donnees supplies positional arguments. **profil supplies named arguments.",
        "Décompose une liste contenant 10, 20 et 30 dans une fonction qui affiche trois nombres.",
        "Unpack a list containing 10, 20 and 30 into a function that displays three numbers.",
        """
        def afficher(a, b, c):
            print(a, b, c)

        valeurs = [10, 20, 30]
        afficher(*valeurs)
        """,
        """
        def display(a, b, c):
            print(a, b, c)

        values = [10, 20, 30]
        display(*values)
        """,
        "Quel opérateur décompose une liste en arguments ?", listOf("**", "*", "//", "%"), 1,
        "L'opérateur * décompose une séquence en arguments positionnels.",
        "Which operator expands a list into arguments?", listOf("**", "*", "//", "%"),
        "The * operator expands a sequence into positional arguments."
    ),

    intermediateLesson(
        "python-i-004", "Les fonctions récursives", "Recursive functions",
        "Créer une fonction qui s'appelle elle-même.", "Create a function that calls itself.",
        "Une fonction récursive s'appelle elle-même. Elle doit posséder une condition d'arrêt pour éviter une récursion infinie.",
        "A recursive function calls itself. It needs a base case to prevent infinite recursion.",
        """
        def factorielle(n):
            if n <= 1:
                return 1
            return n * factorielle(n - 1)

        print(factorielle(5))
        """,
        "La fonction réduit n jusqu'à 1. À chaque étape, les résultats sont multipliés.",
        "The function reduces n until it reaches 1. The results are multiplied at each step.",
        "Écris une fonction récursive qui calcule la somme des entiers de 1 à n.",
        "Write a recursive function that calculates the sum of integers from 1 to n.",
        """
        def somme(n):
            if n <= 0:
                return 0
            return n + somme(n - 1)

        print(somme(5))
        """,
        """
        def total(n):
            if n <= 0:
                return 0
            return n + total(n - 1)

        print(total(5))
        """,
        "Pourquoi une fonction récursive a-t-elle besoin d'une condition d'arrêt ?",
        listOf("Pour afficher du texte", "Pour arrêter les appels", "Pour importer un module", "Pour créer une liste"), 1,
        "La condition d'arrêt empêche les appels récursifs de continuer indéfiniment.",
        "Why does a recursive function need a base case?",
        listOf("To display text", "To stop recursive calls", "To import a module", "To create a list"),
        "The base case prevents recursive calls from continuing forever."
    ),

    intermediateLesson(
        "python-i-005", "Les fonctions comme valeurs", "Functions as values",
        "Stocker une fonction dans une variable.", "Store a function in a variable.",
        "En Python, une fonction est un objet. Tu peux l'affecter à une variable et l'appeler avec cette variable.",
        "In Python, a function is an object. You can assign it to a variable and call it through that variable.",
        """
        def saluer(nom):
            return "Bonjour " + nom

        message = saluer
        print(message("Amina"))
        """,
        "message référence la fonction saluer. Les parenthèses permettent ensuite de l'exécuter.",
        "message references the saluer function. Parentheses then execute it.",
        "Crée une fonction qui multiplie un nombre par 3, puis stocke-la dans une variable.",
        "Create a function that multiplies a number by 3, then store it in a variable.",
        """
        def triple(n):
            return n * 3

        operation = triple
        print(operation(7))
        """,
        """
        def triple(number):
            return number * 3

        operation = triple
        print(operation(7))
        """,
        "Peut-on stocker une fonction dans une variable ?", listOf("Non", "Oui", "Seulement avec import", "Seulement dans une classe"), 1,
        "Les fonctions Python sont des objets et peuvent être stockées dans des variables.",
        "Can a function be stored in a variable?", listOf("No", "Yes", "Only with import", "Only inside a class"),
        "Python functions are objects and can be stored in variables."
    ),

    intermediateLesson(
        "python-i-006", "Les fonctions de rappel", "Callback functions",
        "Passer une fonction à une autre fonction.", "Pass a function to another function.",
        "Une fonction de rappel, ou callback, est une fonction transmise à une autre fonction pour être exécutée plus tard.",
        "A callback is a function passed to another function to be executed later.",
        """
        def doubler(n):
            return n * 2

        def traiter(valeur, fonction):
            return fonction(valeur)

        print(traiter(8, doubler))
        """,
        "traiter reçoit une valeur et une fonction. Elle exécute cette fonction sur la valeur.",
        "traiter receives a value and a function. It applies that function to the value.",
        "Crée une fonction carre et passe-la à une fonction appliquer.",
        "Create a square function and pass it to an apply function.",
        """
        def carre(n):
            return n ** 2

        def appliquer(n, fonction):
            return fonction(n)

        print(appliquer(5, carre))
        """,
        """
        def square(n):
            return n ** 2

        def apply(n, function):
            return function(n)

        print(apply(5, square))
        """,
        "Qu'est-ce qu'une callback ?", listOf("Une variable globale", "Une fonction passée à une autre", "Un type de boucle", "Un fichier"), 1,
        "Une callback est une fonction transmise comme argument à une autre fonction.",
        "What is a callback?", listOf("A global variable", "A function passed to another function", "A loop type", "A file"),
        "A callback is a function passed as an argument to another function."
    ),

    intermediateLesson(
        "python-i-007", "Les closures", "Closures",
        "Comprendre une fonction qui mémorise son environnement.", "Understand a function that remembers its environment.",
        "Une closure est une fonction interne qui conserve l'accès aux variables de la fonction externe, même après son exécution.",
        "A closure is an inner function that retains access to variables from its enclosing function, even after it returns.",
        """
        def creer_multiplicateur(facteur):
            def multiplier(nombre):
                return nombre * facteur
            return multiplier

        doubler = creer_multiplicateur(2)
        print(doubler(9))
        """,
        "multiplier conserve la valeur facteur grâce à son environnement lexical.",
        "multiplier remembers facteur through its enclosing lexical environment.",
        "Crée une closure qui ajoute toujours une valeur fixe à un nombre.",
        "Create a closure that always adds a fixed value to a number.",
        """
        def creer_addition(valeur):
            def ajouter(n):
                return n + valeur
            return ajouter

        ajouter_cinq = creer_addition(5)
        print(ajouter_cinq(10))
        """,
        """
        def create_adder(value):
            def add(number):
                return number + value
            return add

        add_five = create_adder(5)
        print(add_five(10))
        """,
        "Que conserve une closure ?", listOf("Une connexion réseau", "Son environnement de variables", "Un fichier ouvert", "Un terminal"), 1,
        "Une closure conserve l'accès aux variables de son environnement externe.",
        "What does a closure retain?", listOf("A network connection", "Its variable environment", "An open file", "A terminal"),
        "A closure retains access to variables from its enclosing environment."
    ),

    intermediateLesson(
        "python-i-008", "Les décorateurs", "Decorators",
        "Modifier le comportement d'une fonction.", "Modify a function's behavior.",
        "Un décorateur enveloppe une fonction pour ajouter un comportement sans modifier directement son code.",
        "A decorator wraps a function to add behavior without directly changing its code.",
        """
        def journaliser(fonction):
            def wrapper():
                print("Début")
                fonction()
                print("Fin")
            return wrapper

        @journaliser
        def saluer():
            print("Bonjour")

        saluer()
        """,
        "@journaliser applique le décorateur à saluer. wrapper ajoute deux messages autour de son exécution.",
        "@journaliser applies the decorator to saluer. wrapper adds two messages around its execution.",
        "Crée un décorateur qui affiche Avant et Après l'exécution d'une fonction.",
        "Create a decorator that displays Before and After a function runs.",
        """
        def encadrer(fonction):
            def wrapper():
                print("Avant")
                fonction()
                print("Après")
            return wrapper

        @encadrer
        def travail():
            print("Je travaille")

        travail()
        """,
        """
        def surround(function):
            def wrapper():
                print("Before")
                function()
                print("After")
            return wrapper

        @surround
        def work():
            print("I am working")

        work()
        """,
        "Quel symbole applique un décorateur ?", listOf("#", "@", "$", "&"), 1,
        "Le symbole @ place un décorateur au-dessus de la fonction.",
        "Which symbol applies a decorator?", listOf("#", "@", "$", "&"),
        "The @ symbol places a decorator above a function."
    ),

    intermediateLesson(
        "python-i-009", "Les décorateurs avec arguments", "Decorators with arguments",
        "Décorer des fonctions qui reçoivent des arguments.", "Decorate functions that receive arguments.",
        "Un décorateur général utilise *args et **kwargs dans son wrapper pour transmettre les arguments de la fonction décorée.",
        "A general decorator uses *args and **kwargs in its wrapper to forward arguments to the decorated function.",
        """
        def journaliser(fonction):
            def wrapper(*args, **kwargs):
                print("Exécution :", fonction.__name__)
                return fonction(*args, **kwargs)
            return wrapper

        @journaliser
        def addition(a, b):
            return a + b

        print(addition(3, 4))
        """,
        "wrapper reçoit tous les arguments et les transmet à la fonction originale.",
        "wrapper receives all arguments and forwards them to the original function.",
        "Crée un décorateur qui affiche le nom d'une fonction puis retourne son résultat.",
        "Create a decorator that displays a function's name and returns its result.",
        """
        def tracer(fonction):
            def wrapper(*args, **kwargs):
                print(fonction.__name__)
                return fonction(*args, **kwargs)
            return wrapper

        @tracer
        def carre(n):
            return n * n

        print(carre(6))
        """,
        """
        def trace(function):
            def wrapper(*args, **kwargs):
                print(function.__name__)
                return function(*args, **kwargs)
            return wrapper

        @trace
        def square(n):
            return n * n

        print(square(6))
        """,
        "Pourquoi utiliser *args et **kwargs dans un wrapper ?",
        listOf("Pour supprimer les arguments", "Pour accepter différents arguments", "Pour créer un fichier", "Pour arrêter Python"), 1,
        "Ils permettent au wrapper de recevoir et transmettre différents arguments.",
        "Why use *args and **kwargs in a wrapper?",
        listOf("To remove arguments", "To accept different arguments", "To create a file", "To stop Python"),
        "They allow the wrapper to receive and forward different arguments."
    ),

    intermediateLesson(
        "python-i-010", "Les générateurs avec yield", "Generators with yield",
        "Produire des valeurs progressivement.", "Produce values one at a time.",
        "Un générateur utilise yield pour produire une valeur puis suspendre son exécution. Il reprend à l'appel suivant.",
        "A generator uses yield to produce a value and pause execution. It resumes on the next request.",
        """
        def compter():
            yield 1
            yield 2
            yield 3

        for nombre in compter():
            print(nombre)
        """,
        "Chaque yield fournit une valeur à la boucle sans créer toute la séquence à l'avance.",
        "Each yield provides a value to the loop without creating the entire sequence in advance.",
        "Crée un générateur qui produit les nombres de 1 à 5.",
        "Create a generator that produces numbers from 1 to 5.",
        """
        def nombres():
            for n in range(1, 6):
                yield n

        print(list(nombres()))
        """,
        """
        def numbers():
            for n in range(1, 6):
                yield n

        print(list(numbers()))
        """,
        "Quel mot-clé produit une valeur dans un générateur ?", listOf("return", "yield", "break", "pass"), 1,
        "yield produit une valeur et suspend temporairement le générateur.",
        "Which keyword produces a value in a generator?", listOf("return", "yield", "break", "pass"),
        "yield produces a value and temporarily pauses the generator."
    ),

    intermediateLesson(
        "python-i-011", "Les expressions génératrices", "Generator expressions",
        "Créer un générateur avec une expression compacte.", "Create a generator using a compact expression.",
        "Une expression génératrice ressemble à une compréhension de liste, mais utilise des parenthèses et produit les valeurs progressivement.",
        "A generator expression resembles a list comprehension but uses parentheses and produces values lazily.",
        """
        carres = (n * n for n in range(5))

        for valeur in carres:
            print(valeur)
        """,
        "Les parenthèses créent un générateur. Chaque valeur est calculée lorsqu'elle est demandée.",
        "The parentheses create a generator. Each value is calculated when requested.",
        "Crée une expression génératrice des nombres pairs de 0 à 10.",
        "Create a generator expression for even numbers from 0 to 10.",
        """
        pairs = (n for n in range(11) if n % 2 == 0)
        print(list(pairs))
        """,
        """
        evens = (n for n in range(11) if n % 2 == 0)
        print(list(evens))
        """,
        "Quel délimiteur crée une expression génératrice ?", listOf("Crochets", "Accolades", "Parenthèses", "Guillemets"), 2,
        "Les parenthèses créent une expression génératrice.",
        "Which delimiter creates a generator expression?", listOf("Square brackets", "Braces", "Parentheses", "Quotes"),
        "Parentheses create a generator expression."
    ),

    intermediateLesson(
        "python-i-012", "Les itérateurs", "Iterators",
        "Comprendre le protocole d'itération.", "Understand the iteration protocol.",
        "Un itérateur fournit les valeurs une par une avec next(). La fonction iter() permet d'obtenir un itérateur à partir d'un objet itérable.",
        "An iterator provides values one at a time with next(). The iter() function obtains an iterator from an iterable.",
        """
        fruits = ["pomme", "mangue", "banane"]
        it = iter(fruits)

        print(next(it))
        print(next(it))
        print(next(it))
        """,
        "iter() crée l'itérateur. Chaque appel à next() demande l'élément suivant.",
        "iter() creates the iterator. Each next() call requests the next item.",
        "Crée un itérateur sur les nombres 10, 20 et 30 et affiche les deux premiers.",
        "Create an iterator over 10, 20 and 30 and display the first two items.",
        """
        valeurs = [10, 20, 30]
        it = iter(valeurs)
        print(next(it))
        print(next(it))
        """,
        """
        values = [10, 20, 30]
        iterator = iter(values)
        print(next(iterator))
        print(next(iterator))
        """,
        "Quelle fonction obtient un itérateur ?", listOf("next()", "iter()", "list()", "range()"), 1,
        "iter() construit un itérateur à partir d'un objet itérable.",
        "Which function obtains an iterator?", listOf("next()", "iter()", "list()", "range()"),
        "iter() creates an iterator from an iterable."
    ),

    intermediateLesson(
        "python-i-013", "La fonction enumerate", "The enumerate function",
        "Parcourir une collection avec son index.", "Loop through a collection with its index.",
        "enumerate() fournit à chaque tour un index et la valeur correspondante. On peut choisir l'index de départ avec start.",
        "enumerate() provides an index and its corresponding value on each iteration. You can choose the starting index with start.",
        """
        langues = ["Python", "Java", "Kotlin"]

        for index, langue in enumerate(langues, start=1):
            print(index, langue)
        """,
        "enumerate commence ici à 1 et associe chaque numéro à un langage.",
        "enumerate starts at 1 here and associates each number with a language.",
        "Affiche les trois couleurs d'une liste avec des numéros commençant à 1.",
        "Display three colors from a list with numbering starting at 1.",
        """
        couleurs = ["Bleu", "Vert", "Rouge"]

        for numero, couleur in enumerate(couleurs, start=1):
            print(numero, couleur)
        """,
        """
        colors = ["Blue", "Green", "Red"]

        for number, color in enumerate(colors, start=1):
            print(number, color)
        """,
        "Que retourne enumerate() à chaque tour ?", listOf("Une clé seule", "Un index et une valeur", "Une fonction", "Un fichier"), 1,
        "enumerate fournit un couple index-valeur.",
        "What does enumerate() provide on each iteration?", listOf("A key only", "An index and a value", "A function", "A file"),
        "enumerate provides an index-value pair."
    ),

    intermediateLesson(
        "python-i-014", "La fonction zip", "The zip function",
        "Associer les éléments de plusieurs collections.", "Combine items from multiple collections.",
        "zip() associe les éléments de plusieurs itérables position par position. L'itération s'arrête lorsque la plus courte collection est épuisée.",
        "zip() pairs items from multiple iterables by position. Iteration stops when the shortest iterable is exhausted.",
        """
        noms = ["Amina", "Paul"]
        notes = [15, 18]

        for nom, note in zip(noms, notes):
            print(nom, note)
        """,
        "zip associe le premier nom à la première note, puis le deuxième nom à la deuxième note.",
        "zip pairs the first name with the first grade, then the second name with the second grade.",
        "Associe trois produits à trois prix avec zip().",
        "Pair three products with three prices using zip().",
        """
        produits = ["Clavier", "Souris", "Écran"]
        prix = [20, 10, 120]

        for produit, valeur in zip(produits, prix):
            print(produit, valeur)
        """,
        """
        products = ["Keyboard", "Mouse", "Monitor"]
        prices = [20, 10, 120]

        for product, price in zip(products, prices):
            print(product, price)
        """,
        "Quand zip() arrête-t-il son itération ?", listOf("Après le premier élément", "Quand la collection la plus courte est terminée", "Après 100 éléments", "Jamais"), 1,
        "Par défaut, zip s'arrête lorsque le plus court itérable est épuisé.",
        "When does zip() stop iterating?", listOf("After the first item", "When the shortest iterable ends", "After 100 items", "Never"),
        "By default, zip stops when the shortest iterable is exhausted."
    ),

    intermediateLesson(
        "python-i-015", "La fonction map", "The map function",
        "Appliquer une fonction à chaque élément.", "Apply a function to every item.",
        "map() applique une fonction à chaque élément d'un itérable et retourne un itérateur de résultats.",
        "map() applies a function to every item in an iterable and returns an iterator of results.",
        """
        nombres = [1, 2, 3, 4]

        carres = map(lambda n: n * n, nombres)
        print(list(carres))
        """,
        "La lambda calcule le carré de chaque nombre. list() récupère les résultats.",
        "The lambda calculates each number's square. list() collects the results.",
        "Utilise map() pour convertir une liste de températures en valeurs augmentées de 2.",
        "Use map() to increase every temperature in a list by 2.",
        """
        temperatures = [20, 22, 25]
        resultat = map(lambda t: t + 2, temperatures)
        print(list(resultat))
        """,
        """
        temperatures = [20, 22, 25]
        result = map(lambda t: t + 2, temperatures)
        print(list(result))
        """,
        "Que fait map() ?", listOf("Filtre les valeurs", "Applique une fonction à chaque élément", "Trie un fichier", "Supprime les doublons"), 1,
        "map applique la fonction fournie à chaque élément.",
        "What does map() do?", listOf("Filters values", "Applies a function to each item", "Sorts a file", "Removes duplicates"),
        "map applies the supplied function to every item."
    ),

    intermediateLesson(
        "python-i-016", "La fonction filter", "The filter function",
        "Conserver les éléments qui respectent une condition.", "Keep items that satisfy a condition.",
        "filter() conserve les éléments pour lesquels la fonction de test retourne True.",
        "filter() keeps items for which the test function returns True.",
        """
        nombres = [1, 2, 3, 4, 5, 6]

        pairs = filter(lambda n: n % 2 == 0, nombres)
        print(list(pairs))
        """,
        "La condition n % 2 == 0 sélectionne uniquement les nombres pairs.",
        "The condition n % 2 == 0 selects only even numbers.",
        "Filtre une liste pour garder les nombres supérieurs à 10.",
        "Filter a list to keep numbers greater than 10.",
        """
        nombres = [4, 12, 7, 18, 9, 25]
        resultat = filter(lambda n: n > 10, nombres)
        print(list(resultat))
        """,
        """
        numbers = [4, 12, 7, 18, 9, 25]
        result = filter(lambda n: n > 10, numbers)
        print(list(result))
        """,
        "Que conserve filter() ?", listOf("Tous les éléments", "Les éléments validés par la condition", "Les clés seulement", "Les chaînes seulement"), 1,
        "filter conserve les éléments dont le test renvoie True.",
        "What does filter() keep?", listOf("All items", "Items that pass the condition", "Only keys", "Only strings"),
        "filter keeps items whose test returns True."
    ),

    intermediateLesson(
        "python-i-017", "Les fonctions any et all", "The any and all functions",
        "Tester plusieurs conditions dans une collection.", "Test multiple conditions in a collection.",
        "any() retourne True si au moins un élément est vrai. all() retourne True si tous les éléments sont vrais.",
        "any() returns True if at least one item is true. all() returns True if every item is true.",
        """
        notes = [12, 15, 8]

        print(any(n >= 10 for n in notes))
        print(all(n >= 10 for n in notes))
        """,
        "any détecte au moins une note suffisante. all vérifie que toutes les notes sont suffisantes.",
        "any checks whether at least one grade passes. all checks whether every grade passes.",
        "Teste si au moins un nombre est négatif et si tous sont positifs.",
        "Test whether at least one number is negative and whether all are positive.",
        """
        nombres = [3, -2, 8]

        print(any(n < 0 for n in nombres))
        print(all(n > 0 for n in nombres))
        """,
        """
        numbers = [3, -2, 8]

        print(any(n < 0 for n in numbers))
        print(all(n > 0 for n in numbers))
        """,
        "Quand all() retourne-t-il True ?", listOf("Si un élément est vrai", "Si tous les éléments sont vrais", "Toujours", "Jamais"), 1,
        "all retourne True uniquement lorsque tous les tests sont vrais.",
        "When does all() return True?", listOf("If one item is true", "If every item is true", "Always", "Never"),
        "all returns True only when every test is true."
    ),

    intermediateLesson(
        "python-i-018", "Le tri avec une clé", "Sorting with a key",
        "Trier des données selon un critère personnalisé.", "Sort data using a custom criterion.",
        "sorted() accepte key pour définir la valeur utilisée pendant le tri. La collection d'origine reste inchangée.",
        "sorted() accepts key to define the value used for sorting. The original collection remains unchanged.",
        """
        personnes = [
            {"nom": "Paul", "age": 30},
            {"nom": "Amina", "age": 22}
        ]

        resultat = sorted(personnes, key=lambda p: p["age"])
        print(resultat)
        """,
        "La clé extrait l'âge de chaque dictionnaire pour déterminer l'ordre.",
        "The key extracts each dictionary's age to determine the order.",
        "Trie des produits par prix croissant.",
        "Sort products by increasing price.",
        """
        produits = [
            {"nom": "Écran", "prix": 120},
            {"nom": "Souris", "prix": 10},
            {"nom": "Clavier", "prix": 20}
        ]

        resultat = sorted(produits, key=lambda p: p["prix"])
        print(resultat)
        """,
        """
        products = [
            {"name": "Monitor", "price": 120},
            {"name": "Mouse", "price": 10},
            {"name": "Keyboard", "price": 20}
        ]

        result = sorted(products, key=lambda p: p["price"])
        print(result)
        """,
        "À quoi sert key dans sorted() ?", listOf("À supprimer les données", "À définir le critère de tri", "À créer une clé de dictionnaire", "À arrêter le tri"), 1,
        "key indique la valeur utilisée pour comparer les éléments.",
        "What is key used for in sorted()?", listOf("Deleting data", "Defining the sorting criterion", "Creating a dictionary key", "Stopping sorting"),
        "key defines the value used to compare items."
    ),

    intermediateLesson(
        "python-i-019", "Le tri décroissant", "Descending sorting",
        "Trier une collection du plus grand au plus petit.", "Sort a collection from largest to smallest.",
        "sorted() accepte reverse=True pour inverser l'ordre du tri.",
        "sorted() accepts reverse=True to reverse the sorting order.",
        """
        notes = [12, 18, 9, 15]

        classement = sorted(notes, reverse=True)
        print(classement)
        """,
        "reverse=True place les valeurs les plus grandes au début.",
        "reverse=True places the largest values first.",
        "Trie une liste de prix du plus élevé au plus bas.",
        "Sort a list of prices from highest to lowest.",
        """
        prix = [50, 120, 20, 80]
        print(sorted(prix, reverse=True))
        """,
        """
        prices = [50, 120, 20, 80]
        print(sorted(prices, reverse=True))
        """,
        "Quel argument inverse l'ordre de sorted() ?", listOf("back=True", "reverse=True", "desc=True", "invert=True"), 1,
        "reverse=True demande un tri dans l'ordre inverse.",
        "Which argument reverses sorted() order?", listOf("back=True", "reverse=True", "desc=True", "invert=True"),
        "reverse=True requests reverse sorting order."
    ),

    intermediateLesson(
        "python-i-020", "Les fonctions personnalisées de tri", "Custom sorting functions",
        "Créer une fonction pour déterminer l'ordre d'une collection.", "Create a function to determine collection order.",
        "La fonction fournie à key peut contenir une logique personnalisée, et pas seulement une lambda.",
        "The function supplied to key can contain custom logic, not only a lambda.",
        """
        def longueur(texte):
            return len(texte)

        mots = ["programmation", "code", "Python"]
        print(sorted(mots, key=longueur))
        """,
        "longueur retourne le nombre de caractères. sorted utilise cette valeur pour classer les mots.",
        "longueur returns the number of characters. sorted uses that value to order the words.",
        "Trie les mots selon leur dernière lettre.",
        "Sort words according to their last letter.",
        """
        def derniere_lettre(mot):
            return mot[-1]

        mots = ["pomme", "banane", "kiwi"]
        print(sorted(mots, key=derniere_lettre))
        """,
        """
        def last_letter(word):
            return word[-1]

        words = ["apple", "banana", "kiwi"]
        print(sorted(words, key=last_letter))
        """,
        "Que doit retourner une fonction key ?", listOf("Un fichier", "La valeur de comparaison", "Un autre module", "Une boucle"), 1,
        "La fonction key retourne la valeur utilisée pour comparer les éléments.",
        "What should a key function return?", listOf("A file", "The comparison value", "Another module", "A loop"),
        "A key function returns the value used to compare items."
    ),

    intermediateLesson(
        "python-i-021", "Compter les éléments avec Counter", "Counting items with Counter",
        "Compter facilement les occurrences.", "Easily count occurrences.",
        "collections.Counter crée un compteur à partir d'un itérable et associe chaque élément à son nombre d'apparitions.",
        "collections.Counter creates a counter from an iterable and maps each item to its occurrence count.",
        """
        from collections import Counter

        lettres = Counter("banane")
        print(lettres)
        print(lettres["a"])
        """,
        "Counter compte les lettres. La consultation avec [" + "\"a\"" + "] donne le nombre de a.",
        "Counter counts letters. Looking up [" + "\"a\"" + "] gives the number of a characters.",
        "Compte les occurrences des mots dans une liste.",
        "Count word occurrences in a list.",
        """
        from collections import Counter

        mots = ["code", "python", "code", "java"]
        compte = Counter(mots)
        print(compte)
        """,
        """
        from collections import Counter

        words = ["code", "python", "code", "java"]
        counts = Counter(words)
        print(counts)
        """,
        "Quel module fournit Counter ?", listOf("math", "collections", "random", "pathlib"), 1,
        "Counter est disponible dans le module collections.",
        "Which module provides Counter?", listOf("math", "collections", "random", "pathlib"),
        "Counter is available in the collections module."
    ),

    intermediateLesson(
        "python-i-022", "Les dictionnaires defaultdict", "defaultdict dictionaries",
        "Créer automatiquement une valeur par défaut.", "Automatically create a default value.",
        "defaultdict du module collections fournit une valeur par défaut lorsqu'une clé n'existe pas encore.",
        "defaultdict from collections provides a default value when a key does not exist yet.",
        """
        from collections import defaultdict

        groupes = defaultdict(list)
        groupes["Python"].append("Amina")
        groupes["Python"].append("Paul")

        print(groupes)
        """,
        "defaultdict(list) crée automatiquement une liste vide pour une nouvelle clé.",
        "defaultdict(list) automatically creates an empty list for a new key.",
        "Regroupe trois prénoms dans des listes selon leur première lettre.",
        "Group three names into lists according to their first letter.",
        """
        from collections import defaultdict

        groupes = defaultdict(list)
        for nom in ["Amina", "Adam", "Paul"]:
            groupes[nom[0]].append(nom)

        print(dict(groupes))
        """,
        """
        from collections import defaultdict

        groups = defaultdict(list)
        for name in ["Amina", "Adam", "Paul"]:
            groups[name[0]].append(name)

        print(dict(groups))
        """,
        "Que fait defaultdict(list) ?", listOf("Trie les clés", "Crée une liste vide pour une nouvelle clé", "Supprime les clés", "Convertit en tuple"), 1,
        "defaultdict(list) initialise automatiquement les nouvelles clés avec une liste vide.",
        "What does defaultdict(list) do?", listOf("Sorts keys", "Creates an empty list for a new key", "Deletes keys", "Converts to a tuple"),
        "defaultdict(list) initializes new keys with an empty list."
    ),

    intermediateLesson(
        "python-i-023", "Les files avec deque", "Queues with deque",
        "Utiliser une structure efficace pour ajouter et retirer des éléments.", "Use an efficient structure to add and remove items.",
        "deque du module collections permet des ajouts et retraits efficaces aux deux extrémités.",
        "deque from collections allows efficient additions and removals at both ends.",
        """
        from collections import deque

        file = deque(["A", "B"])
        file.append("C")
        premier = file.popleft()

        print(premier)
        print(file)
        """,
        "append ajoute à droite et popleft retire l'élément situé à gauche.",
        "append adds on the right and popleft removes the item on the left.",
        "Crée une file de trois tâches, ajoute une quatrième puis traite la première.",
        "Create a queue of three tasks, add a fourth, then process the first.",
        """
        from collections import deque

        taches = deque(["A", "B", "C"])
        taches.append("D")
        print(taches.popleft())
        print(taches)
        """,
        """
        from collections import deque

        tasks = deque(["A", "B", "C"])
        tasks.append("D")
        print(tasks.popleft())
        print(tasks)
        """,
        "Quelle méthode retire le premier élément d'une deque ?", listOf("pop()", "popleft()", "remove_all()", "clear()"), 1,
        "popleft retire l'élément situé à gauche de la deque.",
        "Which method removes the first item from a deque?", listOf("pop()", "popleft()", "remove_all()", "clear()"),
        "popleft removes the item on the left of a deque."
    ),

    intermediateLesson(
        "python-i-024", "Les piles avec une liste", "Stacks with a list",
        "Comprendre la structure LIFO.", "Understand the LIFO structure.",
        "Une pile fonctionne selon le principe LIFO : dernier entré, premier sorti. append() ajoute et pop() retire le dernier élément.",
        "A stack follows LIFO: last in, first out. append() adds and pop() removes the last item.",
        """
        pile = []
        pile.append("A")
        pile.append("B")
        pile.append("C")

        print(pile.pop())
        print(pile)
        """,
        "C est retiré en premier car il a été ajouté en dernier.",
        "C is removed first because it was added last.",
        "Ajoute trois nombres dans une pile et retire deux éléments.",
        "Push three numbers onto a stack and remove two items.",
        """
        pile = []
        for n in [10, 20, 30]:
            pile.append(n)

        print(pile.pop())
        print(pile.pop())
        print(pile)
        """,
        """
        stack = []
        for n in [10, 20, 30]:
            stack.append(n)

        print(stack.pop())
        print(stack.pop())
        print(stack)
        """,
        "Que signifie LIFO ?", listOf("Premier entré, premier sorti", "Dernier entré, premier sorti", "Tri automatique", "Ordre aléatoire"), 1,
        "LIFO signifie Last In, First Out.",
        "What does LIFO mean?", listOf("First in, first out", "Last in, first out", "Automatic sorting", "Random order"),
        "LIFO means Last In, First Out."
    ),

    intermediateLesson(
        "python-i-025", "Les dataclasses", "Dataclasses",
        "Créer simplement des classes de données.", "Create data classes easily.",
        "Le décorateur dataclass génère automatiquement plusieurs méthodes utiles, notamment l'initialisation et la représentation des objets.",
        "The dataclass decorator automatically generates useful methods, including initialization and object representation.",
        """
        from dataclasses import dataclass

        @dataclass
        class Produit:
            nom: str
            prix: float

        article = Produit("Clavier", 25.0)
        print(article.nom, article.prix)
        """,
        "dataclass génère le constructeur. On peut créer un objet en fournissant ses champs.",
        "dataclass generates the constructor. You can create an object by providing its fields.",
        "Crée une dataclass Etudiant avec nom et age.",
        "Create an Etudiant dataclass with name and age.",
        """
        from dataclasses import dataclass

        @dataclass
        class Etudiant:
            nom: str
            age: int

        personne = Etudiant("Amina", 21)
        print(personne)
        """,
        """
        from dataclasses import dataclass

        @dataclass
        class Student:
            name: str
            age: int

        person = Student("Amina", 21)
        print(person)
        """,
        "Quel décorateur crée une dataclass ?", listOf("@class", "@data", "@dataclass", "@object"), 2,
        "@dataclass génère automatiquement des méthodes utiles pour les classes de données.",
        "Which decorator creates a dataclass?", listOf("@class", "@data", "@dataclass", "@object"),
        "@dataclass automatically generates useful methods for data classes."
    ),

    intermediateLesson(
        "python-i-026", "Les annotations de types", "Type hints",
        "Documenter les types attendus.", "Document expected types.",
        "Les annotations de types indiquent les types attendus pour les paramètres et les valeurs retournées. Python ne les impose pas automatiquement à l'exécution.",
        "Type hints indicate expected parameter and return types. Python does not automatically enforce them at runtime.",
        """
        def addition(a: int, b: int) -> int:
            return a + b

        resultat: int = addition(4, 5)
        print(resultat)
        """,
        "int indique un entier attendu. -> int indique le type de retour annoncé.",
        "int indicates an expected integer. -> int indicates the declared return type.",
        "Ajoute des annotations à une fonction qui calcule l'aire d'un rectangle.",
        "Add type hints to a function that calculates a rectangle's area.",
        """
        def aire(longueur: float, largeur: float) -> float:
            return longueur * largeur

        print(aire(5.0, 3.0))
        """,
        """
        def area(length: float, width: float) -> float:
            return length * width

        print(area(5.0, 3.0))
        """,
        "Les annotations de types sont-elles automatiquement imposées par Python ?",
        listOf("Toujours", "Non", "Seulement pour int", "Seulement dans les classes"), 1,
        "Les annotations documentent les types mais Python ne les impose pas automatiquement.",
        "Are type hints automatically enforced by Python?",
        listOf("Always", "No", "Only for int", "Only in classes"),
        "Type hints document types but Python does not automatically enforce them."
    ),

    intermediateLesson(
        "python-i-027", "Les types Optional", "Optional types",
        "Indiquer qu'une valeur peut être absente.", "Indicate that a value may be absent.",
        "Optional[T] indique qu'une valeur peut être de type T ou None. Dans les versions récentes, T | None est aussi possible.",
        "Optional[T] indicates that a value can be of type T or None. In recent versions, T | None is also supported.",
        """
        from typing import Optional

        def trouver_nom(id: int) -> Optional[str]:
            if id == 1:
                return "Amina"
            return None

        print(trouver_nom(2))
        """,
        "La fonction retourne une chaîne si le nom existe, sinon None.",
        "The function returns a string if the name exists, otherwise None.",
        "Écris une fonction qui retourne un prix ou None.",
        "Write a function that returns a price or None.",
        """
        from typing import Optional

        def chercher_prix(code: str) -> Optional[float]:
            if code == "A1":
                return 25.5
            return None

        print(chercher_prix("A1"))
        """,
        """
        from typing import Optional

        def find_price(code: str) -> Optional[float]:
            if code == "A1":
                return 25.5
            return None

        print(find_price("A1"))
        """,
        "Que signifie Optional[str] ?", listOf("Toujours une chaîne", "Une chaîne ou None", "Un entier", "Une liste de chaînes"), 1,
        "Optional[str] autorise une chaîne ou la valeur None.",
        "What does Optional[str] mean?", listOf("Always a string", "A string or None", "An integer", "A list of strings"),
        "Optional[str] allows a string or the value None."
    ),

    intermediateLesson(
        "python-i-028", "Les annotations List et Dict", "List and Dict type hints",
        "Annoter les listes et dictionnaires.", "Annotate lists and dictionaries.",
        "Le module typing fournit List et Dict pour documenter les types des collections dans les annotations.",
        "The typing module provides List and Dict to document collection types in annotations.",
        """
        from typing import List, Dict

        def notes_par_nom(notes: Dict[str, int]) -> List[int]:
            return list(notes.values())

        resultat = notes_par_nom({"Amina": 15, "Paul": 18})
        print(resultat)
        """,
        "Dict[str, int] décrit un dictionnaire avec clés chaînes et valeurs entières. List[int] décrit une liste d'entiers.",
        "Dict[str, int] describes a dictionary with string keys and integer values. List[int] describes a list of integers.",
        "Crée une fonction qui reçoit une liste de prix et retourne une liste de nombres flottants.",
        "Create a function that receives a list of prices and returns a list of floats.",
        """
        from typing import List

        def convertir(prix: List[int]) -> List[float]:
            return [float(p) for p in prix]

        print(convertir([10, 20, 30]))
        """,
        """
        from typing import List

        def convert(prices: List[int]) -> List[float]:
            return [float(p) for p in prices]

        print(convert([10, 20, 30]))
        """,
        "Que signifie Dict[str, int] ?", listOf("Liste de chaînes", "Dictionnaire avec clés str et valeurs int", "Tuple de nombres", "Fichier texte"), 1,
        "Dict[str, int] décrit les types des clés et des valeurs du dictionnaire.",
        "What does Dict[str, int] mean?", listOf("List of strings", "Dictionary with str keys and int values", "Tuple of numbers", "Text file"),
        "Dict[str, int] describes the dictionary key and value types."
    ),

    intermediateLesson(
        "python-i-029", "Les classes et objets", "Classes and objects",
        "Modéliser des éléments avec des classes.", "Model entities using classes.",
        "Une classe définit une structure et des comportements. Un objet est une instance créée à partir de cette classe.",
        "A class defines a structure and behaviors. An object is an instance created from that class.",
        """
        class Voiture:
            def __init__(self, marque):
                self.marque = marque

            def demarrer(self):
                print(self.marque, "démarre")

        voiture = Voiture("Toyota")
        voiture.demarrer()
        """,
        "__init__ initialise l'objet. self représente l'instance courante.",
        "__init__ initializes the object. self represents the current instance.",
        "Crée une classe Telephone avec une marque et une méthode afficher().",
        "Create a Telephone class with a brand and an afficher() method.",
        """
        class Telephone:
            def __init__(self, marque):
                self.marque = marque

            def afficher(self):
                print(self.marque)

        telephone = Telephone("Samsung")
        telephone.afficher()
        """,
        """
        class Phone:
            def __init__(self, brand):
                self.brand = brand

            def display(self):
                print(self.brand)

        phone = Phone("Samsung")
        phone.display()
        """,
        "Que représente un objet ?", listOf("Une instance d'une classe", "Une boucle", "Un module", "Un commentaire"), 0,
        "Un objet est une instance construite à partir d'une classe.",
        "What is an object?", listOf("An instance of a class", "A loop", "A module", "A comment"),
        "An object is an instance created from a class."
    ),

    intermediateLesson(
        "python-i-030", "Les attributs d'instance", "Instance attributes",
        "Stocker des données propres à chaque objet.", "Store data specific to each object.",
        "Un attribut d'instance appartient à un objet particulier et est généralement créé avec self dans __init__.",
        "An instance attribute belongs to a particular object and is usually created with self inside __init__.",
        """
        class Etudiant:
            def __init__(self, nom):
                self.nom = nom

        a = Etudiant("Amina")
        b = Etudiant("Paul")

        print(a.nom)
        print(b.nom)
        """,
        "Chaque objet possède son propre attribut nom.",
        "Each object has its own nom attribute.",
        "Crée deux objets Produit avec des noms différents.",
        "Create two Produit objects with different names.",
        """
        class Produit:
            def __init__(self, nom):
                self.nom = nom

        p1 = Produit("Clavier")
        p2 = Produit("Souris")

        print(p1.nom, p2.nom)
        """,
        """
        class Product:
            def __init__(self, name):
                self.name = name

        p1 = Product("Keyboard")
        p2 = Product("Mouse")

        print(p1.name, p2.name)
        """,
        "Où est généralement créé un attribut d'instance ?", listOf("Dans __init__ avec self", "Dans import", "Dans une boucle", "Dans print"), 0,
        "Un attribut d'instance est généralement initialisé avec self dans __init__.",
        "Where is an instance attribute usually created?", listOf("In __init__ with self", "In import", "In a loop", "In print"),
        "An instance attribute is usually initialized with self in __init__."
    ),

    intermediateLesson(
        "python-i-031", "Les attributs de classe", "Class attributes",
        "Partager une valeur entre plusieurs objets.", "Share a value between multiple objects.",
        "Un attribut de classe est défini directement dans la classe et peut être partagé par ses instances.",
        "A class attribute is defined directly in the class and can be shared by its instances.",
        """
        class Etudiant:
            ecole = "LENGE CODER"

            def __init__(self, nom):
                self.nom = nom

        a = Etudiant("Amina")
        print(a.ecole)
        """,
        "ecole est défini dans la classe, pas dans __init__.",
        "ecole is defined in the class, not inside __init__.",
        "Crée une classe Produit avec un attribut de classe devise égal à USD.",
        "Create a Product class with a class attribute currency set to USD.",
        """
        class Produit:
            devise = "USD"

            def __init__(self, nom):
                self.nom = nom

        p = Produit("Clavier")
        print(p.devise)
        """,
        """
        class Product:
            currency = "USD"

            def __init__(self, name):
                self.name = name

        product = Product("Keyboard")
        print(product.currency)
        """,
        "Où définit-on un attribut de classe ?", listOf("Dans la classe directement", "Uniquement dans une fonction externe", "Dans un fichier JSON", "Dans une boucle"), 0,
        "Un attribut de classe est défini dans le corps de la classe.",
        "Where is a class attribute defined?", listOf("Directly inside the class", "Only in an external function", "In a JSON file", "In a loop"),
        "A class attribute is defined in the class body."
    ),

    intermediateLesson(
        "python-i-032", "Les méthodes d'instance", "Instance methods",
        "Créer des comportements pour les objets.", "Create behaviors for objects.",
        "Une méthode d'instance est une fonction définie dans une classe. Elle reçoit généralement self en premier paramètre.",
        "An instance method is a function defined inside a class. It usually receives self as its first parameter.",
        """
        class Compte:
            def __init__(self, solde):
                self.solde = solde

            def afficher_solde(self):
                print(self.solde)

        compte = Compte(250)
        compte.afficher_solde()
        """,
        "La méthode accède au solde de l'instance grâce à self.",
        "The method accesses the instance's balance through self.",
        "Ajoute une méthode deposer(montant) à un compte bancaire.",
        "Add a deposit(amount) method to a bank account.",
        """
        class Compte:
            def __init__(self, solde):
                self.solde = solde

            def deposer(self, montant):
                self.solde += montant

        compte = Compte(100)
        compte.deposer(50)
        print(compte.solde)
        """,
        """
        class Account:
            def __init__(self, balance):
                self.balance = balance

            def deposit(self, amount):
                self.balance += amount

        account = Account(100)
        account.deposit(50)
        print(account.balance)
        """,
        "Quel paramètre représente l'instance courante ?", listOf("cls", "self", "this", "object"), 1,
        "self représente l'instance courante dans une méthode d'instance.",
        "Which parameter represents the current instance?", listOf("cls", "self", "this", "object"),
        "self represents the current instance in an instance method."
    ),

    intermediateLesson(
        "python-i-033", "Les méthodes de classe", "Class methods",
        "Créer une méthode qui travaille avec la classe.", "Create a method that works with the class.",
        "Une méthode de classe utilise le décorateur @classmethod et reçoit cls, qui représente la classe elle-même.",
        "A class method uses @classmethod and receives cls, which represents the class itself.",
        """
        class Produit:
            devise = "USD"

            @classmethod
            def changer_devise(cls, nouvelle):
                cls.devise = nouvelle

        Produit.changer_devise("EUR")
        print(Produit.devise)
        """,
        "cls permet de modifier l'attribut partagé devise.",
        "cls allows the shared currency attribute to be changed.",
        "Ajoute une méthode de classe qui modifie le nom de l'école.",
        "Add a class method that changes the school's name.",
        """
        class Ecole:
            nom = "Ancienne école"

            @classmethod
            def changer_nom(cls, nouveau):
                cls.nom = nouveau

        Ecole.changer_nom("LENGE CODER")
        print(Ecole.nom)
        """,
        """
        class School:
            name = "Old school"

            @classmethod
            def change_name(cls, new_name):
                cls.name = new_name

        School.change_name("LENGE CODER")
        print(School.name)
        """,
        "Quel décorateur crée une méthode de classe ?", listOf("@staticmethod", "@classmethod", "@property", "@method"), 1,
        "@classmethod transforme une fonction de classe en méthode de classe.",
        "Which decorator creates a class method?", listOf("@staticmethod", "@classmethod", "@property", "@method"),
        "@classmethod creates a class method."
    ),

    intermediateLesson(
        "python-i-034", "Les méthodes statiques", "Static methods",
        "Créer une méthode indépendante de l'instance.", "Create a method independent of the instance.",
        "Une méthode statique utilise @staticmethod. Elle ne reçoit automatiquement ni self ni cls.",
        "A static method uses @staticmethod. It automatically receives neither self nor cls.",
        """
        class Calcul:
            @staticmethod
            def carre(n):
                return n * n

        print(Calcul.carre(6))
        """,
        "carre est regroupée dans la classe mais n'a pas besoin de l'état d'un objet.",
        "carre belongs to the class namespace but does not need an object's state.",
        "Crée une méthode statique qui convertit des minutes en secondes.",
        "Create a static method that converts minutes to seconds.",
        """
        class Temps:
            @staticmethod
            def secondes(minutes):
                return minutes * 60

        print(Temps.secondes(5))
        """,
        """
        class Time:
            @staticmethod
            def seconds(minutes):
                return minutes * 60

        print(Time.seconds(5))
        """,
        "Quel décorateur crée une méthode statique ?", listOf("@classmethod", "@staticmethod", "@property", "@static"), 1,
        "@staticmethod définit une méthode qui ne reçoit ni self ni cls automatiquement.",
        "Which decorator creates a static method?", listOf("@classmethod", "@staticmethod", "@property", "@static"),
        "@staticmethod defines a method that receives neither self nor cls automatically."
    ),

    intermediateLesson(
        "python-i-035", "Les propriétés avec property", "Properties with property",
        "Contrôler l'accès à un attribut.", "Control access to an attribute.",
        "@property permet d'utiliser une méthode comme un attribut. Cela permet de contrôler ou calculer une valeur lors de sa lecture.",
        "@property lets a method behave like an attribute. It allows a value to be controlled or calculated when read.",
        """
        class Rectangle:
            def __init__(self, longueur, largeur):
                self.longueur = longueur
                self.largeur = largeur

            @property
            def aire(self):
                return self.longueur * self.largeur

        r = Rectangle(5, 3)
        print(r.aire)
        """,
        "aire s'utilise sans parenthèses grâce à @property.",
        "aire is accessed without parentheses because of @property.",
        "Crée une propriété total qui calcule prix multiplié par quantité.",
        "Create a total property that calculates price multiplied by quantity.",
        """
        class Achat:
            def __init__(self, prix, quantite):
                self.prix = prix
                self.quantite = quantite

            @property
            def total(self):
                return self.prix * self.quantite

        achat = Achat(10, 4)
        print(achat.total)
        """,
        """
        class Purchase:
            def __init__(self, price, quantity):
                self.price = price
                self.quantity = quantity

            @property
            def total(self):
                return self.price * self.quantity

        purchase = Purchase(10, 4)
        print(purchase.total)
        """,
        "Comment accède-t-on à une propriété ?", listOf("Avec import", "Comme un attribut", "Avec yield", "Avec classmethod"), 1,
        "@property permet d'utiliser une méthode comme un attribut.",
        "How do you access a property?", listOf("With import", "Like an attribute", "With yield", "With classmethod"),
        "@property lets you use a method like an attribute."
    ),

    intermediateLesson(
        "python-i-036", "Les setters", "Setters",
        "Valider une valeur avant de la modifier.", "Validate a value before changing it.",
        "Le setter d'une propriété utilise @nom.setter. Il permet de vérifier une valeur avant de la stocker.",
        "A property setter uses @name.setter. It allows a value to be checked before storing it.",
        """
        class Personne:
            def __init__(self, age):
                self.age = age

            @property
            def age(self):
                return self._age

            @age.setter
            def age(self, valeur):
                if valeur < 0:
                    raise ValueError("Age invalide")
                self._age = valeur

        p = Personne(20)
        print(p.age)
        """,
        "Le setter refuse un âge négatif en levant ValueError.",
        "The setter rejects a negative age by raising ValueError.",
        "Crée une propriété prix qui refuse les prix négatifs.",
        "Create a price property that rejects negative prices.",
        """
        class Produit:
            def __init__(self, prix):
                self.prix = prix

            @property
            def prix(self):
                return self._prix

            @prix.setter
            def prix(self, valeur):
                if valeur < 0:
                    raise ValueError("Prix invalide")
                self._prix = valeur

        p = Produit(25)
        print(p.prix)
        """,
        """
        class Product:
            def __init__(self, price):
                self.price = price

            @property
            def price(self):
                return self._price

            @price.setter
            def price(self, value):
                if value < 0:
                    raise ValueError("Invalid price")
                self._price = value

        product = Product(25)
        print(product.price)
        """,
        "À quoi sert un setter ?", listOf("À lire un fichier", "À contrôler une nouvelle valeur", "À importer une classe", "À créer un module"), 1,
        "Un setter valide ou transforme une valeur avant de l'enregistrer.",
        "What is a setter used for?", listOf("Reading a file", "Checking a new value", "Importing a class", "Creating a module"),
        "A setter validates or transforms a value before storing it."
    ),

    intermediateLesson(
        "python-i-037", "L'héritage", "Inheritance",
        "Réutiliser les propriétés d'une classe parent.", "Reuse the features of a parent class.",
        "L'héritage permet à une classe enfant de récupérer les méthodes et attributs d'une classe parent.",
        "Inheritance allows a child class to reuse methods and attributes from a parent class.",
        """
        class Animal:
            def parler(self):
                print("Un son")

        class Chien(Animal):
            pass

        chien = Chien()
        chien.parler()
        """,
        "Chien hérite de Animal et récupère sa méthode parler().",
        "Chien inherits from Animal and gets its parler() method.",
        "Crée une classe Vehicule et une classe Moto qui en hérite.",
        "Create a Vehicle class and a Motorcycle class that inherits from it.",
        """
        class Vehicule:
            def demarrer(self):
                print("Démarrage")

        class Moto(Vehicule):
            pass

        moto = Moto()
        moto.demarrer()
        """,
        """
        class Vehicle:
            def start(self):
                print("Starting")

        class Motorcycle(Vehicle):
            pass

        bike = Motorcycle()
        bike.start()
        """,
        "Quel est le rôle de l'héritage ?", listOf("Supprimer les classes", "Réutiliser du code d'une classe parent", "Créer un fichier", "Convertir les nombres"), 1,
        "L'héritage permet de réutiliser les comportements d'une classe parent.",
        "What is the purpose of inheritance?", listOf("Delete classes", "Reuse code from a parent class", "Create a file", "Convert numbers"),
        "Inheritance allows reuse of behavior from a parent class."
    ),

    intermediateLesson(
        "python-i-038", "La méthode super()", "The super() method",
        "Appeler le comportement de la classe parent.", "Call behavior from the parent class.",
        "super() permet d'appeler une méthode de la classe parent, notamment son constructeur.",
        "super() lets you call a method from the parent class, especially its constructor.",
        """
        class Animal:
            def __init__(self, nom):
                self.nom = nom

        class Chien(Animal):
            def __init__(self, nom, race):
                super().__init__(nom)
                self.race = race

        chien = Chien("Rex", "Berger")
        print(chien.nom, chien.race)
        """,
        "super().__init__(nom) initialise la partie héritée de l'objet.",
        "super().__init__(nom) initializes the inherited part of the object.",
        "Crée une classe Employe qui hérite de Personne et utilise super() pour initialiser le nom.",
        "Create an Employee class inheriting from Person and use super() to initialize the name.",
        """
        class Personne:
            def __init__(self, nom):
                self.nom = nom

        class Employe(Personne):
            def __init__(self, nom, poste):
                super().__init__(nom)
                self.poste = poste

        e = Employe("Paul", "Developpeur")
        print(e.nom, e.poste)
        """,
        """
        class Person:
            def __init__(self, name):
                self.name = name

        class Employee(Person):
            def __init__(self, name, job):
                super().__init__(name)
                self.job = job

        employee = Employee("Paul", "Developer")
        print(employee.name, employee.job)
        """,
        "Que permet super() ?", listOf("Détruire l'objet", "Appeler une méthode parent", "Créer une boucle", "Importer Python"), 1,
        "super() donne accès aux méthodes de la classe parent selon l'ordre de résolution.",
        "What does super() allow?", listOf("Destroy the object", "Call a parent method", "Create a loop", "Import Python"),
        "super() provides access to parent methods according to the method resolution order."
    ),

    intermediateLesson(
        "python-i-039", "La redéfinition de méthode", "Method overriding",
        "Remplacer le comportement hérité.", "Replace inherited behavior.",
        "Une classe enfant peut redéfinir une méthode héritée en déclarant une méthode portant le même nom.",
        "A child class can override an inherited method by defining a method with the same name.",
        """
        class Animal:
            def parler(self):
                print("Son inconnu")

        class Chat(Animal):
            def parler(self):
                print("Miaou")

        Chat().parler()
        """,
        "La méthode parler de Chat remplace celle de Animal pour les objets Chat.",
        "Chat's parler method replaces Animal's method for Chat objects.",
        "Redéfinis la méthode demarrer d'une classe Vehicule dans une classe Voiture.",
        "Override the start method of a Vehicle class in a Car class.",
        """
        class Vehicule:
            def demarrer(self):
                print("Le véhicule démarre")

        class Voiture(Vehicule):
            def demarrer(self):
                print("La voiture démarre")

        Voiture().demarrer()
        """,
        """
        class Vehicle:
            def start(self):
                print("The vehicle starts")

        class Car(Vehicle):
            def start(self):
                print("The car starts")

        Car().start()
        """,
        "Comment une classe enfant remplace-t-elle une méthode parent ?", listOf("En changeant son fichier", "En redéfinissant la même méthode", "Avec import", "Avec yield"), 1,
        "La redéfinition consiste à déclarer une méthode du même nom dans la classe enfant.",
        "How does a child class replace a parent method?", listOf("By changing its file", "By redefining the same method", "With import", "With yield"),
        "Overriding means defining a method with the same name in the child class."
    ),

    intermediateLesson(
        "python-i-040", "Le polymorphisme", "Polymorphism",
        "Utiliser une même interface avec plusieurs objets.", "Use one interface with different objects.",
        "Le polymorphisme permet d'appeler une même méthode sur différents objets, chacun pouvant fournir son propre comportement.",
        "Polymorphism allows the same method to be called on different objects, each providing its own behavior.",
        """
        class Chien:
            def parler(self):
                return "Wouf"

        class Chat:
            def parler(self):
                return "Miaou"

        animaux = [Chien(), Chat()]

        for animal in animaux:
            print(animal.parler())
        """,
        "La boucle appelle parler() sans devoir connaître le type exact de chaque objet.",
        "The loop calls parler() without needing to know each object's exact type.",
        "Crée deux classes avec une méthode son() différente et parcours leurs objets.",
        "Create two classes with different son() methods and loop through their objects.",
        """
        class Cloche:
            def son(self):
                return "Ding"

        class Tambour:
            def son(self):
                return "Boum"

        for objet in [Cloche(), Tambour()]:
            print(objet.son())
        """,
        """
        class Bell:
            def sound(self):
                return "Ding"

        class Drum:
            def sound(self):
                return "Boom"

        for item in [Bell(), Drum()]:
            print(item.sound())
        """,
        "Que permet le polymorphisme ?", listOf("Une méthode commune avec plusieurs comportements", "Un seul type de variable", "La suppression des objets", "L'arrêt des fonctions"), 0,
        "Le polymorphisme permet d'utiliser une interface commune pour différents comportements.",
        "What does polymorphism allow?", listOf("One common method with different behaviors", "Only one variable type", "Deleting objects", "Stopping functions"),
        "Polymorphism allows a common interface for different behaviors."
    ),

    intermediateLesson(
        "python-i-041", "La composition des classes", "Class composition",
        "Construire un objet à partir d'autres objets.", "Build an object from other objects.",
        "La composition consiste à placer un objet dans un autre pour construire un système à partir de composants.",
        "Composition means placing an object inside another to build a system from components.",
        """
        class Moteur:
            def demarrer(self):
                print("Moteur démarré")

        class Voiture:
            def __init__(self):
                self.moteur = Moteur()

            def demarrer(self):
                self.moteur.demarrer()

        Voiture().demarrer()
        """,
        "Voiture possède un objet Moteur et délègue le démarrage à celui-ci.",
        "Voiture contains a Moteur object and delegates starting to it.",
        "Crée une classe Ordinateur qui contient un objet Processeur.",
        "Create a Computer class that contains a Processor object.",
        """
        class Processeur:
            def calculer(self):
                print("Calcul en cours")

        class Ordinateur:
            def __init__(self):
                self.processeur = Processeur()

            def travailler(self):
                self.processeur.calculer()

        Ordinateur().travailler()
        """,
        """
        class Processor:
            def calculate(self):
                print("Calculating")

        class Computer:
            def __init__(self):
                self.processor = Processor()

            def work(self):
                self.processor.calculate()

        Computer().work()
        """,
        "Que signifie la composition ?", listOf("Une classe qui contient un autre objet", "Une boucle imbriquée", "Un import", "Un commentaire"), 0,
        "La composition construit un objet à partir d'autres objets.",
        "What does composition mean?", listOf("A class containing another object", "A nested loop", "An import", "A comment"),
        "Composition builds an object from other objects."
    ),

    intermediateLesson(
        "python-i-042", "Les méthodes spéciales __str__", "The __str__ special method",
        "Personnaliser l'affichage d'un objet.", "Customize an object's display.",
        "__str__ retourne une représentation lisible de l'objet lorsqu'on utilise print() ou str().",
        "__str__ returns a readable representation of an object when using print() or str().",
        """
        class Produit:
            def __init__(self, nom, prix):
                self.nom = nom
                self.prix = prix

            def __str__(self):
                return f"{self.nom} : {self.prix} USD"

        print(Produit("Clavier", 25))
        """,
        "print appelle automatiquement __str__ pour obtenir le texte de l'objet.",
        "print automatically calls __str__ to obtain the object's text.",
        "Ajoute __str__ à une classe Livre pour afficher son titre.",
        "Add __str__ to a Book class to display its title.",
        """
        class Livre:
            def __init__(self, titre):
                self.titre = titre

            def __str__(self):
                return f"Livre : {self.titre}"

        print(Livre("Python pratique"))
        """,
        """
        class Book:
            def __init__(self, title):
                self.title = title

            def __str__(self):
                return f"Book: {self.title}"

        print(Book("Practical Python"))
        """,
        "Quand __str__ est-elle généralement appelée ?", listOf("Avec print(objet)", "Avec import", "Avec range", "Avec break"), 0,
        "__str__ est appelée pour produire une représentation textuelle lisible.",
        "When is __str__ usually called?", listOf("With print(object)", "With import", "With range", "With break"),
        "__str__ is called to produce a readable text representation."
    ),

    intermediateLesson(
        "python-i-043", "La méthode __repr__", "The __repr__ method",
        "Créer une représentation technique d'un objet.", "Create a technical representation of an object.",
        "__repr__ fournit une représentation non ambiguë de l'objet, principalement utile pour le débogage et les développeurs.",
        "__repr__ provides an unambiguous representation of an object, mainly useful for debugging and developers.",
        """
        class Point:
            def __init__(self, x, y):
                self.x = x
                self.y = y

            def __repr__(self):
                return f"Point({self.x}, {self.y})"

        print(repr(Point(3, 4)))
        """,
        "repr() demande à l'objet sa représentation technique.",
        "repr() asks the object for its technical representation.",
        "Crée __repr__ pour une classe Livre contenant un titre.",
        "Create __repr__ for a Book class containing a title.",
        """
        class Livre:
            def __init__(self, titre):
                self.titre = titre

            def __repr__(self):
                return f"Livre({self.titre!r})"

        print(repr(Livre("Python")))
        """,
        """
        class Book:
            def __init__(self, title):
                self.title = title

            def __repr__(self):
                return f"Book({self.title!r})"

        print(repr(Book("Python")))
        """,
        "À quoi sert principalement __repr__ ?", listOf("À créer un affichage technique", "À démarrer une boucle", "À lire un fichier", "À convertir une liste"), 0,
        "__repr__ fournit une représentation utile pour le débogage.",
        "What is __repr__ mainly used for?", listOf("Creating a technical representation", "Starting a loop", "Reading a file", "Converting a list"),
        "__repr__ provides a representation useful for debugging."
    ),

    intermediateLesson(
        "python-i-044", "La comparaison avec __eq__", "Comparison with __eq__",
        "Définir l'égalité entre deux objets.", "Define equality between two objects.",
        "__eq__ personnalise l'opérateur == pour comparer les objets selon leurs données.",
        "__eq__ customizes the == operator to compare objects according to their data.",
        """
        class Point:
            def __init__(self, x, y):
                self.x = x
                self.y = y

            def __eq__(self, autre):
                return self.x == autre.x and self.y == autre.y

        print(Point(2, 3) == Point(2, 3))
        """,
        "__eq__ compare les deux coordonnées des objets.",
        "__eq__ compares both coordinates of the objects.",
        "Crée une classe Produit dont l'égalité dépend du code produit.",
        "Create a Product class whose equality depends on its product code.",
        """
        class Produit:
            def __init__(self, code):
                self.code = code

            def __eq__(self, autre):
                return self.code == autre.code

        print(Produit("A1") == Produit("A1"))
        """,
        """
        class Product:
            def __init__(self, code):
                self.code = code

            def __eq__(self, other):
                return self.code == other.code

        print(Product("A1") == Product("A1"))
        """,
        "Quel opérateur est personnalisé par __eq__ ?", listOf("!=", "==", "+", "*"), 1,
        "__eq__ définit le comportement de l'opérateur ==.",
        "Which operator is customized by __eq__?", listOf("!=", "==", "+", "*"),
        "__eq__ defines the behavior of the == operator."
    ),

    intermediateLesson(
        "python-i-045", "La surcharge de l'addition", "Overloading addition",
        "Définir l'opération + entre des objets.", "Define the + operation between objects.",
        "__add__ permet de personnaliser le comportement de l'opérateur + pour une classe.",
        "__add__ allows a class to customize the behavior of the + operator.",
        """
        class Vecteur:
            def __init__(self, x, y):
                self.x = x
                self.y = y

            def __add__(self, autre):
                return Vecteur(self.x + autre.x, self.y + autre.y)

        a = Vecteur(1, 2)
        b = Vecteur(3, 4)
        c = a + b
        print(c.x, c.y)
        """,
        "a + b appelle __add__ et retourne un nouveau vecteur.",
        "a + b calls __add__ and returns a new vector.",
        "Crée une classe Montant qui additionne deux montants avec +.",
        "Create an Amount class that adds two amounts with +.",
        """
        class Montant:
            def __init__(self, valeur):
                self.valeur = valeur

            def __add__(self, autre):
                return Montant(self.valeur + autre.valeur)

        resultat = Montant(10) + Montant(15)
        print(resultat.valeur)
        """,
        """
        class Amount:
            def __init__(self, value):
                self.value = value

            def __add__(self, other):
                return Amount(self.value + other.value)

        result = Amount(10) + Amount(15)
        print(result.value)
        """,
        "Quelle méthode spéciale personnalise l'opérateur + ?", listOf("__sum__", "__add__", "__plus__", "__join__"), 1,
        "__add__ définit le comportement de l'addition entre objets.",
        "Which special method customizes the + operator?", listOf("__sum__", "__add__", "__plus__", "__join__"),
        "__add__ defines addition behavior between objects."
    ),

    intermediateLesson(
        "python-i-046", "Les modules personnalisés", "Custom modules",
        "Organiser son code dans plusieurs fichiers.", "Organize code across multiple files.",
        "Un module Python est un fichier .py qui contient du code réutilisable. On peut importer ses fonctions depuis un autre fichier du projet.",
        "A Python module is a .py file containing reusable code. Its functions can be imported from another file in the project.",
        """
        # fichier calculs.py
        def doubler(n):
            return n * 2

        # fichier principal.py
        from calculs import doubler
        print(doubler(5))
        """,
        "calculs.py contient la fonction. principal.py l'importe avec from.",
        "calculs.py contains the function. principal.py imports it with from.",
        "Imagine un module outils.py avec une fonction saluer, puis montre comment l'importer.",
        "Imagine an outils.py module with a greet function, then show how to import it.",
        """
        # outils.py
        def saluer(nom):
            return f"Bonjour {nom}"

        # principal.py
        from outils import saluer
        print(saluer("Amina"))
        """,
        """
        # tools.py
        def greet(name):
            return f"Hello {name}"

        # main.py
        from tools import greet
        print(greet("Amina"))
        """,
        "Quelle extension possède un module Python classique ?", listOf(".java", ".py", ".html", ".sql"), 1,
        "Un module Python classique est un fichier avec l'extension .py.",
        "Which extension does a standard Python module use?", listOf(".java", ".py", ".html", ".sql"),
        "A standard Python module is a file with the .py extension."
    ),

    intermediateLesson(
        "python-i-047", "Les packages Python", "Python packages",
        "Organiser plusieurs modules dans un dossier.", "Organize multiple modules in a directory.",
        "Un package regroupe des modules dans un dossier. Il permet de structurer un projet en plusieurs parties.",
        "A package groups modules inside a directory. It helps structure a project into multiple parts.",
        """
        # structure :
        # boutique/
        #   __init__.py
        #   produits.py

        # utilisation :
        from boutique.produits import afficher

        afficher()
        """,
        "boutique est le package et produits est un module à l'intérieur.",
        "boutique is the package and produits is a module inside it.",
        "Propose une structure de package gestion avec un module clients.py.",
        "Propose a package structure named management with a clients.py module.",
        """
        # structure :
        # gestion/
        #   __init__.py
        #   clients.py

        # import :
        from gestion import clients
        """,
        """
        # structure:
        # management/
        #   __init__.py
        #   clients.py

        # import:
        from management import clients
        """,
        "À quoi sert un package ?", listOf("À regrouper des modules", "À remplacer Python", "À supprimer les fichiers", "À créer une boucle"), 0,
        "Un package organise plusieurs modules dans une structure de dossiers.",
        "What is a package used for?", listOf("Grouping modules", "Replacing Python", "Deleting files", "Creating a loop"),
        "A package organizes multiple modules in a directory structure."
    ),

    intermediateLesson(
        "python-i-048", "La variable __name__", "The __name__ variable",
        "Distinguer exécution directe et importation.", "Distinguish direct execution from importing.",
        "Quand un fichier est exécuté directement, __name__ vaut __main__. Lorsqu'il est importé, il prend le nom du module.",
        "When a file is executed directly, __name__ equals __main__. When imported, it takes the module name.",
        """
        def principal():
            print("Programme principal")

        if __name__ == "__main__":
            principal()
        """,
        "Le bloc principal s'exécute uniquement lorsque ce fichier est lancé directement.",
        "The main block runs only when this file is executed directly.",
        "Ajoute une fonction demarrer et protège son appel avec __name__.",
        "Add a start function and protect its call with __name__.",
        """
        def demarrer():
            print("Application démarrée")

        if __name__ == "__main__":
            demarrer()
        """,
        """
        def start():
            print("Application started")

        if __name__ == "__main__":
            start()
        """,
        "Quelle valeur prend __name__ lors de l'exécution directe ?", listOf("__file__", "__main__", "__init__", "main.py"), 1,
        "__name__ vaut __main__ lorsque le fichier est exécuté directement.",
        "What value does __name__ have during direct execution?", listOf("__file__", "__main__", "__init__", "main.py"),
        "__name__ equals __main__ when the file is executed directly."
    ),

    intermediateLesson(
        "python-i-049", "Les chemins avec pathlib", "Paths with pathlib",
        "Manipuler les chemins de fichiers proprement.", "Handle file paths cleanly.",
        "pathlib fournit des objets Path pour construire et manipuler des chemins de fichiers de manière portable.",
        "pathlib provides Path objects to build and manipulate file paths portably.",
        """
        from pathlib import Path

        dossier = Path("documents")
        fichier = dossier / "notes.txt"

        print(fichier)
        print(fichier.suffix)
        """,
        "L'opérateur / assemble les parties du chemin. suffix retourne l'extension.",
        "The / operator joins path parts. suffix returns the extension.",
        "Crée un chemin vers images/logo.png et affiche son nom.",
        "Create a path to images/logo.png and display its name.",
        """
        from pathlib import Path

        chemin = Path("images") / "logo.png"
        print(chemin.name)
        """,
        """
        from pathlib import Path

        path = Path("images") / "logo.png"
        print(path.name)
        """,
        "Quel objet fournit pathlib ?", listOf("Path", "File", "Folder", "DirectoryManager"), 0,
        "pathlib fournit la classe Path pour manipuler les chemins.",
        "Which object does pathlib provide?", listOf("Path", "File", "Folder", "DirectoryManager"),
        "pathlib provides the Path class for path manipulation."
    ),

    intermediateLesson(
        "python-i-050", "Mini-projet : gestionnaire de contacts JSON", "Mini-project: JSON contact manager",
        "Combiner fonctions, dictionnaires, fichiers et JSON.", "Combine functions, dictionaries, files and JSON.",
        "JSON est un format texte utilisé pour échanger et stocker des données structurées. Le module json permet de convertir des objets Python vers JSON et inversement.",
        "JSON is a text format used to exchange and store structured data. The json module converts Python objects to JSON and back.",
        """
        import json

        contacts = [
            {"nom": "Amina", "telephone": "0970000000"},
            {"nom": "Paul", "telephone": "0960000000"}
        ]

        with open("contacts.json", "w", encoding="utf-8") as fichier:
            json.dump(contacts, fichier, ensure_ascii=False, indent=4)

        with open("contacts.json", "r", encoding="utf-8") as fichier:
            donnees = json.load(fichier)

        for contact in donnees:
            print(contact["nom"], contact["telephone"])
        """,
        "json.dump écrit les données dans le fichier. json.load relit les données et reconstruit la liste de dictionnaires.",
        "json.dump writes the data to the file. json.load reads it and rebuilds the list of dictionaries.",
        "Améliore le projet : ajoute un troisième contact, sauvegarde-le dans contacts.json, recharge le fichier et affiche le nombre total de contacts.",
        "Improve the project: add a third contact, save it in contacts.json, reload the file and display the total number of contacts.",
        """
        import json

        contacts = [
            {"nom": "Amina", "telephone": "0970000000"},
            {"nom": "Paul", "telephone": "0960000000"},
            {"nom": "Sara", "telephone": "0950000000"}
        ]

        with open("contacts.json", "w", encoding="utf-8") as fichier:
            json.dump(contacts, fichier, ensure_ascii=False, indent=4)

        with open("contacts.json", "r", encoding="utf-8") as fichier:
            resultat = json.load(fichier)

        print("Nombre de contacts :", len(resultat))
        for contact in resultat:
            print(contact["nom"], contact["telephone"])
        """,
        """
        import json

        contacts = [
            {"name": "Amina", "phone": "0970000000"},
            {"name": "Paul", "phone": "0960000000"},
            {"name": "Sara", "phone": "0950000000"}
        ]

        with open("contacts.json", "w", encoding="utf-8") as file:
            json.dump(contacts, file, ensure_ascii=False, indent=4)

        with open("contacts.json", "r", encoding="utf-8") as file:
            result = json.load(file)

        print("Number of contacts:", len(result))
        for contact in result:
            print(contact["name"], contact["phone"])
        """,
        "Quelle fonction écrit un objet Python dans un fichier JSON ?", listOf("json.load()", "json.dump()", "json.read()", "json.open()"), 1,
        "json.dump écrit un objet Python dans un fichier JSON. json.load lit un fichier JSON.",
        "Which function writes a Python object to a JSON file?",
        listOf("json.load()", "json.dump()", "json.read()", "json.open()"),
        "json.dump writes a Python object to a JSON file. json.load reads a JSON file."
    )
)
