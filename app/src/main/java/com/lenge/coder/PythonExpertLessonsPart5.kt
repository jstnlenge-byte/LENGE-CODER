package com.lenge.coder

fun pythonExpertLessonsPart5(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-e-081",
        "Analyser du code avec le module AST",
        "Comprendre et examiner la structure d'un programme Python.",
        "AST signifie Abstract Syntax Tree. Le module ast transforme le code Python en arbre syntaxique. Il permet d'examiner les fonctions, expressions et instructions sans exécuter le programme.",
        """import ast

code = "total = 10 + 20"
arbre = ast.parse(code)

print(ast.dump(arbre, indent=2))""",
        "ast.parse transforme le texte en arbre. ast.dump affiche la structure des éléments détectés.",
        "Analyse le code x = 5 avec ast.parse et affiche son arbre syntaxique.",
        """import ast

arbre = ast.parse("x = 5")
print(ast.dump(arbre, indent=2))""",
        "Quelle fonction transforme du code Python en arbre syntaxique ?",
        listOf("ast.parse", "ast.execute", "ast.compile_text", "ast.read"),
        0,
        "ast.parse analyse le code source et retourne un arbre syntaxique."
    ),

    advancedLesson(
        "python-e-082",
        "Inspecter les objets avec inspect",
        "Examiner les fonctions, classes et modules pendant l'exécution.",
        "Le module inspect permet d'obtenir des informations sur les objets Python. On peut notamment vérifier si un objet est une fonction, consulter sa signature et récupérer sa documentation.",
        """import inspect

def saluer(nom, message="Bonjour"):
    return f"{message} {nom}"

print(inspect.isfunction(saluer))
print(inspect.signature(saluer))
print(inspect.getdoc(saluer))""",
        "isfunction vérifie la nature de l'objet. signature retourne les paramètres de la fonction.",
        "Crée une fonction addition(a, b) et affiche sa signature avec inspect.signature.",
        """import inspect

def addition(a, b):
    return a + b

print(inspect.signature(addition))""",
        "Quelle fonction inspect affiche la signature d'une fonction ?",
        listOf("inspect.signature", "inspect.parameters_of", "inspect.describe", "inspect.args"),
        0,
        "inspect.signature retourne les paramètres et la structure d'appel d'une fonction."
    ),

    advancedLesson(
        "python-e-083",
        "Chargement dynamique avec importlib",
        "Importer des modules pendant l'exécution.",
        "importlib permet de gérer les imports programmatiquement. import_module charge un module dont le nom peut être déterminé pendant l'exécution.",
        """import importlib

nom_module = "math"
module = importlib.import_module(nom_module)

print(module.sqrt(81))
print(module.pi)""",
        "import_module charge le module math. On accède ensuite à ses fonctions et attributs.",
        "Charge dynamiquement le module json et utilise json.dumps pour convertir un dictionnaire en texte.",
        """import importlib

module = importlib.import_module("json")
texte = module.dumps({"nom": "Justin"})

print(texte)""",
        "Quelle fonction charge un module à partir de son nom ?",
        listOf("import_module", "load_module_name", "dynamic_import", "read_module"),
        0,
        "importlib.import_module permet d'importer un module à partir d'une chaîne."
    ),

    advancedLesson(
        "python-e-084",
        "Créer des interfaces avec Protocol",
        "Définir des comportements attendus sans imposer une classe parent.",
        "typing.Protocol permet de définir une interface structurelle. Une classe respecte un protocole si elle fournit les méthodes et attributs attendus, même sans hériter explicitement du protocole.",
        """from typing import Protocol

class PeutDemarrer(Protocol):
    def demarrer(self) -> str:
        ...

class Voiture:
    def demarrer(self) -> str:
        return "Moteur démarré"

def lancer(objet: PeutDemarrer):
    print(objet.demarrer())

lancer(Voiture())""",
        "Voiture possède la méthode demandée par le protocole. Elle peut donc être utilisée par lancer sans héritage explicite.",
        "Crée un protocole Affichable avec afficher() et une classe Message qui respecte ce comportement.",
        """from typing import Protocol

class Affichable(Protocol):
    def afficher(self) -> str:
        ...

class Message:
    def afficher(self) -> str:
        return "Bonjour"

def montrer(objet: Affichable):
    print(objet.afficher())

montrer(Message())""",
        "Protocol permet principalement de définir quoi ?",
        listOf("Un contrat de comportement", "Une base de données", "Un serveur HTTP", "Un fichier compressé"),
        0,
        "Protocol décrit les méthodes attendues par typage structurel."
    ),

    advancedLesson(
        "python-e-085",
        "Structurer les données avec TypedDict",
        "Décrire précisément la structure des dictionnaires.",
        "TypedDict permet de préciser les clés et les types attendus dans un dictionnaire. Il aide les outils de vérification statique à détecter les erreurs de structure.",
        """from typing import TypedDict

class Etudiant(TypedDict):
    nom: str
    age: int
    actif: bool

personne: Etudiant = {
    "nom": "Justin",
    "age": 20,
    "actif": True
}

print(personne["nom"])""",
        "Etudiant décrit trois clés et leurs types. Les vérificateurs statiques peuvent signaler les clés manquantes ou les types incorrects.",
        "Crée un TypedDict Produit avec les champs nom de type str et prix de type float.",
        """from typing import TypedDict

class Produit(TypedDict):
    nom: str
    prix: float

article: Produit = {
    "nom": "Ordinateur",
    "prix": 450.0
}

print(article)""",
        "TypedDict sert à décrire quel type de structure ?",
        listOf("Un dictionnaire avec des clés typées", "Une liste triée", "Une classe abstraite", "Un fichier JSON automatiquement"),
        0,
        "TypedDict décrit les clés et les types des valeurs d'un dictionnaire."
    ),

    advancedLesson(
        "python-e-086",
        "Génériques avancés avec TypeVar",
        "Créer des fonctions réutilisables qui conservent les types.",
        "TypeVar représente un paramètre de type. Il permet aux fonctions génériques de travailler avec plusieurs types tout en conservant les informations de typage.",
        """from typing import TypeVar

T = TypeVar("T")

def premier(elements: list[T]) -> T:
    return elements[0]

nombres = premier([10, 20, 30])
noms = premier(["Alice", "Justin"])

print(nombres)
print(noms)""",
        "Le même TypeVar permet à premier de retourner un élément du même type que ceux de la liste.",
        "Écris une fonction generique identite qui retourne exactement la valeur reçue.",
        """from typing import TypeVar

T = TypeVar("T")

def identite(valeur: T) -> T:
    return valeur

print(identite(42))
print(identite("Python"))""",
        "Quel est le rôle de TypeVar ?",
        listOf("Représenter un paramètre de type", "Créer un fichier temporaire", "Lancer un processus", "Convertir une liste en dictionnaire"),
        0,
        "TypeVar permet de définir des fonctions et classes génériques."
    ),

    advancedLesson(
        "python-e-087",
        "Tests automatisés avec unittest",
        "Vérifier automatiquement le comportement d'un programme.",
        "unittest est un framework de tests intégré à Python. Une classe de test hérite de TestCase et contient des méthodes dont le nom commence par test. Les assertions vérifient les résultats attendus.",
        """import unittest

def addition(a, b):
    return a + b

class TestCalcul(unittest.TestCase):
    def test_addition(self):
        self.assertEqual(addition(2, 3), 5)

if __name__ == "__main__":
    unittest.main()""",
        "test_addition vérifie que l'addition retourne 5. unittest lance automatiquement les méthodes de test reconnues.",
        "Écris un test qui vérifie que 4 multiplié par 3 donne 12.",
        """import unittest

def multiplier(a, b):
    return a * b

class TestMultiplication(unittest.TestCase):
    def test_resultat(self):
        self.assertEqual(multiplier(4, 3), 12)

if __name__ == "__main__":
    unittest.main()""",
        "De quelle classe un test unittest hérite-t-il généralement ?",
        listOf("unittest.TestCase", "unittest.Test", "unittest.Program", "unittest.Check"),
        0,
        "TestCase fournit les assertions et mécanismes nécessaires aux tests."
    ),

    advancedLesson(
        "python-e-088",
        "Simuler des dépendances avec unittest.mock",
        "Tester un programme sans appeler ses services réels.",
        "unittest.mock fournit des objets simulés. Mock permet de remplacer temporairement une dépendance, par exemple une API ou un service externe, afin de contrôler son comportement pendant un test.",
        """from unittest.mock import Mock

service = Mock()
service.obtenir_nom.return_value = "LENGE CODER"

resultat = service.obtenir_nom()

print(resultat)
service.obtenir_nom.assert_called_once()""",
        "Mock remplace le véritable service. return_value définit le résultat attendu et assert_called_once vérifie l'appel.",
        "Crée un Mock dont la méthode verifier retourne True, puis vérifie qu'elle a été appelée une fois.",
        """from unittest.mock import Mock

service = Mock()
service.verifier.return_value = True

print(service.verifier())
service.verifier.assert_called_once()""",
        "Quel objet permet de simuler une dépendance ?",
        listOf("Mock", "RealService", "FakeTerminalOnly", "TestCompiler"),
        0,
        "Mock simule un objet ou une dépendance pendant les tests."
    ),

    advancedLesson(
        "python-e-089",
        "Documentation exécutable avec doctest",
        "Vérifier les exemples présents dans les docstrings.",
        "doctest recherche dans la documentation les exemples écrits comme dans l'interpréteur Python. Il peut les exécuter et vérifier que les résultats correspondent aux sorties indiquées.",
        """def carre(nombre):
    \"\"\"Calcule un carré.

    >>> carre(4)
    16
    >>> carre(5)
    25
    \"\"\"
    return nombre ** 2

if __name__ == "__main__":
    import doctest
    doctest.testmod(verbose=True)""",
        "Les lignes >>> représentent les appels. Les lignes suivantes représentent les résultats attendus.",
        "Ajoute un exemple doctest à une fonction double qui retourne le double d'un nombre.",
        """def double(nombre):
    \"\"\"Retourne le double.

    >>> double(6)
    12
    \"\"\"
    return nombre * 2

if __name__ == "__main__":
    import doctest
    doctest.testmod(verbose=True)""",
        "Où doctest recherche-t-il généralement les exemples ?",
        listOf("Dans les docstrings", "Dans les images", "Dans les fichiers ZIP uniquement", "Dans les variables d'environnement"),
        0,
        "doctest lit les exemples interactifs présents notamment dans les docstrings."
    ),

    advancedLesson(
        "python-e-090",
        "Avertissements avec warnings",
        "Signaler une utilisation déconseillée sans interrompre immédiatement le programme.",
        "Le module warnings permet d'émettre des avertissements. warn affiche un message selon les filtres configurés. Les avertissements sont utiles lorsqu'une fonctionnalité doit être remplacée progressivement.",
        """import warnings

def ancienne_fonction():
    warnings.warn(
        "Cette fonction sera remplacée.",
        DeprecationWarning,
        stacklevel=2
    )
    return "Ancienne méthode"

print(ancienne_fonction())""",
        "warn signale que la fonction est déconseillée. stacklevel aide à indiquer l'endroit où elle a été appelée.",
        "Crée une fonction qui émet un UserWarning avec le message Attention.",
        """import warnings

def verifier():
    warnings.warn("Attention", UserWarning)

verifier()""",
        "Quelle fonction émet un avertissement ?",
        listOf("warnings.warn", "warnings.error", "warnings.print", "warnings.stop"),
        0,
        "warnings.warn émet un avertissement sans interrompre nécessairement le programme."
    ),

    advancedLesson(
        "python-e-091",
        "Mesurer la mémoire avec tracemalloc",
        "Identifier les allocations mémoire effectuées par Python.",
        "tracemalloc suit les allocations de mémoire gérées par Python. Il permet de comparer des snapshots et d'identifier les endroits du programme qui consomment de la mémoire.",
        """import tracemalloc

tracemalloc.start()

donnees = [i for i in range(10000)]

snapshot = tracemalloc.take_snapshot()
for ligne in snapshot.statistics("lineno")[:3]:
    print(ligne)

tracemalloc.stop()""",
        "start active le suivi. take_snapshot capture les allocations et statistics les classe selon le critère choisi.",
        "Démarre tracemalloc, crée une liste de 1000 nombres et affiche la mémoire courante avec get_traced_memory.",
        """import tracemalloc

tracemalloc.start()
donnees = list(range(1000))

courant, maximum = tracemalloc.get_traced_memory()
print(courant, maximum)

tracemalloc.stop()""",
        "Quelle fonction démarre le suivi des allocations ?",
        listOf("tracemalloc.start", "tracemalloc.begin_memory", "memory.open", "gc.start_trace"),
        0,
        "tracemalloc.start active le suivi des allocations mémoire."
    ),

    advancedLesson(
        "python-e-092",
        "Comprendre le ramasse-miettes avec gc",
        "Comprendre la gestion automatique de la mémoire.",
        "Python utilise principalement le comptage de références et un ramasse-miettes pour détecter certains cycles de références. Le module gc permet d'observer et de contrôler ce mécanisme.",
        """import gc

print("Collecteur actif :", gc.isenabled())

objets = gc.get_objects()
print("Objets suivis :", len(objets))

collectes = gc.collect()
print("Objets récupérés :", collectes)""",
        "is_enabled indique si le collecteur cyclique est actif. collect demande une collecte immédiate.",
        "Vérifie si le collecteur est actif et demande une collecte avec gc.collect.",
        """import gc

print(gc.isenabled())
nombre = gc.collect()
print("Collectés :", nombre)""",
        "Quelle fonction demande une collecte immédiate ?",
        listOf("gc.collect", "gc.remove_all", "memory.clear", "gc.destroy"),
        0,
        "gc.collect demande au ramasse-miettes d'effectuer une collecte."
    ),

    advancedLesson(
        "python-e-093",
        "Examiner le bytecode avec dis",
        "Comprendre les instructions exécutées par Python.",
        "Le module dis désassemble le bytecode Python. Il permet d'observer les instructions utilisées par l'interpréteur pour exécuter une fonction.",
        """import dis

def calculer(a, b):
    resultat = a + b
    return resultat

dis.dis(calculer)""",
        "dis.dis affiche les instructions bytecode associées à la fonction. Ce bytecode est un détail d'implémentation qui peut évoluer entre versions de Python.",
        "Crée une fonction carre(x) qui retourne x * x puis affiche son bytecode avec dis.dis.",
        """import dis

def carre(x):
    return x * x

dis.dis(carre)""",
        "Quel module désassemble le bytecode Python ?",
        listOf("dis", "bytecode_reader", "compiler_view", "ast"),
        0,
        "dis fournit les outils de désassemblage du bytecode Python."
    ),

    advancedLesson(
        "python-e-094",
        "Informations système avec sys",
        "Comprendre l'environnement d'exécution Python.",
        "sys donne accès à des informations et fonctions liées à l'interpréteur. On peut consulter la version, les chemins de recherche des modules, les arguments du programme et certaines informations de mémoire.",
        """import sys

print("Version :", sys.version)
print("Exécutable :", sys.executable)
print("Arguments :", sys.argv)
print("Plateforme :", sys.platform)""",
        "Chaque attribut expose une information sur l'environnement dans lequel Python fonctionne.",
        "Affiche la version Python et la plateforme avec sys.",
        """import sys

print(sys.version)
print(sys.platform)""",
        "Quel attribut contient la version de Python ?",
        listOf("sys.version", "sys.python_name", "sys.release_code", "sys.compiler_version"),
        0,
        "sys.version contient une chaîne décrivant la version de l'interpréteur."
    ),

    advancedLesson(
        "python-e-095",
        "Créer une architecture de plugins",
        "Permettre à une application de découvrir des extensions.",
        "Une architecture de plugins sépare le cœur d'une application de ses extensions. importlib peut charger des modules dynamiquement et un contrat commun permet de définir les fonctions attendues.",
        """import importlib

def charger_plugin(nom):
    module = importlib.import_module(nom)
    if not hasattr(module, "executer"):
        raise TypeError("Plugin invalide")
    return module.executer()

# Exemple avec un module plugin_demo.py
# contenant : def executer(): return "Plugin actif"
#
# print(charger_plugin("plugin_demo"))""",
        "Le chargeur importe le module demandé et vérifie qu'il possède une fonction executer avant de l'utiliser.",
        "Écris une fonction verifier_plugin(module) qui retourne True si le module possède une fonction executer.",
        """def verifier_plugin(module):
    return callable(getattr(module, "executer", None))

class Plugin:
    def executer(self):
        return "OK"

print(verifier_plugin(Plugin()))""",
        "Quel outil permet de vérifier dynamiquement la présence d'un attribut ?",
        listOf("getattr", "printattr", "findclass", "readmodule"),
        0,
        "getattr permet de récupérer un attribut et une valeur par défaut si nécessaire."
    ),

    advancedLesson(
        "python-e-096",
        "Organiser un projet Python en packages",
        "Créer une structure de projet claire et réutilisable.",
        "Un package organise plusieurs modules dans une structure de répertoires. __init__.py permet notamment d'initialiser un package traditionnel. Une séparation claire facilite les tests et la maintenance.",
        """# Structure du projet :
# application/
#     __init__.py
#     calculs.py
#     affichage.py
#
# Dans calculs.py :
def addition(a, b):
    return a + b

# Dans un autre module :
# from application.calculs import addition
# print(addition(2, 3))""",
        "Le module calculs.py contient la logique de calcul. Un autre module peut l'importer grâce au nom du package.",
        "Imagine un package outils contenant un module texte.py avec une fonction majuscule. Écris la fonction.",
        """# outils/texte.py

def majuscule(texte):
    return texte.upper()

print(majuscule("python"))""",
        "Quel fichier est traditionnellement utilisé pour initialiser un package Python ?",
        listOf("__init__.py", "start.py", "package.json", "main.ini"),
        0,
        "__init__.py est le fichier traditionnel d'initialisation d'un package Python."
    ),

    advancedLesson(
        "python-e-097",
        "Contexte local avec contextvars",
        "Gérer des données contextuelles dans les programmes asynchrones.",
        "contextvars fournit des variables contextuelles. Contrairement à une variable globale ordinaire, leur valeur peut être isolée selon le contexte d'exécution, ce qui est utile avec asyncio.",
        """import asyncio
from contextvars import ContextVar

utilisateur = ContextVar("utilisateur", default="inconnu")

async def afficher():
    print(utilisateur.get())

async def main():
    utilisateur.set("Justin")
    await afficher()

asyncio.run(main())""",
        "La variable contextuelle reçoit Justin dans le contexte de main. La fonction asynchrone lit cette valeur.",
        "Crée une ContextVar nommée langue avec la valeur par défaut fr et affiche sa valeur.",
        """from contextvars import ContextVar

langue = ContextVar("langue", default="fr")

print(langue.get())""",
        "Quel module fournit ContextVar ?",
        listOf("contextvars", "asyncvars", "threadvalues", "contextdata"),
        0,
        "ContextVar est fourni par le module standard contextvars."
    ),

    advancedLesson(
        "python-e-098",
        "Optimiser les fonctions avec functools.cache",
        "Mémoriser automatiquement les résultats de calculs.",
        "functools.cache mémorise les résultats d'une fonction en fonction de ses arguments. Cette technique, appelée mémoïsation, évite de recalculer plusieurs fois les mêmes résultats. Elle convient aux fonctions dont le résultat dépend uniquement des arguments.",
        """from functools import cache

@cache
def fibonacci(n):
    if n < 2:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

print(fibonacci(30))
print(fibonacci.cache_info())""",
        "Le décorateur conserve les résultats déjà calculés. cache_info affiche notamment les succès et les appels manqués du cache.",
        "Crée une fonction carre mise en cache et appelle-la deux fois avec 5.",
        """from functools import cache

@cache
def carre(n):
    return n * n

print(carre(5))
print(carre(5))
print(carre.cache_info())""",
        "Quel est l'intérêt principal de functools.cache ?",
        listOf("Éviter de recalculer certains résultats", "Compresser les fichiers", "Créer des classes automatiquement", "Connecter une base SQL"),
        0,
        "cache mémorise les résultats pour réutiliser les calculs précédents."
    ),

    advancedLesson(
        "python-e-099",
        "Dispatch selon le type avec singledispatch",
        "Créer une fonction qui adapte son comportement au type reçu.",
        "functools.singledispatch permet de définir une fonction générique dont l'implémentation varie selon le type du premier argument. register ajoute des implémentations spécialisées.",
        """from functools import singledispatch

@singledispatch
def decrire(valeur):
    return "Type inconnu"

@decrire.register
def _(valeur: int):
    return f"Entier : {valeur}"

@decrire.register
def _(valeur: str):
    return f"Texte : {valeur}"

print(decrire(12))
print(decrire("Python"))""",
        "La fonction générale traite les types non spécialisés. Les versions enregistrées prennent le relais pour int et str.",
        "Crée une fonction generique afficher qui retourne Entier pour int et Texte pour str.",
        """from functools import singledispatch

@singledispatch
def afficher(valeur):
    return "Autre"

@afficher.register
def _(valeur: int):
    return "Entier"

@afficher.register
def _(valeur: str):
    return "Texte"

print(afficher(10))
print(afficher("Bonjour"))""",
        "Sur quel argument singledispatch choisit-il principalement l'implémentation ?",
        listOf("Le premier argument", "Le dernier argument", "Tous les arguments obligatoirement", "Le nom de la fonction"),
        0,
        "singledispatch choisit l'implémentation en fonction du type du premier argument."
    ),

    advancedLesson(
        "python-e-100",
        "Projet final Expert : construire un système extensible",
        "Combiner typage, plugins, tests, journalisation et architecture modulaire.",
        "Un projet professionnel rassemble plusieurs compétences. Il sépare les responsabilités, définit des contrats, journalise les événements et teste les comportements. Les plugins permettent d'ajouter des fonctionnalités sans modifier le cœur du programme.",
        """import logging
from typing import Protocol
from unittest.mock import Mock

logging.basicConfig(level=logging.INFO)
logger = logging.getLogger("lenge")

class Plugin(Protocol):
    def executer(self) -> str:
        ...

class BonjourPlugin:
    def executer(self) -> str:
        return "Bonjour depuis LENGE CODER"

def lancer(plugin: Plugin) -> str:
    resultat = plugin.executer()
    logger.info("Plugin exécuté")
    return resultat

print(lancer(BonjourPlugin()))

# Vérification simulée
service = Mock()
service.executer.return_value = "Test réussi"
assert service.executer() == "Test réussi"
service.executer.assert_called_once()""",
        "Le protocole définit le contrat du plugin. BonjourPlugin respecte ce contrat. lancer exécute le plugin et journalise l'événement. Mock permet de vérifier indépendamment un comportement.",
        "Crée un mini-système avec un protocole CalculPlugin, une classe AdditionPlugin et une fonction executer_plugin. La fonction doit retourner le résultat de l'addition. Ajoute une assertion qui vérifie que 10 + 5 donne 15.",
        """from typing import Protocol

class CalculPlugin(Protocol):
    def executer(self, a: int, b: int) -> int:
        ...

class AdditionPlugin:
    def executer(self, a: int, b: int) -> int:
        return a + b

def executer_plugin(plugin: CalculPlugin, a: int, b: int) -> int:
    return plugin.executer(a, b)

plugin = AdditionPlugin()
resultat = executer_plugin(plugin, 10, 5)

assert resultat == 15
print("Projet validé :", resultat)""",
        "Quel principe permet à AdditionPlugin d'être utilisé sans hériter explicitement de CalculPlugin ?",
        listOf("Le typage structurel avec Protocol", "La compression ZIP", "Le ramasse-miettes", "La conversion Unicode"),
        0,
        "Protocol repose sur le typage structurel : un objet respecte le contrat s'il fournit les méthodes attendues."
    )
)
