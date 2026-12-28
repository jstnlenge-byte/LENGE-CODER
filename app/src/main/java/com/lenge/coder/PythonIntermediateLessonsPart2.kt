package com.lenge.coder

fun pythonIntermediateLessonsPart2(): List<LearningLesson> = listOf(

    intermediateLesson(
        "python-i-051",
        "Modules personnalisés",
        "Créer et importer ses propres modules.",
        "Un module est un fichier Python contenant des fonctions ou des variables réutilisables. On peut importer un module avec import.",
        "import math\nprint(math.sqrt(81))",
        "Le module math fournit des fonctions mathématiques. sqrt(81) calcule la racine carrée de 81.",
        "Utilise le module math pour calculer la racine carrée de 144.",
        "import math\nprint(math.sqrt(144))\n# Résultat : 12.0",
        "Que permet import ?",
        listOf("Importer un module", "Supprimer un fichier", "Créer une boucle"),
        0,
        "import permet d'utiliser le contenu d'un module."
    ),

    intermediateLesson(
        "python-i-052",
        "Créer un module personnel",
        "Organiser son code dans plusieurs fichiers.",
        "Tu peux créer un fichier outils.py contenant des fonctions, puis importer ce fichier dans un autre programme avec import outils.",
        "def saluer(nom):\n    return f\"Bonjour {nom}\"",
        "Cette fonction peut être placée dans un fichier outils.py puis importée dans un autre fichier.",
        "Crée une fonction carre(nombre) qui retourne le carré d'un nombre.",
        "def carre(nombre):\n    return nombre ** 2\n\nprint(carre(5))",
        "Comment importe-t-on un module nommé outils ?",
        listOf("import outils", "open outils", "module outils"),
        0,
        "La syntaxe correcte est import outils."
    ),

    intermediateLesson(
        "python-i-053",
        "Les fonctions lambda",
        "Créer de petites fonctions anonymes.",
        "Une fonction lambda est une fonction courte écrite sans utiliser def. Elle peut recevoir plusieurs paramètres mais contient une seule expression.",
        "double = lambda x: x * 2\nprint(double(6))",
        "lambda x représente le paramètre et x * 2 est l'expression retournée.",
        "Crée une lambda qui ajoute 10 à un nombre.",
        "ajouter = lambda x: x + 10\nprint(ajouter(5))",
        "Une lambda contient principalement combien d'expressions ?",
        listOf("Une", "Dix", "Aucune"),
        0,
        "Une lambda contient une seule expression."
    ),

    intermediateLesson(
        "python-i-054",
        "map() et les transformations",
        "Transformer les éléments d'une collection.",
        "map() applique une fonction à chaque élément d'un itérable et retourne un itérateur.",
        "nombres = [1, 2, 3]\nresultat = list(map(lambda x: x * 2, nombres))\nprint(resultat)",
        "Chaque nombre est multiplié par deux. list() transforme le résultat en liste.",
        "Multiplie chaque nombre de [2, 4, 6] par trois avec map().",
        "nombres = [2, 4, 6]\nresultat = list(map(lambda x: x * 3, nombres))\nprint(resultat)",
        "Que fait map() ?",
        listOf("Applique une fonction aux éléments", "Supprime la liste", "Trie automatiquement"),
        0,
        "map() applique une fonction à chaque élément."
    ),

    intermediateLesson(
        "python-i-055",
        "filter() et le filtrage",
        "Sélectionner des éléments selon une condition.",
        "filter() conserve les éléments pour lesquels une fonction retourne True.",
        "nombres = [1, 2, 3, 4, 5, 6]\nresultat = list(filter(lambda x: x % 2 == 0, nombres))\nprint(resultat)",
        "L'expression x % 2 == 0 sélectionne les nombres pairs.",
        "Filtre les nombres supérieurs à 5 dans [2, 6, 8, 3, 10].",
        "nombres = [2, 6, 8, 3, 10]\nresultat = list(filter(lambda x: x > 5, nombres))\nprint(resultat)",
        "Que conserve filter() ?",
        listOf("Les éléments qui satisfont la condition", "Tous les fichiers", "Uniquement les chaînes"),
        0,
        "filter() conserve les éléments qui satisfont la condition."
    ),

    intermediateLesson(
        "python-i-056",
        "Comprendre enumerate()",
        "Obtenir l'index et la valeur d'une collection.",
        "enumerate() permet de parcourir une collection en obtenant simultanément l'index et la valeur de chaque élément.",
        "fruits = [\"pomme\", \"mangue\"]\nfor index, fruit in enumerate(fruits):\n    print(index, fruit)",
        "index contient la position et fruit contient la valeur correspondante.",
        "Affiche l'index et le nom de chaque ville dans une liste.",
        "villes = [\"Lusaka\", \"Kinshasa\", \"Paris\"]\nfor index, ville in enumerate(villes):\n    print(index, ville)",
        "Que retourne enumerate() pendant une boucle ?",
        listOf("Index et valeur", "Uniquement les index", "Uniquement les valeurs"),
        0,
        "enumerate() fournit l'index et la valeur."
    ),

    intermediateLesson(
        "python-i-057",
        "Comprendre any() et all()",
        "Vérifier des conditions dans une collection.",
        "any() retourne True si au moins un élément est vrai. all() retourne True si tous les éléments sont vrais.",
        "notes = [12, 15, 18]\nprint(any(n < 10 for n in notes))\nprint(all(n >= 10 for n in notes))",
        "Le premier résultat est False. Le second est True car toutes les notes sont supérieures ou égales à 10.",
        "Vérifie si tous les nombres de [4, 8, 12] sont positifs avec all().",
        "nombres = [4, 8, 12]\nprint(all(n > 0 for n in nombres))",
        "Quand any() retourne-t-il True ?",
        listOf("Quand au moins un élément est vrai", "Quand tous sont faux", "Uniquement pour les listes vides"),
        0,
        "any() retourne True dès qu'un élément satisfait la condition."
    ),

    intermediateLesson(
        "python-i-058",
        "Les générateurs",
        "Produire des valeurs progressivement avec yield.",
        "Un générateur produit des valeurs une par une. Le mot-clé yield suspend temporairement la fonction et conserve son état.",
        "def compter():\n    yield 1\n    yield 2\n    yield 3\n\nfor n in compter():\n    print(n)",
        "Chaque yield fournit une valeur à la boucle sans construire toute une liste à l'avance.",
        "Crée un générateur qui fournit les nombres 10, 20 et 30.",
        "def nombres():\n    yield 10\n    yield 20\n    yield 30\n\nfor n in nombres():\n    print(n)",
        "Quel mot-clé permet de produire une valeur dans un générateur ?",
        listOf("yield", "return", "break"),
        0,
        "yield produit une valeur et suspend le générateur."
    ),

    intermediateLesson(
        "python-i-059",
        "Les expressions génératrices",
        "Créer des générateurs de manière concise.",
        "Une expression génératrice ressemble à une compréhension de liste, mais utilise des parenthèses et produit les valeurs progressivement.",
        "carres = (x * x for x in range(5))\nfor valeur in carres:\n    print(valeur)",
        "Les parenthèses créent un générateur qui calcule les carrés au fur et à mesure.",
        "Crée un générateur des doubles des nombres de 1 à 5.",
        "doubles = (x * 2 for x in range(1, 6))\nprint(list(doubles))",
        "Quel signe entoure une expression génératrice ?",
        listOf("Des parenthèses", "Des accolades uniquement", "Des guillemets"),
        0,
        "Une expression génératrice utilise des parenthèses."
    ),

    intermediateLesson(
        "python-i-060",
        "Les décorateurs",
        "Modifier le comportement d'une fonction.",
        "Un décorateur est une fonction qui reçoit une autre fonction et retourne généralement une fonction modifiée. Le symbole @ permet de l'appliquer.",
        "def decorateur(fonction):\n    def wrapper():\n        print(\"Début\")\n        fonction()\n        print(\"Fin\")\n    return wrapper\n\n@decorateur\ndef bonjour():\n    print(\"Bonjour\")\n\nbonjour()",
        "Le décorateur ajoute des instructions avant et après l'exécution de bonjour().",
        "Crée un décorateur qui affiche START avant une fonction.",
        "def decorateur(fonction):\n    def wrapper():\n        print(\"START\")\n        fonction()\n    return wrapper\n\n@decorateur\ndef test():\n    print(\"Test exécuté\")\n\ntest()",
        "Quel symbole applique un décorateur ?",
        listOf("@", "#", "$"),
        0,
        "Le symbole @ applique un décorateur."
    ),

    intermediateLesson(
        "python-i-061",
        "Les classes et les méthodes",
        "Organiser les données et comportements dans une classe.",
        "Une classe définit une structure. Une méthode est une fonction définie dans une classe et peut utiliser les attributs de l'objet avec self.",
        "class Voiture:\n    def demarrer(self):\n        print(\"La voiture démarre\")\n\nv = Voiture()\nv.demarrer()",
        "Voiture est la classe. v est un objet et demarrer() est sa méthode.",
        "Crée une classe Animal avec une méthode parler() qui affiche Bonjour.",
        "class Animal:\n    def parler(self):\n        print(\"Bonjour\")\n\na = Animal()\na.parler()",
        "Que représente une méthode ?",
        listOf("Une fonction d'une classe", "Une variable globale obligatoire", "Un fichier"),
        0,
        "Une méthode est une fonction définie dans une classe."
    ),

    intermediateLesson(
        "python-i-062",
        "Les attributs d'instance",
        "Stocker les données propres à chaque objet.",
        "Un attribut d'instance appartient à un objet. Il est souvent initialisé dans __init__ avec self.",
        "class Etudiant:\n    def __init__(self, nom):\n        self.nom = nom\n\ne = Etudiant(\"Amina\")\nprint(e.nom)",
        "__init__ initialise l'objet et self.nom conserve le nom de cet étudiant.",
        "Crée une classe Livre qui conserve son titre.",
        "class Livre:\n    def __init__(self, titre):\n        self.titre = titre\n\nlivre = Livre(\"Python\")\nprint(livre.titre)",
        "Quel mot représente l'objet courant dans une méthode ?",
        listOf("self", "class", "import"),
        0,
        "self représente l'instance actuelle."
    ),

    intermediateLesson(
        "python-i-063",
        "L'héritage",
        "Réutiliser le comportement d'une classe parent.",
        "L'héritage permet à une classe enfant de reprendre les attributs et méthodes d'une classe parent et de les compléter.",
        "class Animal:\n    def parler(self):\n        print(\"Son\")\n\nclass Chien(Animal):\n    pass\n\nc = Chien()\nc.parler()",
        "Chien hérite de Animal. Il peut donc utiliser sa méthode parler().",
        "Crée une classe Chat qui hérite d'Animal.",
        "class Animal:\n    def parler(self):\n        print(\"Son\")\n\nclass Chat(Animal):\n    pass\n\nChat().parler()",
        "Comment indique-t-on la classe parent ?",
        listOf("Entre parenthèses après le nom de la classe enfant", "Avec import", "Avec yield"),
        0,
        "La classe parent est indiquée entre parenthèses."
    ),

    intermediateLesson(
        "python-i-064",
        "Redéfinir une méthode",
        "Personnaliser une méthode héritée.",
        "Une classe enfant peut redéfinir une méthode de son parent en utilisant le même nom. C'est une forme de spécialisation du comportement.",
        "class Animal:\n    def parler(self):\n        print(\"Son\")\n\nclass Chien(Animal):\n    def parler(self):\n        print(\"Wouf\")\n\nChien().parler()",
        "La méthode parler() de Chien remplace le comportement hérité pour les objets Chien.",
        "Redéfinis parler() dans une classe Chat pour afficher Miaou.",
        "class Animal:\n    def parler(self):\n        print(\"Son\")\n\nclass Chat(Animal):\n    def parler(self):\n        print(\"Miaou\")\n\nChat().parler()",
        "Que permet la redéfinition d'une méthode ?",
        listOf("Personnaliser un comportement hérité", "Effacer toutes les classes", "Importer une bibliothèque"),
        0,
        "Elle permet à la classe enfant de personnaliser le comportement."
    ),

    intermediateLesson(
        "python-i-065",
        "Super() et la classe parent",
        "Appeler le constructeur ou les méthodes du parent.",
        "super() donne accès à la classe parent. Il est souvent utilisé dans __init__ pour réutiliser l'initialisation du parent.",
        "class Personne:\n    def __init__(self, nom):\n        self.nom = nom\n\nclass Etudiant(Personne):\n    def __init__(self, nom, classe):\n        super().__init__(nom)\n        self.classe = classe\n\ne = Etudiant(\"Amina\", \"A1\")\nprint(e.nom, e.classe)",
        "super().__init__(nom) appelle le constructeur de Personne avant d'ajouter la classe de l'étudiant.",
        "Crée une classe Employe héritant de Personne et ajoute un attribut poste.",
        "class Personne:\n    def __init__(self, nom):\n        self.nom = nom\n\nclass Employe(Personne):\n    def __init__(self, nom, poste):\n        super().__init__(nom)\n        self.poste = poste\n\ne = Employe(\"Paul\", \"Développeur\")\nprint(e.nom, e.poste)",
        "À quoi sert super() ?",
        listOf("Accéder aux méthodes de la classe parent", "Créer une boucle", "Supprimer un objet"),
        0,
        "super() permet d'appeler les méthodes de la classe parent."
    )
)
