package com.lenge.coder

fun advancedLesson(
    id: String,
    title: String,
    objective: String,
    explanation: String,
    exampleCode: String,
    codeWalkthrough: String,
    exercise: String,
    correction: String,
    question: String,
    answers: List<String>,
    correctAnswerIndex: Int,
    quizExplanation: String
): LearningLesson {
    return LearningLesson(
        id = id,
        title = title,
        objective = objective,
        explanation = explanation,
        exampleCode = exampleCode,
        codeWalkthrough = codeWalkthrough,
        exercise = exercise,
        correction = correction,
        quiz = listOf(
            QuizQuestion(
                question = question,
                answers = answers,
                correctAnswerIndex = correctAnswerIndex,
                explanation = quizExplanation
            )
        )
    )
}

fun pythonAdvancedLessonsPart1(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-a-001",
        "Découvrir les décorateurs",
        "Comprendre comment ajouter un comportement à une fonction sans modifier son code.",
        "Un décorateur est une fonction qui reçoit une autre fonction et retourne une fonction améliorée. Il est souvent utilisé pour mesurer le temps, vérifier des permissions ou enregistrer des événements.",
        """
def afficher_message():
    print("Bonjour !")

def decorateur(fonction):
    def wrapper():
        print("Début de l'exécution")
        fonction()
        print("Fin de l'exécution")
    return wrapper

@decorateur
def saluer():
    print("Bienvenue dans Python")

saluer()
""".trimIndent(),
        "Le symbole @decorateur applique le décorateur à saluer. Quand saluer() est appelée, wrapper() s'exécute, affiche un message, appelle la fonction originale puis affiche le message final.",
        "Crée un décorateur qui affiche « Préparation » avant une fonction qui affiche « Apprentissage en cours ».",
        """
def preparer(fonction):
    def wrapper():
        print("Préparation")
        fonction()
    return wrapper

@preparer
def apprendre():
    print("Apprentissage en cours")

apprendre()
""".trimIndent(),
        "Quel est le rôle principal d'un décorateur ?",
        listOf("Supprimer une fonction", "Ajouter un comportement à une fonction", "Créer une classe automatiquement", "Convertir une liste"),
        1,
        "Un décorateur enveloppe une fonction pour modifier ou compléter son comportement."
    ),

    advancedLesson(
        "python-a-002",
        "Les décorateurs avec paramètres",
        "Créer des décorateurs capables de fonctionner avec des fonctions qui reçoivent des arguments.",
        "Pour rendre un décorateur polyvalent, on utilise généralement *args et **kwargs. Ils permettent de transmettre les arguments positionnels et nommés à la fonction originale.",
        """
def journaliser(fonction):
    def wrapper(*args, **kwargs):
        print("Fonction appelée")
        resultat = fonction(*args, **kwargs)
        print("Fonction terminée")
        return resultat
    return wrapper

@journaliser
def addition(a, b):
    return a + b

print(addition(5, 7))
""".trimIndent(),
        "wrapper(*args, **kwargs) accepte différents arguments. La fonction originale est appelée avec ces mêmes arguments. Son résultat est conservé dans resultat puis retourné.",
        "Écris un décorateur qui affiche « Calcul effectué » avant une fonction multiplier(a, b), puis retourne le produit.",
        """
def annoncer(fonction):
    def wrapper(*args, **kwargs):
        print("Calcul effectué")
        return fonction(*args, **kwargs)
    return wrapper

@annoncer
def multiplier(a, b):
    return a * b

print(multiplier(4, 6))
""".trimIndent(),
        "À quoi servent *args et **kwargs dans ce décorateur ?",
        listOf("À supprimer les arguments", "À accepter plusieurs types d'arguments", "À arrêter la fonction", "À transformer les arguments en chaînes"),
        1,
        "*args collecte les arguments positionnels et **kwargs les arguments nommés."
    ),

    advancedLesson(
        "python-a-003",
        "Les générateurs avec yield",
        "Produire des valeurs progressivement sans construire toute une liste en mémoire.",
        "Un générateur est une fonction qui utilise yield au lieu de retourner toutes les valeurs avec return. Chaque appel à next() reprend l'exécution à l'endroit où elle s'était arrêtée.",
        """
def compter(jusqua):
    nombre = 1
    while nombre <= jusqua:
        yield nombre
        nombre += 1

for valeur in compter(4):
    print(valeur)
""".trimIndent(),
        "La fonction compter produit une valeur avec yield, puis suspend son exécution. La boucle for demande les valeurs suivantes jusqu'à la fin.",
        "Crée un générateur nombres_pairs(limite) qui produit les nombres pairs de 2 jusqu'à la limite incluse.",
        """
def nombres_pairs(limite):
    nombre = 2
    while nombre <= limite:
        yield nombre
        nombre += 2

for valeur in nombres_pairs(10):
    print(valeur)
""".trimIndent(),
        "Quelle différence importante existe entre yield et return ?",
        listOf("yield suspend et reprend la fonction", "yield ferme toujours Python", "return crée une boucle", "Il n'existe aucune différence"),
        0,
        "yield produit une valeur et suspend le générateur. L'exécution peut reprendre ensuite."
    ),

    advancedLesson(
        "python-a-004",
        "Comprendre les expressions génératrices",
        "Utiliser une syntaxe compacte pour créer un générateur.",
        "Une expression génératrice ressemble à une compréhension de liste, mais utilise des parenthèses. Elle calcule les éléments à la demande, ce qui peut économiser de la mémoire.",
        """
carres = (nombre ** 2 for nombre in range(1, 6))

for valeur in carres:
    print(valeur)
""".trimIndent(),
        "L'expression entre parenthèses ne crée pas immédiatement une liste complète. Chaque carré est calculé lorsque la boucle demande la valeur suivante.",
        "Crée une expression génératrice qui produit le double des nombres de 1 à 5, puis affiche ses valeurs.",
        """
doubles = (nombre * 2 for nombre in range(1, 6))

for valeur in doubles:
    print(valeur)
""".trimIndent(),
        "Quel est l'avantage courant d'une expression génératrice ?",
        listOf("Elle utilise toujours plus de mémoire", "Elle produit les valeurs à la demande", "Elle supprime les nombres", "Elle remplace les classes"),
        1,
        "Les valeurs sont calculées progressivement, ce qui limite souvent l'utilisation de mémoire."
    ),

    advancedLesson(
        "python-a-005",
        "Créer un itérateur personnalisé",
        "Comprendre le protocole d'itération avec __iter__ et __next__.",
        "Un objet itérable peut fournir un itérateur. Un itérateur personnalisé définit __iter__() et __next__(). Quand il n'y a plus de valeur, __next__() déclenche StopIteration.",
        """
class Compteur:
    def __init__(self, limite):
        self.limite = limite
        self.actuel = 0

    def __iter__(self):
        return self

    def __next__(self):
        if self.actuel >= self.limite:
            raise StopIteration
        self.actuel += 1
        return self.actuel

for nombre in Compteur(3):
    print(nombre)
""".trimIndent(),
        "__iter__ retourne l'objet itérateur. __next__ fournit la prochaine valeur. Lorsque la limite est atteinte, StopIteration indique que l'itération est terminée.",
        "Crée une classe CompteurDescendant qui produit 3, 2, 1 puis s'arrête.",
        """
class CompteurDescendant:
    def __init__(self, depart):
        self.actuel = depart

    def __iter__(self):
        return self

    def __next__(self):
        if self.actuel <= 0:
            raise StopIteration
        valeur = self.actuel
        self.actuel -= 1
        return valeur

for nombre in CompteurDescendant(3):
    print(nombre)
""".trimIndent(),
        "Quelle exception marque la fin normale d'un itérateur ?",
        listOf("ValueError", "IndexError", "StopIteration", "TypeError"),
        2,
        "StopIteration indique qu'un itérateur ne possède plus de valeur à fournir."
    ),

    advancedLesson(
        "python-a-006",
        "Les gestionnaires de contexte",
        "Gérer automatiquement l'ouverture et la fermeture de ressources.",
        "Un gestionnaire de contexte organise une opération qui nécessite une préparation et un nettoyage. L'instruction with est couramment utilisée pour les fichiers, les connexions et les verrous.",
        """
with open("notes.txt", "w", encoding="utf-8") as fichier:
    fichier.write("Mon apprentissage Python")

print("Le fichier est fermé automatiquement.")
""".trimIndent(),
        "with ouvre le fichier et garantit sa fermeture à la sortie du bloc, même si une erreur se produit pendant l'opération.",
        "Écris dans un fichier resultat.txt la phrase « Python avancé », en utilisant with.",
        """
with open("resultat.txt", "w", encoding="utf-8") as fichier:
    fichier.write("Python avancé")

print("Écriture terminée")
""".trimIndent(),
        "Pourquoi utiliser with pour manipuler un fichier ?",
        listOf("Pour éviter de fermer le fichier", "Pour gérer automatiquement le nettoyage de la ressource", "Pour supprimer le fichier", "Pour empêcher toute erreur"),
        1,
        "Le gestionnaire de contexte s'occupe de libérer correctement la ressource à la fin du bloc."
    ),

    advancedLesson(
        "python-a-007",
        "Créer un gestionnaire de contexte",
        "Définir soi-même le comportement de with avec une classe.",
        "Une classe gestionnaire de contexte définit __enter__() et __exit__(). La première méthode prépare et retourne une valeur utilisable dans le bloc. La seconde réalise le nettoyage.",
        """
class Session:
    def __enter__(self):
        print("Session ouverte")
        return self

    def __exit__(self, type_erreur, erreur, trace):
        print("Session fermée")
        return False

with Session():
    print("Travail en cours")
""".trimIndent(),
        "__enter__ est appelé au début du bloc with. __exit__ est appelé à sa sortie. Retourner False signifie qu'une éventuelle exception n'est pas supprimée.",
        "Crée une classe Connexion qui affiche « Connexion établie » à l'entrée et « Connexion terminée » à la sortie.",
        """
class Connexion:
    def __enter__(self):
        print("Connexion établie")
        return self

    def __exit__(self, type_erreur, erreur, trace):
        print("Connexion terminée")
        return False

with Connexion():
    print("Utilisation du service")
""".trimIndent(),
        "Quelle méthode est appelée au début du bloc with ?",
        listOf("__exit__", "__start__", "__enter__", "__init_context__"),
        2,
        "__enter__ est appelée lorsque l'exécution entre dans le bloc with."
    ),

    advancedLesson(
        "python-a-008",
        "Les expressions lambda avancées",
        "Créer de petites fonctions anonymes et les utiliser avec des fonctions de traitement.",
        "Une fonction lambda est une fonction courte écrite sur une seule expression. Elle est pratique avec sorted(), map() et filter(), mais une fonction def reste préférable pour une logique complexe.",
        """
etudiants = [
    {"nom": "Amina", "note": 15},
    {"nom": "David", "note": 12},
    {"nom": "Sarah", "note": 18}
]

classement = sorted(
    etudiants,
    key=lambda etudiant: etudiant["note"],
    reverse=True
)

for etudiant in classement:
    print(etudiant["nom"], etudiant["note"])
""".trimIndent(),
        "key=lambda etudiant: etudiant[\"note\"] indique à sorted quelle valeur utiliser pour comparer les étudiants. reverse=True classe les notes de la plus grande à la plus petite.",
        "Trie une liste de dictionnaires de produits par prix croissant en utilisant lambda.",
        """
produits = [
    {"nom": "Clavier", "prix": 25},
    {"nom": "Souris", "prix": 10},
    {"nom": "Écran", "prix": 120}
]

tries = sorted(produits, key=lambda produit: produit["prix"])

for produit in tries:
    print(produit["nom"], produit["prix"])
""".trimIndent(),
        "Quel est le rôle du paramètre key dans sorted() ?",
        listOf("Choisir la valeur utilisée pour le tri", "Supprimer les doublons", "Arrêter le tri", "Convertir la liste en dictionnaire"),
        0,
        "key fournit une fonction qui détermine la valeur de comparaison de chaque élément."
    ),

    advancedLesson(
        "python-a-009",
        "Comprendre les closures",
        "Créer une fonction qui conserve des variables de son environnement extérieur.",
        "Une closure est une fonction intérieure qui continue d'accéder à des variables définies dans la fonction extérieure, même après la fin de cette dernière. Le mot-clé nonlocal permet de modifier une variable de la fonction extérieure.",
        """
def creer_compteur():
    total = 0

    def incrementer():
        nonlocal total
        total += 1
        return total

    return incrementer

compteur = creer_compteur()

print(compteur())
print(compteur())
print(compteur())
""".trimIndent(),
        "creer_compteur crée total et retourne incrementer. La fonction retournée conserve l'accès à total. nonlocal permet de modifier cette variable extérieure.",
        "Crée une fonction creer_solde() qui retourne une fonction ajouter(montant). Chaque appel doit augmenter et retourner le solde conservé.",
        """
def creer_solde():
    solde = 0

    def ajouter(montant):
        nonlocal solde
        solde += montant
        return solde

    return ajouter

ajouter = creer_solde()
print(ajouter(100))
print(ajouter(50))
""".trimIndent(),
        "Pourquoi une closure est-elle utile ?",
        listOf("Elle conserve l'accès à des variables de son environnement", "Elle efface les fonctions", "Elle remplace les boucles", "Elle interdit les paramètres"),
        0,
        "Une closure conserve l'accès aux variables capturées dans son environnement lexical."
    ),

    advancedLesson(
        "python-a-010",
        "Les annotations de types",
        "Documenter les types attendus et les résultats des fonctions.",
        "Les annotations de types indiquent les types attendus pour les paramètres et les valeurs retournées. Elles améliorent la lisibilité et aident les outils d'analyse, mais Python ne les impose pas automatiquement à l'exécution.",
        """
def calculer_moyenne(notes: list[float]) -> float:
    if not notes:
        return 0.0
    return sum(notes) / len(notes)

resultat: float = calculer_moyenne([12.0, 15.0, 18.0])
print(resultat)
""".trimIndent(),
        "list[float] indique une liste de nombres décimaux. -> float indique que la fonction annonce retourner un nombre décimal.",
        "Écris une fonction presenter(nom: str, age: int) -> str qui retourne une phrase présentant une personne.",
        """
def presenter(nom: str, age: int) -> str:
    return f"{nom} a {age} ans."

message: str = presenter("Amina", 22)
print(message)
""".trimIndent(),
        "Les annotations de types empêchent-elles automatiquement toutes les mauvaises valeurs à l'exécution ?",
        listOf("Oui, toujours", "Non, elles servent surtout à documenter et analyser le code", "Elles arrêtent Python", "Elles remplacent les tests"),
        1,
        "Python n'impose pas automatiquement les annotations de types. Des outils externes peuvent les vérifier."
    )
)
