package com.lenge.coder

fun pythonAdvancedLessonsPart5(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-a-056",
        "Profilage avec cProfile",
        "Identifier les fonctions qui ralentissent un programme.",
        "Le module cProfile mesure le temps passé dans les fonctions. Il permet de repérer les parties lentes d'une application avant de les optimiser.",
        """import cProfile

def calculer():
    total = 0
    for nombre in range(100000):
        total += nombre
    return total

cProfile.run("calculer()")""",
        "cProfile.run exécute la fonction et affiche les statistiques. On peut ainsi identifier les fonctions qui consomment le plus de temps.",
        "Crée une fonction qui effectue une boucle de 50 000 répétitions et mesure son exécution avec cProfile.",
        """import cProfile

def mon_calcul():
    return sum(range(50000))

cProfile.run("mon_calcul()")""",
        "Quel est le rôle principal de cProfile ?",
        listOf("Créer des interfaces", "Mesurer les performances des fonctions", "Créer des bases de données", "Installer Python"),
        1,
        "cProfile analyse l'exécution et aide à identifier les fonctions coûteuses."
    ),

    advancedLesson(
        "python-a-057",
        "Mesurer le temps avec timeit",
        "Comparer la vitesse de plusieurs instructions Python.",
        "timeit permet de mesurer précisément le temps d'exécution d'un petit morceau de code. Il est particulièrement utile pour comparer deux méthodes.",
        """import timeit

temps = timeit.timeit(
    "sum(range(1000))",
    number=1000
)

print("Temps :", temps)""",
        "timeit.timeit répète l'instruction 1 000 fois et retourne le temps total mesuré.",
        "Compare le temps nécessaire pour créer une liste avec une boucle et avec une compréhension de liste.",
        """import timeit

boucle = timeit.timeit(
    "[x for x in range(1000)]",
    number=1000
)

print("Temps :", boucle)""",
        "À quoi sert timeit ?",
        listOf("À mesurer le temps d'exécution", "À dessiner des graphiques", "À créer des classes", "À supprimer des fichiers"),
        0,
        "timeit mesure le temps nécessaire à l'exécution d'un code."
    ),

    advancedLesson(
        "python-a-058",
        "Surveiller la mémoire avec tracemalloc",
        "Observer la consommation mémoire d'un programme.",
        "tracemalloc permet de suivre les allocations de mémoire effectuées par Python. Il aide à comprendre quelles opérations utilisent beaucoup de mémoire.",
        """import tracemalloc

tracemalloc.start()

nombres = [x for x in range(10000)]

actuelle, maximum = tracemalloc.get_traced_memory()

print("Mémoire actuelle :", actuelle)
print("Pic mémoire :", maximum)

tracemalloc.stop()""",
        "start démarre le suivi. get_traced_memory retourne la mémoire actuelle et le maximum observé. stop arrête le suivi.",
        "Démarre tracemalloc, crée une liste de 5 000 nombres et affiche la mémoire utilisée.",
        """import tracemalloc

tracemalloc.start()
donnees = list(range(5000))

actuelle, maximum = tracemalloc.get_traced_memory()
print(actuelle, maximum)

tracemalloc.stop()""",
        "Quel module permet de suivre les allocations mémoire ?",
        listOf("timeit", "sqlite3", "tracemalloc", "pathlib"),
        2,
        "tracemalloc suit les allocations mémoire réalisées par Python."
    ),

    advancedLesson(
        "python-a-059",
        "Manipuler les chemins avec pathlib",
        "Gérer les fichiers et dossiers avec des objets Path.",
        "pathlib fournit une manière moderne de manipuler les chemins de fichiers. On peut vérifier l'existence d'un fichier, lire son nom et construire des chemins.",
        """from pathlib import Path

dossier = Path("documents")
fichier = dossier / "cours.txt"

print(fichier.name)
print(fichier.suffix)
print(dossier.exists())""",
        "Path crée un objet représentant un chemin. L'opérateur / permet de construire un chemin sans concaténer manuellement les textes.",
        "Crée un chemin vers le fichier notes.txt dans le dossier Python et affiche son extension.",
        """from pathlib import Path

fichier = Path("Python") / "notes.txt"
print(fichier.suffix)
print(fichier.name)""",
        "Quel est l'avantage de pathlib ?",
        listOf("Manipuler les chemins de fichiers facilement", "Créer des animations", "Gérer les mots de passe", "Remplacer les boucles"),
        0,
        "pathlib simplifie la manipulation portable des chemins de fichiers."
    ),

    advancedLesson(
        "python-a-060",
        "Copier et organiser les fichiers avec shutil",
        "Automatiser certaines opérations sur les fichiers.",
        "shutil fournit des fonctions pour copier, déplacer et supprimer des fichiers ou des dossiers. Les opérations de suppression doivent être utilisées avec prudence.",
        """import shutil
from pathlib import Path

source = Path("rapport.txt")
destination = Path("copie_rapport.txt")

if source.exists():
    shutil.copy2(source, destination)
    print("Copie terminée")""",
        "copy2 copie le fichier et conserve plusieurs métadonnées. Le programme vérifie d'abord que le fichier source existe.",
        "Écris un programme qui copie image.png vers image_backup.png uniquement si le fichier source existe.",
        """import shutil
from pathlib import Path

source = Path("image.png")

if source.exists():
    shutil.copy2(source, "image_backup.png")
    print("Sauvegarde créée")
else:
    print("Fichier introuvable")""",
        "Quelle fonction copie un fichier en conservant ses métadonnées ?",
        listOf("shutil.copy2()", "Path.remove()", "timeit.copy()", "os.print()"),
        0,
        "shutil.copy2 copie un fichier avec ses métadonnées."
    ),

    advancedLesson(
        "python-a-061",
        "Créer des fichiers temporaires",
        "Utiliser des fichiers temporaires sans encombrer un dossier.",
        "Le module tempfile crée des fichiers et dossiers temporaires. Ils sont utiles pour les traitements intermédiaires et les tests.",
        """import tempfile
from pathlib import Path

with tempfile.TemporaryDirectory() as dossier:
    fichier = Path(dossier) / "test.txt"
    fichier.write_text("Bonjour Python", encoding="utf-8")
    print(fichier.read_text(encoding="utf-8"))

print("Dossier temporaire fermé")""",
        "TemporaryDirectory crée un dossier temporaire. Le bloc with garantit son nettoyage à la sortie du bloc.",
        "Crée un dossier temporaire, écris le texte Test dans un fichier resultat.txt et relis son contenu.",
        """import tempfile
from pathlib import Path

with tempfile.TemporaryDirectory() as dossier:
    fichier = Path(dossier) / "resultat.txt"
    fichier.write_text("Test", encoding="utf-8")
    print(fichier.read_text(encoding="utf-8"))""",
        "Pourquoi utiliser tempfile ?",
        listOf("Créer des fichiers temporaires", "Créer des classes", "Mesurer le processeur", "Installer des bibliothèques"),
        0,
        "tempfile facilite la création et le nettoyage des fichiers temporaires."
    ),

    advancedLesson(
        "python-a-062",
        "Exécuter des commandes avec subprocess",
        "Lancer un programme externe de manière contrôlée.",
        "subprocess permet de lancer des programmes externes depuis Python. Il faut éviter shell=True avec des données non fiables et préférer une liste d'arguments.",
        """import subprocess
import sys

resultat = subprocess.run(
    [sys.executable, "--version"],
    capture_output=True,
    text=True,
    check=True
)

print(resultat.stdout)""",
        "sys.executable fournit le chemin de l'interpréteur Python. subprocess.run lance la commande et capture sa sortie.",
        "Lance l'interpréteur Python avec l'option --version et affiche sa sortie.",
        """import subprocess
import sys

resultat = subprocess.run(
    [sys.executable, "--version"],
    capture_output=True,
    text=True
)

print(resultat.stdout or resultat.stderr)""",
        "Quelle approche est préférable pour lancer une commande externe ?",
        listOf("Construire une commande non vérifiée avec shell=True", "Utiliser une liste d'arguments avec subprocess.run", "Utiliser print uniquement", "Supprimer sys"),
        1,
        "Une liste d'arguments évite les risques liés à l'interprétation du shell."
    ),

    advancedLesson(
        "python-a-063",
        "Variables d'environnement",
        "Lire les paramètres fournis par l'environnement du système.",
        "Les variables d'environnement permettent de configurer une application sans écrire toutes les valeurs directement dans le code. Elles peuvent contenir des paramètres de fonctionnement.",
        """import os

mode = os.environ.get("APP_MODE", "development")

print("Mode :", mode)""",
        "os.environ.get lit une variable d'environnement. Si elle n'existe pas, la valeur development est utilisée.",
        "Lis la variable APP_NAME et utilise LENGE CODER comme valeur par défaut.",
        """import os

nom = os.environ.get("APP_NAME", "LENGE CODER")
print(nom)""",
        "Pourquoi utiliser les variables d'environnement ?",
        listOf("Configurer une application sans modifier son code", "Créer des images", "Remplacer Python", "Dessiner des interfaces"),
        0,
        "Les variables d'environnement séparent la configuration du code. Les secrets ne doivent pas être affichés dans les journaux."
    ),

    advancedLesson(
        "python-a-064",
        "Créer des structures avec dataclasses",
        "Écrire des classes de données plus simplement.",
        "Le décorateur dataclass génère automatiquement certaines méthodes utiles, comme le constructeur __init__. Il convient aux objets qui servent principalement à stocker des données.",
        """from dataclasses import dataclass

@dataclass
class Etudiant:
    nom: str
    age: int
    niveau: str

etudiant = Etudiant("Amina", 20, "Avancé")
print(etudiant.nom)
print(etudiant)""",
        "dataclass génère automatiquement le constructeur et une représentation textuelle. Les annotations indiquent les types attendus.",
        "Crée une dataclass Produit avec les champs nom et prix, puis affiche un produit.",
        """from dataclasses import dataclass

@dataclass
class Produit:
    nom: str
    prix: float

produit = Produit("Clavier", 25.5)
print(produit)""",
        "Quel est le rôle de @dataclass ?",
        listOf("Simplifier les classes destinées aux données", "Créer une base SQL", "Compiler Python", "Lancer des commandes système"),
        0,
        "dataclass génère automatiquement plusieurs méthodes pour les classes de données."
    ),

    advancedLesson(
        "python-a-065",
        "Typage avancé avec Protocol",
        "Définir des comportements attendus sans imposer une classe précise.",
        "Protocol du module typing permet de décrire une interface structurelle. Une classe peut respecter ce contrat en fournissant les méthodes attendues, même sans hériter directement du protocole.",
        """from typing import Protocol

class Payable(Protocol):
    def payer(self, montant: float) -> bool:
        ...

class Portefeuille:
    def payer(self, montant: float) -> bool:
        print("Paiement :", montant)
        return True

def effectuer_paiement(compte: Payable):
    return compte.payer(50.0)

effectuer_paiement(Portefeuille())""",
        "Payable décrit une méthode payer. Portefeuille possède cette méthode et peut donc être utilisé comme objet compatible avec ce protocole.",
        "Définis un protocole Affichable avec une méthode afficher, puis crée une classe Message qui respecte ce contrat.",
        """from typing import Protocol

class Affichable(Protocol):
    def afficher(self) -> None:
        ...

class Message:
    def afficher(self) -> None:
        print("Bonjour LENGE CODER")

def montrer(objet: Affichable):
    objet.afficher()

montrer(Message())""",
        "Que décrit principalement un Protocol ?",
        listOf("Un comportement attendu par un objet", "Une base de données", "Un fichier image", "Une boucle répétitive"),
        0,
        "Protocol décrit une interface structurelle basée sur les méthodes et attributs attendus."
    )
)
