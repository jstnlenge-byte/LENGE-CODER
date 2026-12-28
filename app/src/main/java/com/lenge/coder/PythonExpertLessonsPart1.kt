package com.lenge.coder

fun pythonExpertLessonsPart1() = listOf(

    advancedLesson(
        id = "python-e-001",
        title = "Le modèle de données Python",
        objective = "Comprendre comment Python utilise les méthodes spéciales.",
        explanation = "Le modèle de données Python permet aux objets de définir leur comportement avec des méthodes spéciales appelées méthodes magiques ou dunder methods. Par exemple, __str__ contrôle l'affichage d'un objet et __len__ définit sa longueur.",
        exampleCode = """
class Livre:
    def __init__(self, titre):
        self.titre = titre

    def __str__(self):
        return f"Livre : {self.titre}"

livre = Livre("Python Expert")
print(livre)
""".trimIndent(),
        codeWalkthrough = "__init__ initialise l'objet. __str__ définit le texte affiché lorsque print() reçoit cet objet.",
        exercise = "Crée une classe Produit avec un attribut nom et une méthode __str__ qui affiche le nom du produit.",
        correction = """
class Produit:
    def __init__(self, nom):
        self.nom = nom

    def __str__(self):
        return f"Produit : {self.nom}"

article = Produit("Ordinateur")
print(article)
""".trimIndent(),
        question = "Quelle méthode spéciale contrôle l'affichage d'un objet avec print() ?",
        answers = listOf("__init__", "__str__", "__len__", "__add__"),
        correctAnswerIndex = 1,
        quizExplanation = "__str__ retourne la représentation textuelle destinée à l'affichage."
    ),

    advancedLesson(
        id = "python-e-002",
        title = "Créer des itérateurs personnalisés",
        objective = "Construire un objet capable de fournir des valeurs une par une.",
        explanation = "Un itérateur personnalisé implémente __iter__ et __next__. __iter__ retourne l'itérateur et __next__ fournit la prochaine valeur. Lorsque les valeurs sont épuisées, il faut lever StopIteration.",
        exampleCode = """
class Compteur:
    def __init__(self, limite):
        self.valeur = 0
        self.limite = limite

    def __iter__(self):
        return self

    def __next__(self):
        if self.valeur >= self.limite:
            raise StopIteration
        self.valeur += 1
        return self.valeur

for nombre in Compteur(3):
    print(nombre)
""".trimIndent(),
        codeWalkthrough = "L'itération commence à 1. Chaque appel à next() augmente la valeur. StopIteration termine la boucle.",
        exercise = "Crée un itérateur qui renvoie les nombres pairs de 2 jusqu'à 10.",
        correction = """
class NombresPairs:
    def __init__(self):
        self.valeur = 0

    def __iter__(self):
        return self

    def __next__(self):
        self.valeur += 2
        if self.valeur > 10:
            raise StopIteration
        return self.valeur

for n in NombresPairs():
    print(n)
""".trimIndent(),
        question = "Quelle exception termine normalement un itérateur ?",
        answers = listOf("ValueError", "IndexError", "StopIteration", "TypeError"),
        correctAnswerIndex = 2,
        quizExplanation = "StopIteration indique que l'itérateur n'a plus de valeur à fournir."
    ),

    advancedLesson(
        id = "python-e-003",
        title = "Les générateurs avec yield",
        objective = "Produire des valeurs progressivement sans construire une liste complète.",
        explanation = "Un générateur est une fonction qui utilise yield. Chaque appel à next() reprend son exécution là où elle s'était arrêtée. Cette technique économise la mémoire pour de grandes séquences.",
        exampleCode = """
def compter(limite):
    nombre = 1
    while nombre <= limite:
        yield nombre
        nombre += 1

for valeur in compter(3):
    print(valeur)
""".trimIndent(),
        codeWalkthrough = "yield renvoie une valeur et suspend temporairement la fonction. L'exécution reprend à l'itération suivante.",
        exercise = "Écris un générateur qui produit les carrés des nombres de 1 à 5.",
        correction = """
def carres():
    for nombre in range(1, 6):
        yield nombre ** 2

for resultat in carres():
    print(resultat)
""".trimIndent(),
        question = "Quel mot-clé permet de produire une valeur dans un générateur ?",
        answers = listOf("return", "yield", "async", "pass"),
        correctAnswerIndex = 1,
        quizExplanation = "yield produit une valeur tout en conservant l'état de la fonction."
    ),

    advancedLesson(
        id = "python-e-004",
        title = "Les expressions génératrices",
        objective = "Utiliser une évaluation paresseuse pour traiter de grandes données.",
        explanation = "Une expression génératrice ressemble à une compréhension de liste, mais utilise des parenthèses. Elle ne construit pas immédiatement toute la collection : les valeurs sont calculées à la demande.",
        exampleCode = """
nombres = (x * x for x in range(1, 6))

print(next(nombres))
print(next(nombres))
print(sum(nombres))
""".trimIndent(),
        codeWalkthrough = "Les deux premiers appels à next() consomment deux valeurs. sum() additionne ensuite les valeurs restantes.",
        exercise = "Crée une expression génératrice qui produit les cubes de 1 à 4, puis calcule leur somme.",
        correction = """
cubes = (x ** 3 for x in range(1, 5))
total = sum(cubes)
print(total)
""".trimIndent(),
        question = "Quel est le principal avantage d'une expression génératrice ?",
        answers = listOf("Elle trie les données", "Elle économise la mémoire", "Elle crée une classe", "Elle remplace les dictionnaires"),
        correctAnswerIndex = 1,
        quizExplanation = "Les valeurs sont calculées progressivement au lieu d'être toutes stockées."
    ),

    advancedLesson(
        id = "python-e-005",
        title = "Les décorateurs avancés",
        objective = "Modifier le comportement d'une fonction sans changer son code interne.",
        explanation = "Un décorateur reçoit une fonction et retourne généralement une nouvelle fonction. Il permet d'ajouter des comportements comme la journalisation, la mesure du temps ou la vérification des accès.",
        exampleCode = """
from functools import wraps

def journaliser(fonction):
    @wraps(fonction)
    def wrapper(*args, **kwargs):
        print("Début")
        resultat = fonction(*args, **kwargs)
        print("Fin")
        return resultat
    return wrapper

@journaliser
def saluer(nom):
    return f"Bonjour {nom}"

print(saluer("Justin"))
""".trimIndent(),
        codeWalkthrough = "Le décorateur enveloppe saluer(). wrapper exécute les messages avant et après l'appel original.",
        exercise = "Crée un décorateur qui affiche le nom de la fonction avant de l'exécuter.",
        correction = """
from functools import wraps

def afficher_nom(fonction):
    @wraps(fonction)
    def wrapper(*args, **kwargs):
        print(fonction.__name__)
        return fonction(*args, **kwargs)
    return wrapper

@afficher_nom
def calculer():
    return 10 + 5

print(calculer())
""".trimIndent(),
        question = "Quel symbole applique un décorateur à une fonction ?",
        answers = listOf("#", "@", "$", "&"),
        correctAnswerIndex = 1,
        quizExplanation = "Le symbole @ place un décorateur au-dessus de la définition d'une fonction."
    ),

    advancedLesson(
        id = "python-e-006",
        title = "Les fermetures et nonlocal",
        objective = "Comprendre comment une fonction interne conserve les variables de son environnement.",
        explanation = "Une fermeture est une fonction qui se souvient des variables de la fonction externe même après la fin de celle-ci. nonlocal permet de modifier une variable définie dans la fonction englobante.",
        exampleCode = """
def creer_compteur():
    valeur = 0

    def incrementer():
        nonlocal valeur
        valeur += 1
        return valeur

    return incrementer

compteur = creer_compteur()
print(compteur())
print(compteur())
""".trimIndent(),
        codeWalkthrough = "La fonction interne conserve valeur. nonlocal autorise sa modification au lieu de créer une variable locale.",
        exercise = "Crée une fermeture qui mémorise un solde et permet de lui ajouter de l'argent.",
        correction = """
def creer_solde(initial):
    solde = initial

    def ajouter(montant):
        nonlocal solde
        solde += montant
        return solde

    return ajouter

compte = creer_solde(100)
print(compte(50))
""".trimIndent(),
        question = "À quoi sert nonlocal ?",
        answers = listOf("À créer une classe", "À modifier une variable d'une fonction englobante", "À arrêter une boucle", "À importer un module"),
        correctAnswerIndex = 1,
        quizExplanation = "nonlocal référence une variable située dans une portée de fonction extérieure."
    ),

    advancedLesson(
        id = "python-e-007",
        title = "Créer un gestionnaire de contexte",
        objective = "Gérer automatiquement l'ouverture et la fermeture d'une ressource.",
        explanation = "Un gestionnaire de contexte personnalisé implémente __enter__ et __exit__. Il est utilisé avec with pour garantir le nettoyage d'une ressource, même lorsqu'une erreur survient.",
        exampleCode = """
class Ressource:
    def __enter__(self):
        print("Ressource ouverte")
        return self

    def __exit__(self, exc_type, exc, tb):
        print("Ressource fermée")

with Ressource():
    print("Travail en cours")
""".trimIndent(),
        codeWalkthrough = "__enter__ est exécuté au début du bloc with. __exit__ est exécuté à sa sortie.",
        exercise = "Crée un gestionnaire de contexte qui affiche début et fin autour d'un bloc with.",
        correction = """
class Session:
    def __enter__(self):
        print("Début")
        return self

    def __exit__(self, exc_type, exc, tb):
        print("Fin")

with Session():
    print("Traitement")
""".trimIndent(),
        question = "Quelle méthode est appelée à la sortie d'un bloc with ?",
        answers = listOf("__start__", "__exit__", "__close__", "__stop__"),
        correctAnswerIndex = 1,
        quizExplanation = "__exit__ effectue le nettoyage à la fin du bloc with."
    ),

    advancedLesson(
        id = "python-e-008",
        title = "contextlib et contextmanager",
        objective = "Créer simplement un gestionnaire de contexte avec un générateur.",
        explanation = "Le décorateur contextmanager du module contextlib transforme un générateur en gestionnaire de contexte. Le code avant yield prépare la ressource et le code après yield réalise le nettoyage.",
        exampleCode = """
from contextlib import contextmanager

@contextmanager
def session():
    print("Ouverture")
    try:
        yield "session active"
    finally:
        print("Fermeture")

with session() as valeur:
    print(valeur)
""".trimIndent(),
        codeWalkthrough = "Le bloc avant yield prépare la session. Le bloc finally garantit le nettoyage après le bloc with.",
        exercise = "Crée un gestionnaire contextmanager qui affiche ouverture puis fermeture.",
        correction = """
from contextlib import contextmanager

@contextmanager
def connexion():
    print("Ouverture")
    try:
        yield
    finally:
        print("Fermeture")

with connexion():
    print("Connexion utilisée")
""".trimIndent(),
        question = "Quel décorateur transforme un générateur en gestionnaire de contexte ?",
        answers = listOf("@property", "@contextmanager", "@staticmethod", "@dataclass"),
        correctAnswerIndex = 1,
        quizExplanation = "contextmanager appartient au module contextlib."
    ),

    advancedLesson(
        id = "python-e-009",
        title = "Les descripteurs Python",
        objective = "Contrôler l'accès aux attributs d'une classe.",
        explanation = "Un descripteur est un objet qui définit __get__, __set__ ou __delete__. Il permet de contrôler la lecture, l'écriture et la suppression d'un attribut.",
        exampleCode = """
class Positif:
    def __get__(self, instance, owner):
        return instance._valeur

    def __set__(self, instance, valeur):
        if valeur < 0:
            raise ValueError("Valeur négative")
        instance._valeur = valeur

class Produit:
    prix = Positif()

p = Produit()
p.prix = 25
print(p.prix)
""".trimIndent(),
        codeWalkthrough = "L'affectation p.prix = 25 appelle __set__. La lecture p.prix appelle __get__.",
        exercise = "Crée un descripteur qui refuse les âges négatifs.",
        correction = """
class Age:
    def __get__(self, instance, owner):
        return instance._age

    def __set__(self, instance, valeur):
        if valeur < 0:
            raise ValueError("Âge invalide")
        instance._age = valeur

class Personne:
    age = Age()

personne = Personne()
personne.age = 20
print(personne.age)
""".trimIndent(),
        question = "Quelle méthode d'un descripteur contrôle l'affectation ?",
        answers = listOf("__get__", "__set__", "__str__", "__iter__"),
        correctAnswerIndex = 1,
        quizExplanation = "__set__ intervient lors de l'affectation d'une valeur."
    ),

    advancedLesson(
        id = "python-e-010",
        title = "Les métaclasses et type",
        objective = "Découvrir comment Python construit les classes.",
        explanation = "Une métaclasse est une classe dont les instances sont des classes. Par défaut, Python utilise type pour construire les classes. Les métaclasses personnalisées permettent de contrôler leur création.",
        exampleCode = """
class Meta(type):
    def __new__(metacls, nom, bases, espace):
        print("Création :", nom)
        return super().__new__(metacls, nom, bases, espace)

class Exemple(metaclass=Meta):
    pass
""".trimIndent(),
        codeWalkthrough = "Meta hérite de type. Sa méthode __new__ est appelée lorsque Python construit Exemple.",
        exercise = "Crée une métaclasse qui affiche le nom de chaque classe construite avec elle.",
        correction = """
class MaMeta(type):
    def __new__(meta, nom, bases, espace):
        print("Classe créée :", nom)
        return super().__new__(meta, nom, bases, espace)

class Client(metaclass=MaMeta):
    pass
""".trimIndent(),
        question = "Quelle est la métaclasse par défaut des classes Python ?",
        answers = listOf("object", "type", "class", "super"),
        correctAnswerIndex = 1,
        quizExplanation = "type est utilisée par défaut pour construire les classes Python."
    ),

    advancedLesson(
        id = "python-e-011",
        title = "Ordre de résolution des méthodes (MRO)",
        objective = "Comprendre comment Python recherche une méthode dans l'héritage multiple.",
        explanation = "Le MRO définit l'ordre dans lequel Python recherche les attributs et méthodes d'une classe. Python utilise l'algorithme de linéarisation C3. La propriété __mro__ permet d'inspecter cet ordre.",
        exampleCode = """
class A:
    def parler(self):
        print("A")

class B(A):
    pass

class C(A):
    pass

class D(B, C):
    pass

print(D.__mro__)
D().parler()
""".trimIndent(),
        codeWalkthrough = "D hérite de B et C. Python suit l'ordre MRO pour trouver parler(), en poursuivant ensuite vers A.",
        exercise = "Crée trois classes avec héritage multiple et affiche le MRO de la dernière classe.",
        correction = """
class Animal:
    pass

class Volant(Animal):
    pass

class Nageur(Animal):
    pass

class Canard(Volant, Nageur):
    pass

print(Canard.__mro__)
""".trimIndent(),
        question = "Quel attribut permet d'inspecter l'ordre MRO ?",
        answers = listOf("__bases__", "__mro__", "__dict__", "__name__"),
        correctAnswerIndex = 1,
        quizExplanation = "__mro__ contient la séquence de résolution des méthodes."
    ),

    advancedLesson(
        id = "python-e-012",
        title = "Les classes abstraites",
        objective = "Définir des contrats que les classes dérivées doivent respecter.",
        explanation = "Le module abc fournit ABC et abstractmethod. Une classe abstraite peut définir des méthodes obligatoires que ses sous-classes concrètes doivent implémenter.",
        exampleCode = """
from abc import ABC, abstractmethod

class Forme(ABC):
    @abstractmethod
    def aire(self):
        pass

class Carre(Forme):
    def __init__(self, cote):
        self.cote = cote

    def aire(self):
        return self.cote ** 2

print(Carre(4).aire())
""".trimIndent(),
        codeWalkthrough = "Forme définit le contrat aire(). Carre fournit son implémentation et peut alors être instanciée.",
        exercise = "Crée une classe abstraite Paiement avec une méthode payer(), puis une classe Carte qui l'implémente.",
        correction = """
from abc import ABC, abstractmethod

class Paiement(ABC):
    @abstractmethod
    def payer(self, montant):
        pass

class Carte(Paiement):
    def payer(self, montant):
        return f"Paiement de {montant} effectué"

print(Carte().payer(100))
""".trimIndent(),
        question = "Quel décorateur marque une méthode abstraite ?",
        answers = listOf("@property", "@abstractmethod", "@classmethod", "@override"),
        correctAnswerIndex = 1,
        quizExplanation = "@abstractmethod marque une méthode qui doit être implémentée."
    ),

    advancedLesson(
        id = "python-e-013",
        title = "Les génériques avec TypeVar",
        objective = "Écrire des fonctions réutilisables avec des types paramétrés.",
        explanation = "Le module typing permet de déclarer des types génériques. TypeVar représente un type qui sera déterminé par les valeurs utilisées. Les annotations aident les outils d'analyse statique et les développeurs.",
        exampleCode = """
from typing import TypeVar

T = TypeVar("T")

def premier(elements: list[T]) -> T:
    return elements[0]

print(premier([10, 20, 30]))
print(premier(["a", "b"]))
""".trimIndent(),
        codeWalkthrough = "T représente le type des éléments. La fonction peut travailler avec plusieurs types sans perdre l'information de typage.",
        exercise = "Écris une fonction générique identite() qui retourne la valeur reçue avec son type.",
        correction = """
from typing import TypeVar

T = TypeVar("T")

def identite(valeur: T) -> T:
    return valeur

print(identite(42))
print(identite("Python"))
""".trimIndent(),
        question = "À quoi sert TypeVar ?",
        answers = listOf("À créer une boucle", "À représenter un type générique", "À ouvrir un fichier", "À déclarer une exception"),
        correctAnswerIndex = 1,
        quizExplanation = "TypeVar permet de représenter un type paramétré dans les annotations."
    ),

    advancedLesson(
        id = "python-e-014",
        title = "Callable et ParamSpec",
        objective = "Décrire précisément les fonctions utilisées comme paramètres.",
        explanation = "Callable décrit un objet appelable. ParamSpec permet de conserver la signature des paramètres d'une fonction, notamment dans les décorateurs avancés.",
        exampleCode = """
from typing import Callable

def executer(action: Callable[[int], int], valeur: int) -> int:
    return action(valeur)

def doubler(nombre: int) -> int:
    return nombre * 2

print(executer(doubler, 5))
""".trimIndent(),
        codeWalkthrough = "Callable[[int], int] indique une fonction qui reçoit un entier et retourne un entier.",
        exercise = "Écris une fonction appliquer() qui reçoit une fonction de transformation et une valeur entière.",
        correction = """
from typing import Callable

def appliquer(
    fonction: Callable[[int], int],
    valeur: int
) -> int:
    return fonction(valeur)

print(appliquer(lambda x: x + 10, 5))
""".trimIndent(),
        question = "Que décrit Callable[[int], str] ?",
        answers = listOf("Une liste d'entiers", "Une fonction recevant un entier et retournant une chaîne", "Une classe abstraite", "Un dictionnaire"),
        correctAnswerIndex = 1,
        quizExplanation = "Callable décrit la signature d'un objet que l'on peut appeler."
    ),

    advancedLesson(
        id = "python-e-015",
        title = "Le pattern matching avancé",
        objective = "Structurer des décisions complexes avec match et case.",
        explanation = "Le pattern matching structurel, introduit dans Python 3.10, permet de comparer des valeurs et de décomposer des séquences, dictionnaires et objets. Il peut aussi utiliser des gardes avec if.",
        exampleCode = """
def traiter(message):
    match message:
        case {"type": "texte", "contenu": contenu}:
            return f"Texte : {contenu}"
        case {"type": "erreur", "code": code} if code >= 500:
            return "Erreur serveur"
        case _:
            return "Message inconnu"

print(traiter({"type": "texte", "contenu": "Bonjour"}))
""".trimIndent(),
        codeWalkthrough = "Chaque case décrit une structure. Une garde if ajoute une condition au motif. _ correspond au cas général.",
        exercise = "Utilise match pour reconnaître un tuple représentant une opération : addition ou multiplication.",
        correction = """
def calculer(operation):
    match operation:
        case ("addition", a, b):
            return a + b
        case ("multiplication", a, b):
            return a * b
        case _:
            return None

print(calculer(("addition", 4, 5)))
""".trimIndent(),
        question = "Quel motif correspond à tous les cas restants ?",
        answers = listOf("case None", "case _", "case else", "default"),
        correctAnswerIndex = 1,
        quizExplanation = "case _ est le motif générique qui correspond à toute valeur."
    ),

    advancedLesson(
        id = "python-e-016",
        title = "Le chaînage des exceptions",
        objective = "Préserver la cause d'une erreur lors de sa transformation.",
        explanation = "raise ... from permet de lever une exception en indiquant explicitement son origine. Cela conserve le contexte technique et facilite le diagnostic.",
        exampleCode = """
def lire_age(valeur):
    try:
        return int(valeur)
    except ValueError as erreur:
        raise ValueError("Âge invalide") from erreur

try:
    lire_age("abc")
except ValueError as erreur:
    print(erreur)
    print("Cause :", erreur.__cause__)
""".trimIndent(),
        codeWalkthrough = "La conversion déclenche une ValueError. Une nouvelle ValueError est levée avec from pour conserver la cause initiale.",
        exercise = "Transforme une erreur de conversion en une exception personnalisée ConversionImpossible en conservant sa cause.",
        correction = """
class ConversionImpossible(Exception):
    pass

def convertir(valeur):
    try:
        return int(valeur)
    except ValueError as erreur:
        raise ConversionImpossible("Conversion impossible") from erreur

try:
    convertir("abc")
except ConversionImpossible as erreur:
    print(erreur)
    print(erreur.__cause__)
""".trimIndent(),
        question = "Quel mot-clé permet de préciser la cause d'une exception ?",
        answers = listOf("because", "from", "cause", "origin"),
        correctAnswerIndex = 1,
        quizExplanation = "raise NouvelleErreur from ancienneErreur conserve le chaînage explicite."
    ),

    advancedLesson(
        id = "python-e-017",
        title = "Dataclasses avancées",
        objective = "Créer des classes de données immuables et optimisées.",
        explanation = "dataclass automatise plusieurs méthodes des classes de données. frozen=True empêche les modifications après création. slots=True utilise des emplacements définis pour les attributs et peut réduire la mémoire utilisée.",
        exampleCode = """
from dataclasses import dataclass

@dataclass(frozen=True, slots=True)
class Coordonnees:
    x: float
    y: float

point = Coordonnees(2, 4)
print(point)
""".trimIndent(),
        codeWalkthrough = "dataclass génère notamment __init__ et __repr__. frozen empêche la modification des champs et slots définit les emplacements.",
        exercise = "Crée une dataclass immuable Produit avec nom et prix.",
        correction = """
from dataclasses import dataclass

@dataclass(frozen=True, slots=True)
class Produit:
    nom: str
    prix: float

article = Produit("Clavier", 25.5)
print(article)
""".trimIndent(),
        question = "Quel paramètre rend une dataclass immuable ?",
        answers = listOf("slots=True", "frozen=True", "order=True", "init=True"),
        correctAnswerIndex = 1,
        quizExplanation = "frozen=True empêche la réaffectation des attributs d'une instance."
    ),

    advancedLesson(
        id = "python-e-018",
        title = "Les énumérations avancées",
        objective = "Représenter un ensemble de valeurs constantes et nommées.",
        explanation = "Le module enum permet de créer des énumérations. Enum associe des noms à des valeurs. IntEnum permet aussi de comparer les membres avec des entiers, ce qui doit être utilisé avec discernement.",
        exampleCode = """
from enum import Enum

class Statut(Enum):
    EN_ATTENTE = "attente"
    VALIDE = "valide"
    REFUSE = "refuse"

commande = Statut.VALIDE
print(commande.name)
print(commande.value)
""".trimIndent(),
        codeWalkthrough = "name renvoie le nom du membre et value sa valeur associée.",
        exercise = "Crée une énumération Priorite avec BASSE, NORMALE et HAUTE.",
        correction = """
from enum import Enum

class Priorite(Enum):
    BASSE = 1
    NORMALE = 2
    HAUTE = 3

print(Priorite.HAUTE.value)
""".trimIndent(),
        question = "Quel attribut donne la valeur associée à un membre Enum ?",
        answers = listOf("name", "value", "index", "data"),
        correctAnswerIndex = 1,
        quizExplanation = "value contient la valeur associée au membre de l'énumération."
    ),

    advancedLesson(
        id = "python-e-019",
        title = "Les références faibles avec weakref",
        objective = "Comprendre les références qui ne maintiennent pas un objet en mémoire.",
        explanation = "Une référence faible permet de référencer un objet sans empêcher sa récupération par le ramasse-miettes. Le module weakref est utile pour les caches et les structures qui ne doivent pas prolonger inutilement la durée de vie des objets.",
        exampleCode = """
import weakref

class Utilisateur:
    pass

personne = Utilisateur()
reference = weakref.ref(personne)

print(reference() is personne)

del personne
print(reference())
""".trimIndent(),
        codeWalkthrough = "reference() renvoie l'objet s'il existe encore. Après la suppression de la dernière référence forte, l'objet peut être récupéré.",
        exercise = "Crée un objet compatible avec weakref, puis crée une référence faible vers lui.",
        correction = """
import weakref

class Document:
    pass

document = Document()
ref = weakref.ref(document)

print(ref() is document)
""".trimIndent(),
        question = "Une référence faible empêche-t-elle la récupération de l'objet par le ramasse-miettes ?",
        answers = listOf("Toujours", "Non", "Uniquement avec les listes", "Seulement dans une boucle"),
        correctAnswerIndex = 1,
        quizExplanation = "Une référence faible ne maintient pas à elle seule l'objet en vie."
    ),

    advancedLesson(
        id = "python-e-020",
        title = "Copie superficielle et copie profonde",
        objective = "Maîtriser la copie d'objets contenant des collections imbriquées.",
        explanation = "Une copie superficielle crée un nouvel objet externe mais conserve les références vers les objets internes. Une copie profonde recopie également les objets imbriqués. Le module copy fournit copy() et deepcopy().",
        exampleCode = """
import copy

original = [[1, 2], [3, 4]]

superficielle = copy.copy(original)
profonde = copy.deepcopy(original)

original[0][0] = 99

print(superficielle)
print(profonde)
""".trimIndent(),
        codeWalkthrough = "La copie superficielle partage les listes internes avec l'original. La copie profonde possède ses propres listes internes.",
        exercise = "Crée une liste imbriquée, effectue une copie profonde et modifie la liste originale pour vérifier l'indépendance.",
        correction = """
import copy

original = [[10, 20], [30, 40]]
copie = copy.deepcopy(original)

original[0][0] = 999

print("Original :", original)
print("Copie :", copie)
""".trimIndent(),
        question = "Quelle fonction réalise une copie profonde ?",
        answers = listOf("copy.copy()", "copy.deepcopy()", "list()", "id()"),
        correctAnswerIndex = 1,
        quizExplanation = "deepcopy() recopie récursivement les objets imbriqués."
    )
)
