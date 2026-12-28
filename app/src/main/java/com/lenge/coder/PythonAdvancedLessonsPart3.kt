package com.lenge.coder

fun pythonAdvancedLessonsPart3(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-a-026",
        "Créer ses propres modules",
        "Organiser son programme en plusieurs fichiers Python réutilisables.",
        "Un module est un fichier Python contenant des fonctions, classes ou variables. On peut l'importer depuis un autre fichier avec import ou from ... import.",
        """
# fichier calculs.py
def carre(nombre):
    return nombre ** 2

# fichier principal.py
import calculs

print(calculs.carre(5))
""".trimIndent(),
        "calculs.py contient une fonction. principal.py importe le module puis utilise calculs.carre(). Les deux fichiers doivent être accessibles dans le même environnement de modules.",
        "Imagine un module outils.py qui contient une fonction doubler(nombre). Écris son contenu et montre comment l'importer.",
        """
# outils.py
def doubler(nombre):
    return nombre * 2

# principal.py
import outils

print(outils.doubler(8))
""".trimIndent(),
        "Quelle instruction permet d'importer un module entier ?",
        listOf("include module", "import module", "load module", "open module"),
        1,
        "import charge un module afin de rendre ses éléments accessibles."
    ),

    advancedLesson(
        "python-a-027",
        "Importer des éléments précis",
        "Importer uniquement les fonctions ou classes nécessaires d'un module.",
        "La syntaxe from module import element permet d'importer directement un élément. Le mot-clé as permet de lui donner un alias.",
        """
from math import sqrt, pi as PI

print(sqrt(81))
print(PI)
""".trimIndent(),
        "sqrt est importée directement depuis math. pi est importée sous le nom PI grâce à as.",
        "Importe uniquement randint depuis random et affiche un nombre entier aléatoire entre 1 et 10.",
        """
from random import randint

nombre = randint(1, 10)
print(nombre)
""".trimIndent(),
        "À quoi sert le mot-clé as dans un import ?",
        listOf("À renommer l'élément importé", "À supprimer le module", "À lancer une boucle", "À créer une classe abstraite"),
        0,
        "as permet de définir un alias pour un module ou un élément importé."
    ),

    advancedLesson(
        "python-a-028",
        "Comprendre les packages",
        "Regrouper plusieurs modules dans une structure de projet organisée.",
        "Un package est un ensemble organisé de modules Python. Un dossier contenant des modules peut être utilisé comme package. Un fichier __init__.py permet notamment d'initialiser le package.",
        """
# Structure :
# projet/
#   principal.py
#   gestion/
#       __init__.py
#       utilisateurs.py

# Dans principal.py :
from gestion.utilisateurs import creer_utilisateur

creer_utilisateur("Amina")
""".trimIndent(),
        "gestion est le package et utilisateurs.py est un module. L'import indique le chemin du module et le nom de la fonction.",
        "Propose une structure contenant un package boutique et deux modules produits.py et commandes.py.",
        """
# Structure proposée :
# application/
#   principal.py
#   boutique/
#       __init__.py
#       produits.py
#       commandes.py

# Dans principal.py :
from boutique import produits
""".trimIndent(),
        "Quel est l'intérêt principal d'un package ?",
        listOf("Regrouper et organiser des modules", "Remplacer toutes les fonctions", "Accélérer automatiquement Internet", "Supprimer les fichiers Python"),
        0,
        "Un package organise plusieurs modules dans une structure réutilisable."
    ),

    advancedLesson(
        "python-a-029",
        "Comprendre __name__ et __main__",
        "Contrôler le code exécuté directement ou importé comme module.",
        "Python donne la valeur __main__ à __name__ lorsque le fichier est exécuté directement. Lorsqu'il est importé, __name__ prend généralement le nom du module.",
        """
def demarrer():
    print("Application démarrée")

if __name__ == "__main__":
    demarrer()
""".trimIndent(),
        "demarrer() s'exécute lorsque ce fichier est lancé directement. Si le fichier est importé, le bloc conditionnel n'est pas exécuté automatiquement.",
        "Crée une fonction bienvenue() et fais en sorte qu'elle soit appelée seulement si le fichier est exécuté directement.",
        """
def bienvenue():
    print("Bienvenue dans mon application")

if __name__ == "__main__":
    bienvenue()
""".trimIndent(),
        "Que vaut généralement __name__ lorsque le fichier est exécuté directement ?",
        listOf("__module__", "__main__", "__start__", "__file__"),
        1,
        "Python attribue la valeur __main__ au module exécuté comme programme principal."
    ),

    advancedLesson(
        "python-a-030",
        "Lire et écrire des fichiers CSV",
        "Enregistrer et récupérer des données tabulaires avec le module csv.",
        "Le format CSV représente des données en lignes et colonnes. Le module csv de Python permet de lire et écrire ces données sans devoir manipuler manuellement chaque séparateur.",
        """
import csv

with open("etudiants.csv", "w", newline="", encoding="utf-8") as fichier:
    writer = csv.writer(fichier)
    writer.writerow(["Nom", "Note"])
    writer.writerow(["Amina", 16])
    writer.writerow(["David", 14])

with open("etudiants.csv", "r", newline="", encoding="utf-8") as fichier:
    reader = csv.reader(fichier)
    for ligne in reader:
        print(ligne)
""".trimIndent(),
        "csv.writer écrit les lignes. csv.reader les relit. with garantit la fermeture des fichiers.",
        "Crée un fichier ventes.csv avec les colonnes Produit et Quantite, puis ajoute une ligne Riz, 5.",
        """
import csv

with open("ventes.csv", "w", newline="", encoding="utf-8") as fichier:
    writer = csv.writer(fichier)
    writer.writerow(["Produit", "Quantite"])
    writer.writerow(["Riz", 5])

print("Fichier CSV créé")
""".trimIndent(),
        "Quel module Python sert à manipuler les fichiers CSV ?",
        listOf("json", "csv", "math", "random"),
        1,
        "Le module standard csv fournit des outils pour lire et écrire des données CSV."
    ),

    advancedLesson(
        "python-a-031",
        "Lire et écrire du JSON",
        "Échanger des données structurées avec le format JSON.",
        "JSON est un format de données très utilisé dans les API et les applications. Le module json permet de convertir des objets Python en JSON avec dumps() et de lire du JSON avec loads().",
        """
import json

utilisateur = {
    "nom": "Amina",
    "age": 22,
    "actif": True
}

texte = json.dumps(utilisateur, ensure_ascii=False)
print(texte)

donnees = json.loads(texte)
print(donnees["nom"])
""".trimIndent(),
        "dumps transforme le dictionnaire en texte JSON. loads transforme ce texte en objet Python, ici un dictionnaire.",
        "Transforme un dictionnaire contenant un produit et son prix en texte JSON, puis récupère le prix.",
        """
import json

produit = {"nom": "Clavier", "prix": 25}

texte = json.dumps(produit)
recupere = json.loads(texte)

print(recupere["prix"])
""".trimIndent(),
        "Quelle fonction transforme un texte JSON en objet Python ?",
        listOf("json.dumps()", "json.loads()", "json.write()", "json.convert()"),
        1,
        "json.loads() analyse une chaîne JSON et retourne les données Python correspondantes."
    ),

    advancedLesson(
        "python-a-032",
        "Enregistrer du JSON dans un fichier",
        "Sauvegarder durablement des données structurées dans un fichier JSON.",
        "json.dump() écrit directement un objet Python dans un fichier. json.load() lit un fichier JSON et reconstruit l'objet Python.",
        """
import json

profil = {
    "nom": "David",
    "langage": "Python"
}

with open("profil.json", "w", encoding="utf-8") as fichier:
    json.dump(profil, fichier, ensure_ascii=False, indent=4)

with open("profil.json", "r", encoding="utf-8") as fichier:
    donnees = json.load(fichier)

print(donnees["langage"])
""".trimIndent(),
        "dump écrit le dictionnaire dans profil.json. load relit le fichier et retourne un dictionnaire.",
        "Enregistre un dictionnaire contenant le nom d'une école et sa ville dans ecole.json, puis relis-le.",
        """
import json

ecole = {"nom": "Lenge Academy", "ville": "Lusaka"}

with open("ecole.json", "w", encoding="utf-8") as fichier:
    json.dump(ecole, fichier, ensure_ascii=False, indent=4)

with open("ecole.json", "r", encoding="utf-8") as fichier:
    resultat = json.load(fichier)

print(resultat)
""".trimIndent(),
        "Quelle fonction écrit un objet Python directement dans un fichier JSON ?",
        listOf("json.load()", "json.dump()", "json.loads()", "json.read()"),
        1,
        "json.dump() sérialise un objet Python directement dans un fichier ouvert."
    ),

    advancedLesson(
        "python-a-033",
        "Découvrir les expressions régulières",
        "Rechercher des motifs dans du texte avec le module re.",
        "Les expressions régulières décrivent des motifs de texte. Le module re permet notamment de rechercher, vérifier ou remplacer des parties de chaînes.",
        """
import re

texte = "Contact : contact@example.com"

resultat = re.search(r"[\\w.-]+@[\\w.-]+\\.\\w+", texte)

if resultat:
    print(resultat.group())
""".trimIndent(),
        "re.search cherche le premier motif correspondant. group() retourne le texte trouvé. Le motif présenté est une démonstration simple, pas une validation complète de toutes les adresses e-mail.",
        "Utilise re.search pour trouver le premier nombre dans la phrase « J'ai 25 livres ».",
        """
import re

texte = "J'ai 25 livres"
resultat = re.search(r"\\d+", texte)

if resultat:
    print(resultat.group())
""".trimIndent(),
        "Quel module permet d'utiliser les expressions régulières ?",
        listOf("regex", "re", "text", "pattern"),
        1,
        "Le module standard re fournit les opérations d'expressions régulières."
    ),

    advancedLesson(
        "python-a-034",
        "Remplacer du texte avec re.sub",
        "Remplacer toutes les correspondances d'un motif dans une chaîne.",
        "re.sub() recherche les correspondances d'un motif puis les remplace par une autre chaîne. Cette opération est utile pour nettoyer ou normaliser du texte.",
        """
import re

texte = "Commande 123, facture 456"
resultat = re.sub(r"\\d+", "XXX", texte)

print(resultat)
""".trimIndent(),
        "Le motif \\d+ correspond à une suite d'un ou plusieurs chiffres. re.sub remplace chaque suite trouvée par XXX.",
        "Remplace les espaces multiples d'une phrase par un seul espace.",
        """
import re

texte = "Python    est   puissant"
resultat = re.sub(r"\\s+", " ", texte)

print(resultat)
""".trimIndent(),
        "Quel est le rôle de re.sub() ?",
        listOf("Remplacer les correspondances d'un motif", "Créer une classe", "Lire un fichier CSV", "Calculer une moyenne"),
        0,
        "re.sub() effectue un remplacement à partir d'un motif d'expression régulière."
    ),

    advancedLesson(
        "python-a-035",
        "Valider une chaîne avec fullmatch",
        "Vérifier qu'une chaîne entière respecte un motif donné.",
        "re.fullmatch() vérifie que toute la chaîne correspond au motif. Contrairement à search(), il ne suffit pas qu'une partie du texte corresponde.",
        """
import re

code_postal = "10100"

if re.fullmatch(r"\\d{5}", code_postal):
    print("Format accepté")
else:
    print("Format incorrect")
""".trimIndent(),
        "\\d{5} signifie exactement cinq chiffres. fullmatch vérifie que toute la chaîne respecte cette règle.",
        "Vérifie qu'un code contient exactement quatre chiffres.",
        """
import re

code = "2580"

if re.fullmatch(r"\\d{4}", code):
    print("Code valide")
else:
    print("Code invalide")
""".trimIndent(),
        "Quelle différence importante existe entre search() et fullmatch() ?",
        listOf("fullmatch vérifie toute la chaîne", "search vérifie toujours toute la chaîne", "fullmatch supprime le texte", "Ils sont identiques"),
        0,
        "fullmatch exige que le motif corresponde à la totalité de la chaîne."
    ),

    advancedLesson(
        "python-a-036",
        "Écrire des tests avec unittest",
        "Vérifier automatiquement le comportement de fonctions Python.",
        "unittest est un framework de test inclus dans Python. Une classe de test hérite de unittest.TestCase et utilise des méthodes comme assertEqual().",
        """
import unittest

def addition(a, b):
    return a + b

class TestAddition(unittest.TestCase):
    def test_addition(self):
        self.assertEqual(addition(2, 3), 5)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "test_addition vérifie que addition(2, 3) retourne 5. unittest exécute les méthodes de test reconnues dans la classe.",
        "Écris un test unittest qui vérifie que multiplier(4, 3) retourne 12.",
        """
import unittest

def multiplier(a, b):
    return a * b

class TestMultiplication(unittest.TestCase):
    def test_multiplication(self):
        self.assertEqual(multiplier(4, 3), 12)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "De quelle classe une classe de test unittest hérite-t-elle généralement ?",
        listOf("unittest.TestCase", "unittest.Test", "TestClass", "PythonTest"),
        0,
        "Les classes de test standard héritent de unittest.TestCase."
    ),

    advancedLesson(
        "python-a-037",
        "Utiliser plusieurs assertions",
        "Tester différents résultats et conditions dans une même suite de tests.",
        "unittest propose plusieurs assertions : assertTrue, assertFalse, assertIn, assertIsNone et assertRaises. Chaque assertion vérifie une condition précise.",
        """
import unittest

class TestVerifications(unittest.TestCase):
    def test_conditions(self):
        self.assertTrue(5 > 2)
        self.assertFalse(2 > 5)
        self.assertIn("Py", "Python")
        self.assertIsNone(None)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "Chaque assertion vérifie une condition. Si l'une échoue, le test correspondant est signalé comme échoué.",
        "Écris un test qui vérifie que le nombre 4 appartient à la liste [2, 4, 6].",
        """
import unittest

class TestListe(unittest.TestCase):
    def test_presence(self):
        nombres = [2, 4, 6]
        self.assertIn(4, nombres)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "Quelle assertion vérifie qu'un élément appartient à une collection ?",
        listOf("assertEqual", "assertIn", "assertIsNone", "assertFalse"),
        1,
        "assertIn vérifie que le premier élément est présent dans la collection indiquée."
    ),

    advancedLesson(
        "python-a-038",
        "Tester les exceptions",
        "Vérifier qu'une fonction déclenche l'exception attendue.",
        "assertRaises() vérifie qu'un bloc de code déclenche une exception précise. Cela permet de tester aussi les cas invalides et les erreurs prévues par le programme.",
        """
import unittest

def diviser(a, b):
    if b == 0:
        raise ValueError("Division impossible")
    return a / b

class TestDivision(unittest.TestCase):
    def test_division_par_zero(self):
        with self.assertRaises(ValueError):
            diviser(10, 0)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "Le test réussit si diviser(10, 0) déclenche bien ValueError. Si aucune exception n'est déclenchée, le test échoue.",
        "Écris un test qui vérifie qu'une fonction retirer() déclenche IndexError lorsqu'on accède à un indice inexistant.",
        """
import unittest

def retirer(elements, index):
    return elements.pop(index)

class TestRetirer(unittest.TestCase):
    def test_indice_invalide(self):
        with self.assertRaises(IndexError):
            retirer([10, 20], 5)

if __name__ == "__main__":
    unittest.main()
""".trimIndent(),
        "À quoi sert assertRaises() ?",
        listOf("Vérifier qu'une exception précise est déclenchée", "Ignorer toutes les erreurs", "Créer une exception automatiquement", "Remplacer les fonctions"),
        0,
        "assertRaises vérifie qu'une opération déclenche l'exception attendue."
    ),

    advancedLesson(
        "python-a-039",
        "Découvrir le débogage",
        "Localiser et comprendre les erreurs pendant l'exécution d'un programme.",
        "Le débogage consiste à rechercher et corriger les défauts d'un programme. On peut utiliser les traces d'erreur, des journaux et le module pdb pour examiner l'exécution.",
        """
import pdb

def calculer_total(prix, quantite):
    pdb.set_trace()
    total = prix * quantite
    return total

print(calculer_total(12, 3))
""".trimIndent(),
        "pdb.set_trace() place un point d'arrêt. L'exécution s'interrompt pour permettre d'examiner les variables et de suivre le programme. Il faut quitter le débogueur pour poursuivre ou terminer.",
        "Ajoute un point d'arrêt pdb.set_trace() avant le calcul d'une moyenne.",
        """
import pdb

def moyenne(a, b):
    pdb.set_trace()
    return (a + b) / 2

print(moyenne(10, 20))
""".trimIndent(),
        "Quel module standard fournit un débogueur interactif en Python ?",
        listOf("debug", "pdb", "tracebacker", "inspectcode"),
        1,
        "pdb est le débogueur interactif fourni avec Python."
    ),

    advancedLesson(
        "python-a-040",
        "Journaliser une application",
        "Enregistrer des informations sur le fonctionnement d'un programme avec logging.",
        "Le module logging permet d'enregistrer des événements selon différents niveaux : DEBUG, INFO, WARNING, ERROR et CRITICAL. Il est plus adapté qu'une succession de print() pour suivre une application.",
        """
import logging

logging.basicConfig(
    level=logging.INFO,
    format="%(levelname)s : %(message)s"
)

logging.debug("Détail technique")
logging.info("Application démarrée")
logging.warning("Espace presque plein")
logging.error("Échec de l'opération")
""".trimIndent(),
        "Le niveau INFO affiche les messages INFO et les niveaux plus graves. DEBUG est masqué ici car le niveau configuré est INFO.",
        "Configure logging au niveau WARNING et enregistre un avertissement ainsi qu'une erreur.",
        """
import logging

logging.basicConfig(
    level=logging.WARNING,
    format="%(levelname)s : %(message)s"
)

logging.warning("Attention")
logging.error("Une erreur est survenue")
""".trimIndent(),
        "Quel niveau logging représente un problème sérieux qui empêche une opération ?",
        listOf("DEBUG", "INFO", "ERROR", "NOTHING"),
        2,
        "ERROR signale un problème qui a empêché une opération ou une fonction de réussir."
    )
)
