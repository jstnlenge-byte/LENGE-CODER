package com.lenge.coder

fun pythonExpertLessonsPart4(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-e-061",
        "Journalisation avancée avec les handlers",
        "Enregistrer les événements dans plusieurs destinations.",
        "Les handlers déterminent où les messages de logging sont envoyés. FileHandler écrit dans un fichier et StreamHandler dans la console. Plusieurs handlers peuvent être associés au même logger.",
        """import logging

logger = logging.getLogger("application")
logger.setLevel(logging.INFO)

console = logging.StreamHandler()
file = logging.FileHandler("application.log", encoding="utf-8")

logger.addHandler(console)
logger.addHandler(file)

logger.info("Application démarrée")""",
        "Le logger reçoit le message INFO. Les deux handlers le transmettent à leur destination : la console et le fichier application.log.",
        "Crée un logger qui écrit un message dans la console et dans un fichier nommé activite.log.",
        """import logging

logger = logging.getLogger("activite")
logger.setLevel(logging.INFO)

console = logging.StreamHandler()
fichier = logging.FileHandler("activite.log", encoding="utf-8")

logger.addHandler(console)
logger.addHandler(fichier)

logger.info("Activité enregistrée")""",
        "Quel objet permet d'envoyer les logs dans un fichier ?",
        listOf("FileHandler", "ListHandler", "FileWriterLogger", "PrintHandler"),
        0,
        "FileHandler est le handler standard destiné à écrire les messages dans un fichier."
    ),

    advancedLesson(
        "python-e-062",
        "Filtres et adaptateurs de logging",
        "Personnaliser les informations enregistrées dans les logs.",
        "Un Filter permet d'accepter ou de rejeter certains messages. LoggerAdapter ajoute des informations contextuelles aux messages, par exemple un identifiant de session ou le nom d'un utilisateur.",
        """import logging

class FiltreImportant(logging.Filter):
    def filter(self, record):
        return "IMPORTANT" in record.getMessage()

logger = logging.getLogger("app")
logger.setLevel(logging.INFO)
logger.addFilter(FiltreImportant())
logger.addHandler(logging.StreamHandler())

logger.info("Message ordinaire")
logger.info("IMPORTANT : sauvegarde terminée")""",
        "Le filtre examine le texte du message. Seul celui qui contient IMPORTANT est transmis.",
        "Écris un filtre qui accepte uniquement les messages contenant ERREUR.",
        """import logging

class FiltreErreur(logging.Filter):
    def filter(self, record):
        return "ERREUR" in record.getMessage()

logger = logging.getLogger("test")
logger.setLevel(logging.INFO)
logger.addFilter(FiltreErreur())
logger.addHandler(logging.StreamHandler())

logger.info("ERREUR : connexion impossible")""",
        "Quelle méthode un filtre personnalisé doit-il généralement définir ?",
        listOf("filter", "accept_message", "check_log", "validate"),
        0,
        "La méthode filter reçoit un enregistrement et retourne True ou False."
    ),

    advancedLesson(
        "python-e-063",
        "Configuration avec configparser",
        "Séparer les paramètres d'une application du code.",
        "Le module configparser lit les fichiers de configuration au format INI. Les paramètres sont organisés en sections et peuvent être récupérés sous forme de chaînes ou convertis en nombres et booléens.",
        """import configparser

config = configparser.ConfigParser()
config["application"] = {
    "nom": "LENGE CODER",
    "version": "1.0",
    "mode_debug": "true"
}

print(config["application"]["nom"])
print(config.getboolean("application", "mode_debug"))

with open("config.ini", "w", encoding="utf-8") as fichier:
    config.write(fichier)""",
        "ConfigParser crée une section application. Les paramètres peuvent ensuite être lus et sauvegardés dans config.ini.",
        "Crée une section serveur contenant le nom localhost et le port 8080, puis affiche le port comme entier.",
        """import configparser

config = configparser.ConfigParser()
config["serveur"] = {"nom": "localhost", "port": "8080"}

port = config.getint("serveur", "port")
print(port)""",
        "Quelle méthode convertit directement une valeur de configuration en entier ?",
        listOf("getint", "getnumber", "to_integer", "readint"),
        0,
        "getint lit une option et la convertit en entier."
    ),

    advancedLesson(
        "python-e-064",
        "Créer des commandes avec argparse",
        "Construire des programmes Python pilotés depuis le terminal.",
        "argparse analyse les arguments transmis au programme depuis la ligne de commande. Il permet de définir des options, des arguments obligatoires, des types et des valeurs par défaut.",
        """import argparse

parser = argparse.ArgumentParser(description="Calculatrice")
parser.add_argument("nombre", type=float)
parser.add_argument("--double", action="store_true")

args = parser.parse_args()

resultat = args.nombre * 2 if args.double else args.nombre
print(resultat)""",
        "Le premier argument est converti en nombre décimal. L'option --double décide si le nombre doit être multiplié par deux.",
        "Crée un programme qui reçoit un nom obligatoire et affiche Bonjour suivi de ce nom.",
        """import argparse

parser = argparse.ArgumentParser()
parser.add_argument("nom")
args = parser.parse_args()

print(f"Bonjour {args.nom}")""",
        "Quel objet analyse les arguments de la ligne de commande ?",
        listOf("ArgumentParser", "CommandReader", "TerminalParser", "InputManager"),
        0,
        "ArgumentParser définit et analyse les arguments transmis au programme."
    ),

    advancedLesson(
        "python-e-065",
        "Exécuter des commandes avec subprocess",
        "Communiquer avec des programmes externes de manière contrôlée.",
        "subprocess permet de lancer des programmes externes. Utiliser une liste d'arguments avec shell=False est généralement plus sûr que de construire une commande shell à partir de texte non fiable.",
        """import subprocess

resultat = subprocess.run(
    ["python", "--version"],
    capture_output=True,
    text=True,
    check=True
)

print(resultat.stdout or resultat.stderr)""",
        "run lance le programme. capture_output récupère les sorties et check=True déclenche une exception si la commande échoue.",
        "Lance une commande Python qui affiche le texte Bonjour en utilisant une liste d'arguments et sans shell.",
        """import subprocess

resultat = subprocess.run(
    ["python", "-c", "print('Bonjour')"],
    capture_output=True,
    text=True,
    check=True
)

print(resultat.stdout)""",
        "Quelle valeur est recommandée pour éviter l'interprétation par un shell ?",
        listOf("shell=False", "shell=True", "shell=auto", "shell=admin"),
        0,
        "shell=False évite de faire interpréter la commande par un shell. Une liste d'arguments est également recommandée."
    ),

    advancedLesson(
        "python-e-066",
        "Fichiers temporaires avec tempfile",
        "Créer des fichiers et dossiers temporaires de manière fiable.",
        "Le module tempfile fournit des outils pour créer des ressources temporaires. TemporaryDirectory et NamedTemporaryFile facilitent leur nettoyage automatique à la fin d'un bloc with.",
        """import tempfile
from pathlib import Path

with tempfile.TemporaryDirectory() as dossier:
    fichier = Path(dossier) / "test.txt"
    fichier.write_text("Données temporaires", encoding="utf-8")
    print(fichier.read_text(encoding="utf-8"))""",
        "Un dossier temporaire est créé. Le fichier est utilisé pendant le bloc with, puis le dossier est automatiquement supprimé.",
        "Crée un dossier temporaire et écris un fichier donnees.txt contenant le texte Test.",
        """import tempfile
from pathlib import Path

with tempfile.TemporaryDirectory() as dossier:
    fichier = Path(dossier) / "donnees.txt"
    fichier.write_text("Test", encoding="utf-8")
    print(fichier.read_text(encoding="utf-8"))""",
        "Quel objet crée un dossier temporaire avec nettoyage automatique ?",
        listOf("TemporaryDirectory", "PermanentFolder", "AutoDeleteFile", "TempPath"),
        0,
        "TemporaryDirectory gère la création et la suppression du dossier temporaire."
    ),

    advancedLesson(
        "python-e-067",
        "Gestion des fichiers avec shutil",
        "Copier, déplacer et supprimer des fichiers et dossiers.",
        "shutil fournit des opérations de haut niveau sur les fichiers. copy2 conserve davantage de métadonnées que copy. copytree copie un dossier et rmtree supprime récursivement un dossier.",
        """import shutil
from pathlib import Path

source = Path("source.txt")
destination = Path("copie.txt")

source.write_text("Document important", encoding="utf-8")
shutil.copy2(source, destination)

print(destination.read_text(encoding="utf-8"))""",
        "copy2 copie le fichier source vers la destination en conservant ses principales métadonnées.",
        "Crée un fichier original.txt et copie-le vers sauvegarde.txt avec shutil.",
        """import shutil
from pathlib import Path

original = Path("original.txt")
original.write_text("Sauvegarde", encoding="utf-8")

shutil.copy2(original, "sauvegarde.txt")
print(Path("sauvegarde.txt").exists())""",
        "Quelle fonction copie récursivement un dossier ?",
        listOf("copytree", "copyfileone", "duplicate_folder", "movefile"),
        0,
        "copytree copie un dossier ainsi que son contenu."
    ),

    advancedLesson(
        "python-e-068",
        "Créer des archives ZIP",
        "Compresser et extraire plusieurs fichiers.",
        "Le module zipfile permet de créer et de lire des archives ZIP. ZipFile peut être utilisé avec with. Il faut vérifier les fichiers extraits et éviter d'extraire une archive provenant d'une source non fiable sans contrôle.",
        """from zipfile import ZipFile

with ZipFile("documents.zip", "w") as archive:
    archive.write("rapport.txt")
    archive.write("notes.txt")

with ZipFile("documents.zip", "r") as archive:
    print(archive.namelist())""",
        "Le mode w crée l'archive. namelist retourne les noms des fichiers contenus dans celle-ci.",
        "Crée une archive nommee sauvegarde.zip contenant fichier.txt.",
        """from zipfile import ZipFile

with open("fichier.txt", "w", encoding="utf-8") as f:
    f.write("Données")

with ZipFile("sauvegarde.zip", "w") as archive:
    archive.write("fichier.txt")

print("Archive créée")""",
        "Quelle méthode affiche les noms des fichiers d'une archive ?",
        listOf("namelist", "listfiles", "showzip", "getnames"),
        0,
        "namelist renvoie la liste des noms présents dans l'archive."
    ),

    advancedLesson(
        "python-e-069",
        "Archives TAR et sécurité",
        "Manipuler les archives TAR sans exposer le système.",
        "tarfile lit et crée des archives TAR. L'extraction d'une archive non fiable peut être dangereuse si elle contient des chemins qui sortent du dossier cible. Il faut vérifier les membres et utiliser les protections d'extraction disponibles dans la version de Python utilisée.",
        """import tarfile

with tarfile.open("sauvegarde.tar", "w") as archive:
    archive.add("rapport.txt")

with tarfile.open("sauvegarde.tar", "r") as archive:
    for membre in archive.getmembers():
        print(membre.name, membre.size)""",
        "getmembers retourne les éléments de l'archive. On peut inspecter leurs noms avant toute extraction.",
        "Ouvre une archive TAR en lecture et affiche le nom de chaque membre sans extraire les fichiers.",
        """import tarfile

with tarfile.open("sauvegarde.tar", "r") as archive:
    for membre in archive.getmembers():
        print(membre.name)""",
        "Quel risque existe lors de l'extraction d'une archive non fiable ?",
        listOf("Écriture hors du dossier cible", "Augmentation automatique de la RAM", "Modification du langage Python", "Conversion des fichiers en images"),
        0,
        "Des chemins malveillants peuvent tenter d'écrire des fichiers en dehors du dossier prévu."
    ),

    advancedLesson(
        "python-e-070",
        "Compression avec gzip",
        "Réduire la taille des fichiers.",
        "Le module gzip permet de lire et écrire des fichiers compressés au format GZIP. Il fonctionne avec des flux binaires et peut être utilisé avec pathlib pour manipuler les fichiers.",
        """import gzip

texte = b"Apprendre Python avec LENGE CODER"

with gzip.open("message.gz", "wb") as fichier:
    fichier.write(texte)

with gzip.open("message.gz", "rb") as fichier:
    contenu = fichier.read()

print(contenu.decode("utf-8"))""",
        "wb écrit des données binaires compressées. rb relit les données et decode transforme les octets en texte.",
        "Compresse le texte Python Expert dans un fichier texte.gz, puis relis-le.",
        """import gzip

with gzip.open("texte.gz", "wt", encoding="utf-8") as fichier:
    fichier.write("Python Expert")

with gzip.open("texte.gz", "rt", encoding="utf-8") as fichier:
    print(fichier.read())""",
        "Quelle extension est généralement utilisée pour un fichier GZIP ?",
        listOf(".gz", ".zipx", ".pyc", ".data"),
        0,
        ".gz est l'extension habituelle des fichiers compressés au format GZIP."
    ),

    advancedLesson(
        "python-e-071",
        "Expressions régulières et groupes nommés",
        "Extraire des informations structurées depuis un texte.",
        "Le module re permet de rechercher des motifs. Les groupes nommés utilisent la syntaxe (?P<nom>...) et rendent les résultats plus lisibles avec groupdict.",
        """import re

motif = r"(?P<nom>[A-Za-z]+) (?P<age>\\d+)"
texte = "Justin 20"

resultat = re.search(motif, texte)

if resultat:
    print(resultat.groupdict())""",
        "Le motif capture le nom et l'âge séparément. groupdict retourne un dictionnaire associant les noms des groupes à leurs valeurs.",
        "Écris une expression régulière qui extrait le prénom et le numéro d'un texte comme Alice 25.",
        """import re

motif = r"(?P<prenom>[A-Za-z]+) (?P<numero>\\d+)"
resultat = re.search(motif, "Alice 25")

if resultat:
    print(resultat.groupdict())""",
        "Quelle syntaxe crée un groupe nommé dans une expression régulière Python ?",
        listOf("(?P<nom>...)", "(<nom>...)", "[P:nom]", "{nom}"),
        0,
        "La syntaxe (?P<nom>...) crée un groupe nommé accessible par son nom."
    ),

    advancedLesson(
        "python-e-072",
        "Compiler et optimiser les expressions régulières",
        "Réutiliser efficacement des motifs de recherche.",
        "re.compile prépare une expression régulière que l'on peut réutiliser plusieurs fois. Des indicateurs comme re.IGNORECASE permettent de modifier le comportement du motif.",
        """import re

motif = re.compile(r"python", re.IGNORECASE)

textes = ["Python", "PYTHON", "Java"]

for texte in textes:
    if motif.search(texte):
        print(texte)""",
        "Le motif est compilé une fois. search vérifie ensuite chaque texte sans tenir compte des majuscules.",
        "Compile un motif qui recherche le mot coder sans distinction entre majuscules et minuscules.",
        """import re

motif = re.compile("coder", re.IGNORECASE)

print(bool(motif.search("CODER")))""",
        "Quelle fonction compile un motif réutilisable ?",
        listOf("re.compile", "re.prepare", "re.build", "re.optimize"),
        0,
        "re.compile retourne un objet expression régulière réutilisable."
    ),

    advancedLesson(
        "python-e-073",
        "Unicode et normalisation des textes",
        "Comparer correctement des textes contenant des caractères Unicode.",
        "Deux textes visuellement identiques peuvent avoir des représentations Unicode différentes. unicodedata.normalize permet de normaliser leur représentation. NFC compose les caractères lorsque c'est possible.",
        """import unicodedata

texte = "cafe\\u0301"
normalise = unicodedata.normalize("NFC", texte)

print(texte == normalise)
print(normalise)""",
        "Le texte initial contient un accent combiné. NFC le normalise sous une représentation composée lorsque possible.",
        "Normalise le texte A suivi d'un accent combiné grave avec la forme NFC.",
        """import unicodedata

texte = "A\\u0300"
resultat = unicodedata.normalize("NFC", texte)

print(resultat)""",
        "Quel module fournit normalize ?",
        listOf("unicodedata", "texttools", "unicodeconvert", "string"),
        0,
        "unicodedata.normalize fournit les formes de normalisation Unicode."
    ),

    advancedLesson(
        "python-e-074",
        "Dates, fuseaux horaires et ZoneInfo",
        "Manipuler des dates avec des fuseaux horaires réels.",
        "datetime représente les dates et heures. ZoneInfo, disponible dans zoneinfo, permet d'utiliser les règles des fuseaux horaires IANA. Une date consciente du fuseau est préférable pour représenter un instant réel.",
        """from datetime import datetime
from zoneinfo import ZoneInfo

lusaka = datetime.now(ZoneInfo("Africa/Lusaka"))
paris = lusaka.astimezone(ZoneInfo("Europe/Paris"))

print("Lusaka :", lusaka)
print("Paris :", paris)""",
        "La date est créée dans le fuseau de Lusaka puis convertie vers le fuseau de Paris.",
        "Affiche l'heure actuelle à Tokyo avec ZoneInfo.",
        """from datetime import datetime
from zoneinfo import ZoneInfo

heure = datetime.now(ZoneInfo("Asia/Tokyo"))
print(heure)""",
        "Quel module contient ZoneInfo ?",
        listOf("zoneinfo", "timezoneinfo", "clockzones", "datetimezone"),
        0,
        "ZoneInfo est fourni par le module standard zoneinfo."
    ),

    advancedLesson(
        "python-e-075",
        "Calculs financiers avec Decimal",
        "Éviter les erreurs d'arrondi des nombres flottants.",
        "Les nombres float utilisent une représentation binaire qui peut produire des approximations. Decimal permet des calculs décimaux contrôlés. Pour des montants financiers, construis généralement Decimal à partir de chaînes.",
        """from decimal import Decimal

prix = Decimal("19.99")
quantite = Decimal("3")
total = prix * quantite

print(total)
print(total.quantize(Decimal("0.01")))""",
        "Les valeurs sont construites à partir de chaînes. quantize impose ici deux chiffres après la virgule.",
        "Calcule le prix de trois articles coûtant chacun 12.50 et affiche deux décimales.",
        """from decimal import Decimal

prix = Decimal("12.50")
total = prix * Decimal("3")

print(total.quantize(Decimal("0.01")))""",
        "Pourquoi utiliser Decimal pour les montants ?",
        listOf("Pour maîtriser les calculs décimaux", "Pour accélérer les vidéos", "Pour créer des fichiers", "Pour convertir Python en Java"),
        0,
        "Decimal permet de contrôler la précision et les règles d'arrondi des calculs décimaux."
    ),

    advancedLesson(
        "python-e-076",
        "Fractions et arithmétique exacte",
        "Représenter des nombres rationnels sans approximation flottante.",
        "fractions.Fraction représente une fraction sous forme rationnelle. Elle simplifie automatiquement les fractions et permet d'effectuer des calculs exacts lorsque les valeurs sont rationnelles.",
        """from fractions import Fraction

a = Fraction(1, 3)
b = Fraction(1, 6)

resultat = a + b

print(resultat)
print(float(resultat))""",
        "La somme de 1/3 et 1/6 est représentée exactement sous la forme 1/2. float convertit ensuite le résultat en nombre décimal.",
        "Additionne 2/5 et 1/5 avec Fraction.",
        """from fractions import Fraction

resultat = Fraction(2, 5) + Fraction(1, 5)
print(resultat)""",
        "Quelle classe représente une fraction rationnelle ?",
        listOf("Fraction", "RatioFloat", "RationalNumber", "ExactDecimal"),
        0,
        "Fraction représente des nombres rationnels sous forme de numérateur et dénominateur."
    ),

    advancedLesson(
        "python-e-077",
        "Statistiques avec le module statistics",
        "Analyser des séries de données numériques.",
        "statistics fournit des fonctions statistiques courantes. mean calcule la moyenne, median la médiane, multimode les modes et stdev l'écart-type d'un échantillon.",
        """import statistics

notes = [12, 14, 15, 14, 18]

print("Moyenne :", statistics.mean(notes))
print("Médiane :", statistics.median(notes))
print("Modes :", statistics.multimode(notes))
print("Écart-type :", statistics.stdev(notes))""",
        "Les fonctions calculent différentes mesures sur la même série de notes. stdev utilise l'écart-type d'un échantillon.",
        "Calcule la moyenne et la médiane des valeurs 10, 12, 14, 16.",
        """import statistics

valeurs = [10, 12, 14, 16]

print(statistics.mean(valeurs))
print(statistics.median(valeurs))""",
        "Quelle fonction calcule la médiane ?",
        listOf("median", "average_mode", "middle_value", "center"),
        0,
        "statistics.median calcule la valeur centrale après classement des données."
    ),

    advancedLesson(
        "python-e-078",
        "Compter les éléments avec Counter",
        "Analyser rapidement la fréquence des valeurs.",
        "collections.Counter est un dictionnaire spécialisé qui compte les occurrences des éléments d'un itérable. most_common retourne les éléments les plus fréquents avec leurs nombres d'occurrences.",
        """from collections import Counter

langages = ["Python", "Java", "Python", "Kotlin", "Python", "Java"]

compteur = Counter(langages)

print(compteur)
print(compteur.most_common(2))""",
        "Counter compte chaque langage. most_common(2) affiche les deux langages les plus fréquents.",
        "Compte les occurrences des lettres dans le mot programmation.",
        """from collections import Counter

compteur = Counter("programmation")
print(compteur)
print(compteur.most_common(1))""",
        "Quelle méthode retourne les éléments les plus fréquents ?",
        listOf("most_common", "top_values", "frequent_items", "max_count"),
        0,
        "most_common permet de récupérer les éléments classés par fréquence."
    ),

    advancedLesson(
        "python-e-079",
        "Dictionnaires automatiques avec defaultdict",
        "Simplifier la création de groupes et de listes par clé.",
        "defaultdict appartient à collections. Il utilise une fonction factory pour créer automatiquement une valeur par défaut lorsqu'une clé inexistante est consultée.",
        """from collections import defaultdict

groupes = defaultdict(list)

groupes["Python"].append("Alice")
groupes["Python"].append("Justin")
groupes["Java"].append("Paul")

print(dict(groupes))""",
        "list crée une liste vide lorsqu'une nouvelle clé est utilisée. append ajoute ensuite les valeurs dans cette liste.",
        "Regroupe les noms Alice et Paul dans le groupe A, et Justin dans le groupe B.",
        """from collections import defaultdict

groupes = defaultdict(list)

groupes["A"].append("Alice")
groupes["A"].append("Paul")
groupes["B"].append("Justin")

print(dict(groupes))""",
        "Quel argument crée une liste vide pour chaque nouvelle clé ?",
        listOf("list", "dict", "set", "tuple"),
        0,
        "defaultdict(list) utilise list comme factory pour créer une liste vide."
    ),

    advancedLesson(
        "python-e-080",
        "Files performantes avec deque",
        "Créer des files et des historiques avec des opérations rapides.",
        "collections.deque est une file à double extrémité. Elle permet d'ajouter ou de retirer des éléments à gauche et à droite efficacement. maxlen peut limiter automatiquement sa taille.",
        """from collections import deque

historique = deque(maxlen=3)

for action in ["ouvrir", "modifier", "enregistrer", "fermer"]:
    historique.append(action)

print(historique)

historique.appendleft("démarrer")
print(historique)""",
        "La file conserve au maximum trois éléments. Lorsqu'un nouvel élément arrive, l'élément le plus ancien est automatiquement retiré.",
        "Crée une deque de capacité 4, ajoute les nombres 1, 2, 3 puis ajoute 0 au début.",
        """from collections import deque

file = deque([1, 2, 3], maxlen=4)
file.appendleft(0)

print(file)""",
        "Quelle méthode ajoute un élément au début d'une deque ?",
        listOf("appendleft", "addfirst", "insertstart", "pushfront"),
        0,
        "appendleft ajoute un élément à l'extrémité gauche de la deque."
    )
)
