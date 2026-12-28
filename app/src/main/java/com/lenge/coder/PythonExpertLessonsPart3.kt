package com.lenge.coder

fun pythonExpertLessonsPart3() = listOf(

    advancedLesson(
        id = "python-e-041",
        title = "Manipuler les fichiers avec pathlib",
        objective = "Utiliser une API moderne pour gérer les chemins et fichiers.",
        explanation = "pathlib.Path représente un chemin de fichier. Il permet de créer des chemins, vérifier leur existence, lire et écrire des fichiers avec une syntaxe orientée objet.",
        exampleCode = """
from pathlib import Path

fichier = Path("message.txt")
fichier.write_text("Bonjour Python", encoding="utf-8")

print(fichier.exists())
print(fichier.read_text(encoding="utf-8"))
""".trimIndent(),
        codeWalkthrough = "Path représente le fichier. write_text() écrit son contenu et read_text() le relit.",
        exercise = "Crée un fichier notes.txt, écris Python Expert dedans puis affiche son contenu.",
        correction = """
from pathlib import Path

fichier = Path("notes.txt")
fichier.write_text("Python Expert", encoding="utf-8")
print(fichier.read_text(encoding="utf-8"))
""".trimIndent(),
        question = "Quelle classe de pathlib représente un chemin ?",
        answers = listOf("File", "Path", "Directory", "Folder"),
        correctAnswerIndex = 1,
        quizExplanation = "Path est la classe centrale du module pathlib."
    ),

    advancedLesson(
        id = "python-e-042",
        title = "Parcourir les dossiers récursivement",
        objective = "Rechercher des fichiers dans une arborescence.",
        explanation = "Path.rglob() parcourt récursivement un dossier en recherchant les chemins correspondant à un motif. Cela permet de retrouver des fichiers dans les sous-dossiers.",
        exampleCode = """
from pathlib import Path

dossier = Path("projet")

for fichier in dossier.rglob("*.py"):
    print(fichier)
""".trimIndent(),
        codeWalkthrough = "rglob recherche tous les fichiers Python dans le dossier et ses sous-dossiers.",
        exercise = "Écris un programme qui affiche tous les fichiers .txt d'un dossier nommé documents.",
        correction = """
from pathlib import Path

dossier = Path("documents")

for fichier in dossier.rglob("*.txt"):
    print(fichier)
""".trimIndent(),
        question = "Quelle méthode recherche récursivement des chemins selon un motif ?",
        answers = listOf("rglob()", "append()", "split()", "format()"),
        correctAnswerIndex = 0,
        quizExplanation = "rglob() recherche dans le dossier et tous ses sous-dossiers."
    ),

    advancedLesson(
        id = "python-e-043",
        title = "Sérialiser des données avec JSON",
        objective = "Convertir des structures Python en données JSON.",
        explanation = "Le module json permet de convertir des dictionnaires et listes en texte JSON avec dumps(), et de reconstruire des objets Python avec loads().",
        exampleCode = """
import json

utilisateur = {
    "nom": "Justin",
    "actif": True,
    "points": 150
}

texte = json.dumps(utilisateur, indent=4)
print(texte)

objet = json.loads(texte)
print(objet["nom"])
""".trimIndent(),
        codeWalkthrough = "dumps() produit du texte JSON. loads() transforme ce texte en structure Python.",
        exercise = "Convertis un dictionnaire contenant un nom et un âge en JSON, puis récupère son âge.",
        correction = """
import json

personne = {"nom": "Alex", "age": 25}
texte = json.dumps(personne)
resultat = json.loads(texte)

print(resultat["age"])
""".trimIndent(),
        question = "Quelle fonction transforme un objet Python en texte JSON ?",
        answers = listOf("json.loads()", "json.dumps()", "json.open()", "json.parse_file()"),
        correctAnswerIndex = 1,
        quizExplanation = "json.dumps() sérialise un objet Python en chaîne JSON."
    ),

    advancedLesson(
        id = "python-e-044",
        title = "Sérialiser et désérialiser avec pickle",
        objective = "Sauvegarder des objets Python dans un fichier binaire.",
        explanation = "pickle permet de sérialiser certains objets Python en données binaires. dump() écrit un objet dans un fichier et load() le reconstruit. Ne jamais charger un fichier pickle provenant d'une source non fiable : son contenu peut exécuter du code.",
        exampleCode = """
import pickle

donnees = {"score": 250, "niveau": 4}

with open("score.pkl", "wb") as fichier:
    pickle.dump(donnees, fichier)

with open("score.pkl", "rb") as fichier:
    resultat = pickle.load(fichier)

print(resultat)
""".trimIndent(),
        codeWalkthrough = "wb ouvre le fichier en écriture binaire. rb le rouvre en lecture binaire. dump et load réalisent la sérialisation.",
        exercise = "Sauvegarde une liste de scores dans un fichier pickle puis recharge-la.",
        correction = """
import pickle

scores = [10, 20, 30]

with open("scores.pkl", "wb") as fichier:
    pickle.dump(scores, fichier)

with open("scores.pkl", "rb") as fichier:
    resultat = pickle.load(fichier)

print(resultat)
""".trimIndent(),
        question = "Quel risque existe lorsqu'on charge un pickle non fiable ?",
        answers = listOf("Il devient toujours vide", "Il peut exécuter du code malveillant", "Il supprime Python", "Il bloque uniquement print()"),
        correctAnswerIndex = 1,
        quizExplanation = "La désérialisation pickle peut exécuter du code. Il faut uniquement charger des fichiers de confiance."
    ),

    advancedLesson(
        id = "python-e-045",
        title = "Lire et écrire des fichiers CSV",
        objective = "Traiter des données tabulaires avec le module csv.",
        explanation = "Le module csv lit et écrit des fichiers séparés par des délimiteurs. DictReader associe les colonnes à leurs noms et DictWriter écrit des dictionnaires sous forme de lignes.",
        exampleCode = """
import csv

lignes = [
    {"nom": "Amina", "score": 90},
    {"nom": "Paul", "score": 85}
]

with open("scores.csv", "w", newline="", encoding="utf-8") as fichier:
    champs = ["nom", "score"]
    writer = csv.DictWriter(fichier, fieldnames=champs)
    writer.writeheader()
    writer.writerows(lignes)
""".trimIndent(),
        codeWalkthrough = "DictWriter utilise les noms de colonnes. writeheader() écrit l'en-tête et writerows() écrit les données.",
        exercise = "Écris un fichier CSV contenant deux produits et leurs prix.",
        correction = """
import csv

produits = [
    {"nom": "Clavier", "prix": 20},
    {"nom": "Souris", "prix": 10}
]

with open("produits.csv", "w", newline="", encoding="utf-8") as fichier:
    writer = csv.DictWriter(
        fichier,
        fieldnames=["nom", "prix"]
    )
    writer.writeheader()
    writer.writerows(produits)
""".trimIndent(),
        question = "Quelle classe facilite la lecture de lignes CSV sous forme de dictionnaires ?",
        answers = listOf("DictReader", "Path", "JSONReader", "FileReader"),
        correctAnswerIndex = 0,
        quizExplanation = "csv.DictReader associe chaque valeur au nom de sa colonne."
    ),

    advancedLesson(
        id = "python-e-046",
        title = "Créer une base SQLite",
        objective = "Stocker des données dans une base relationnelle locale.",
        explanation = "sqlite3 est intégré à Python. connect() ouvre une connexion à une base SQLite. execute() exécute une requête SQL et commit() valide les modifications.",
        exampleCode = """
import sqlite3

connexion = sqlite3.connect("ecole.db")
curseur = connexion.cursor()

curseur.execute(
    "CREATE TABLE IF NOT EXISTS eleves (id INTEGER PRIMARY KEY, nom TEXT)"
)

curseur.execute(
    "INSERT INTO eleves (nom) VALUES (?)",
    ("Amina",)
)

connexion.commit()
connexion.close()
""".trimIndent(),
        codeWalkthrough = "La base est créée si elle n'existe pas. La table reçoit une ligne. Le point d'interrogation permet de passer le paramètre séparément.",
        exercise = "Crée une base boutique.db avec une table produits contenant un identifiant et un nom.",
        correction = """
import sqlite3

connexion = sqlite3.connect("boutique.db")

connexion.execute(
    "CREATE TABLE IF NOT EXISTS produits (id INTEGER PRIMARY KEY, nom TEXT)"
)

connexion.commit()
connexion.close()
""".trimIndent(),
        question = "Quelle méthode valide une transaction SQLite ?",
        answers = listOf("save()", "commit()", "finish()", "write()"),
        correctAnswerIndex = 1,
        quizExplanation = "commit() valide les changements effectués dans la transaction."
    ),

    advancedLesson(
        id = "python-e-047",
        title = "Utiliser les transactions SQLite",
        objective = "Garantir la cohérence des modifications d'une base.",
        explanation = "Une transaction regroupe plusieurs opérations qui doivent être validées ensemble. commit() confirme les changements et rollback() annule les changements non validés.",
        exampleCode = """
import sqlite3

connexion = sqlite3.connect("banque.db")

try:
    connexion.execute(
        "UPDATE comptes SET solde = solde - ? WHERE id = ?",
        (50, 1)
    )
    connexion.execute(
        "UPDATE comptes SET solde = solde + ? WHERE id = ?",
        (50, 2)
    )
    connexion.commit()
except sqlite3.Error:
    connexion.rollback()
    raise
finally:
    connexion.close()
""".trimIndent(),
        codeWalkthrough = "Les deux opérations sont validées ensemble. Si une erreur SQL survient avant commit, rollback annule la transaction.",
        exercise = "Écris un bloc transactionnel qui ajoute un produit et annule la transaction si une erreur SQLite survient.",
        correction = """
import sqlite3

connexion = sqlite3.connect("boutique.db")

try:
    connexion.execute(
        "INSERT INTO produits (nom) VALUES (?)",
        ("Écran",)
    )
    connexion.commit()
except sqlite3.Error:
    connexion.rollback()
    raise
finally:
    connexion.close()
""".trimIndent(),
        question = "Quelle méthode annule les modifications non validées ?",
        answers = listOf("commit()", "rollback()", "cancel_all()", "reset()"),
        correctAnswerIndex = 1,
        quizExplanation = "rollback() annule les changements de la transaction en cours."
    ),

    advancedLesson(
        id = "python-e-048",
        title = "Créer un client HTTP avec urllib",
        objective = "Envoyer une requête HTTP depuis Python.",
        explanation = "urllib.request permet d'envoyer des requêtes HTTP sans installer de bibliothèque externe. urlopen() ouvre une ressource et la réponse peut être lue comme des octets.",
        exampleCode = """
from urllib.request import urlopen

url = "https://example.com"

with urlopen(url, timeout=10) as reponse:
    contenu = reponse.read()

print(contenu[:100])
""".trimIndent(),
        codeWalkthrough = "urlopen envoie une requête. read() récupère les données. timeout limite le temps d'attente.",
        exercise = "Écris un programme qui demande une page HTTP et affiche son code de statut.",
        correction = """
from urllib.request import urlopen

with urlopen("https://example.com", timeout=10) as reponse:
    print(reponse.status)
""".trimIndent(),
        question = "Quel module standard permet d'envoyer des requêtes HTTP ?",
        answers = listOf("urllib.request", "sqlite3", "threading", "pathlib"),
        correctAnswerIndex = 0,
        quizExplanation = "urllib.request fournit des outils pour ouvrir des ressources et envoyer des requêtes."
    ),

    advancedLesson(
        id = "python-e-049",
        title = "Construire une requête HTTP personnalisée",
        objective = "Définir les en-têtes et la méthode d'une requête.",
        explanation = "urllib.request.Request permet de construire une requête avec une méthode HTTP, des en-têtes et éventuellement un corps. Les API peuvent ainsi recevoir des données structurées.",
        exampleCode = """
import json
from urllib.request import Request, urlopen

donnees = json.dumps({"nom": "Justin"}).encode("utf-8")

requete = Request(
    "https://httpbin.org/post",
    data=donnees,
    headers={"Content-Type": "application/json"},
    method="POST"
)

with urlopen(requete, timeout=10) as reponse:
    print(reponse.status)
""".trimIndent(),
        codeWalkthrough = "Les données JSON sont encodées en octets. Request définit la méthode POST et l'en-tête Content-Type.",
        exercise = "Construis une requête POST avec un corps JSON contenant un champ message.",
        correction = """
import json
from urllib.request import Request

corps = json.dumps({"message": "Bonjour"}).encode("utf-8")

requete = Request(
    "https://example.com/api",
    data=corps,
    headers={"Content-Type": "application/json"},
    method="POST"
)

print(requete.method)
""".trimIndent(),
        question = "Quelle méthode HTTP est généralement utilisée pour envoyer un nouveau contenu ?",
        answers = listOf("GET", "POST", "HEAD", "OPTIONS"),
        correctAnswerIndex = 1,
        quizExplanation = "POST est couramment utilisée pour envoyer des données à un serveur."
    ),

    advancedLesson(
        id = "python-e-050",
        title = "Créer un serveur HTTP local",
        objective = "Comprendre les bases d'un serveur HTTP avec Python.",
        explanation = "http.server fournit un serveur HTTP simple. BaseHTTPRequestHandler permet de personnaliser le traitement des requêtes. Ce serveur convient aux tests locaux, pas à une mise en production exposée à Internet.",
        exampleCode = """
from http.server import BaseHTTPRequestHandler, HTTPServer

class Serveur(BaseHTTPRequestHandler):
    def do_GET(self):
        self.send_response(200)
        self.send_header("Content-Type", "text/plain")
        self.end_headers()
        self.wfile.write(b"Bonjour depuis Python")

if __name__ == "__main__":
    serveur = HTTPServer(("127.0.0.1", 8000), Serveur)
    print("Serveur sur le port 8000")
    serveur.serve_forever()
""".trimIndent(),
        codeWalkthrough = "do_GET traite les requêtes GET. Le serveur écoute uniquement sur l'adresse locale 127.0.0.1.",
        exercise = "Crée un gestionnaire HTTP qui répond Bienvenue à chaque requête GET.",
        correction = """
from http.server import BaseHTTPRequestHandler, HTTPServer

class MonServeur(BaseHTTPRequestHandler):
    def do_GET(self):
        self.send_response(200)
        self.send_header("Content-Type", "text/plain; charset=utf-8")
        self.end_headers()
        self.wfile.write("Bienvenue".encode("utf-8"))

if __name__ == "__main__":
    serveur = HTTPServer(("127.0.0.1", 8000), MonServeur)
    serveur.serve_forever()
""".trimIndent(),
        question = "Quelle méthode traite une requête GET dans BaseHTTPRequestHandler ?",
        answers = listOf("do_POST()", "do_GET()", "handle_file()", "serve_GET()"),
        correctAnswerIndex = 1,
        quizExplanation = "do_GET() est appelée pour traiter les requêtes HTTP GET."
    ),

    advancedLesson(
        id = "python-e-051",
        title = "Créer un serveur TCP",
        objective = "Échanger des données directement avec des sockets.",
        explanation = "Le module socket permet de créer des communications réseau. Un serveur TCP utilise bind(), listen() et accept() pour recevoir des connexions.",
        exampleCode = """
import socket

serveur = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
serveur.bind(("127.0.0.1", 9000))
serveur.listen(1)

connexion, adresse = serveur.accept()
print("Client :", adresse)

connexion.sendall(b"Bonjour client")
connexion.close()
serveur.close()
""".trimIndent(),
        codeWalkthrough = "Le serveur écoute sur le port 9000. accept() attend un client. sendall() envoie les données.",
        exercise = "Crée un serveur TCP local qui écoute sur le port 9001 et envoie le message Salut.",
        correction = """
import socket

serveur = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
serveur.bind(("127.0.0.1", 9001))
serveur.listen(1)

connexion, adresse = serveur.accept()
connexion.sendall(b"Salut")
connexion.close()
serveur.close()
""".trimIndent(),
        question = "Quelle méthode met un socket serveur en attente de connexions ?",
        answers = listOf("connect()", "listen()", "send()", "decode()"),
        correctAnswerIndex = 1,
        quizExplanation = "listen() prépare un socket TCP à accepter les connexions entrantes."
    ),

    advancedLesson(
        id = "python-e-052",
        title = "Créer un client TCP",
        objective = "Se connecter à un serveur avec un socket.",
        explanation = "Un client TCP utilise connect() pour établir une connexion avec un serveur. Il peut ensuite envoyer des octets avec sendall() et recevoir des données avec recv().",
        exampleCode = """
import socket

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect(("127.0.0.1", 9000))

client.sendall(b"Bonjour serveur")
reponse = client.recv(1024)

print(reponse.decode("utf-8"))
client.close()
""".trimIndent(),
        codeWalkthrough = "connect() établit la connexion. sendall() envoie un message et recv() reçoit les données.",
        exercise = "Écris un client TCP qui se connecte à localhost sur le port 9001 et envoie Test.",
        correction = """
import socket

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect(("127.0.0.1", 9001))

client.sendall(b"Test")
client.close()
""".trimIndent(),
        question = "Quelle méthode connecte un client à un serveur TCP ?",
        answers = listOf("bind()", "listen()", "connect()", "accept()"),
        correctAnswerIndex = 2,
        quizExplanation = "connect() établit une connexion vers l'adresse du serveur."
    ),

    advancedLesson(
        id = "python-e-053",
        title = "Gérer les adresses IP",
        objective = "Valider et manipuler des adresses IPv4 et IPv6.",
        explanation = "Le module ipaddress fournit des classes pour représenter les adresses IP et les réseaux. Il permet de vérifier si une adresse est valide et si elle appartient à un réseau.",
        exampleCode = """
import ipaddress

adresse = ipaddress.ip_address("192.168.1.10")
reseau = ipaddress.ip_network("192.168.1.0/24")

print(adresse.version)
print(adresse in reseau)
""".trimIndent(),
        codeWalkthrough = "ip_address valide une adresse. ip_network représente un réseau. L'opérateur in vérifie l'appartenance.",
        exercise = "Vérifie si 10.0.0.5 appartient au réseau 10.0.0.0/24.",
        correction = """
import ipaddress

adresse = ipaddress.ip_address("10.0.0.5")
reseau = ipaddress.ip_network("10.0.0.0/24")

print(adresse in reseau)
""".trimIndent(),
        question = "Quel module permet de manipuler les adresses IP ?",
        answers = listOf("ipaddress", "socketserver", "http", "pathlib"),
        correctAnswerIndex = 0,
        quizExplanation = "ipaddress fournit des objets pour les adresses et réseaux IPv4 et IPv6."
    ),

    advancedLesson(
        id = "python-e-054",
        title = "Protéger les mots de passe avec hashlib",
        objective = "Calculer des empreintes cryptographiques.",
        explanation = "hashlib fournit des fonctions de hachage comme SHA-256. Un hachage est une empreinte à sens unique, pas un chiffrement réversible. Pour stocker des mots de passe en production, utiliser une fonction spécialisée comme Argon2 ou scrypt avec un sel.",
        exampleCode = """
import hashlib

mot = "exemple".encode("utf-8")
empreinte = hashlib.sha256(mot).hexdigest()

print(empreinte)
""".trimIndent(),
        codeWalkthrough = "Le texte est encodé en octets puis SHA-256 calcule une empreinte hexadécimale.",
        exercise = "Calcule l'empreinte SHA-256 du texte LENGE CODER.",
        correction = """
import hashlib

texte = "LENGE CODER".encode("utf-8")
resultat = hashlib.sha256(texte).hexdigest()

print(resultat)
""".trimIndent(),
        question = "SHA-256 est-il un algorithme de chiffrement réversible ?",
        answers = listOf("Oui", "Non, c'est une fonction de hachage", "Oui avec print()", "Uniquement sur Android"),
        correctAnswerIndex = 1,
        quizExplanation = "SHA-256 produit une empreinte et ne permet pas de retrouver directement le texte original."
    ),

    advancedLesson(
        id = "python-e-055",
        title = "Générer des jetons sécurisés",
        objective = "Créer des valeurs aléatoires adaptées aux usages sensibles.",
        explanation = "Le module secrets génère des valeurs aléatoires adaptées aux jetons de sécurité. Il est préférable à random pour créer des jetons de réinitialisation ou des secrets.",
        exampleCode = """
import secrets

jeton = secrets.token_urlsafe(32)
print(jeton)
""".trimIndent(),
        codeWalkthrough = "token_urlsafe génère un jeton aléatoire encodé pour être utilisé dans des URL.",
        exercise = "Génère un jeton sécurisé de 16 octets et affiche-le.",
        correction = """
import secrets

jeton = secrets.token_hex(16)
print(jeton)
""".trimIndent(),
        question = "Quel module est recommandé pour générer des jetons de sécurité ?",
        answers = listOf("random", "secrets", "math", "statistics"),
        correctAnswerIndex = 1,
        quizExplanation = "secrets utilise une source d'aléa adaptée aux usages liés à la sécurité."
    ),

    advancedLesson(
        id = "python-e-056",
        title = "Comparer des secrets sans fuite temporelle",
        objective = "Comparer des valeurs sensibles avec une fonction adaptée.",
        explanation = "hmac.compare_digest() compare des chaînes ou octets en évitant les variations de temps dépendant du contenu comparé. Cela aide à réduire les attaques par analyse temporelle.",
        exampleCode = """
import hmac

attendu = "jeton-secret"
recu = "jeton-secret"

if hmac.compare_digest(attendu, recu):
    print("Jeton valide")
else:
    print("Jeton invalide")
""".trimIndent(),
        codeWalkthrough = "compare_digest effectue une comparaison conçue pour limiter les fuites temporelles.",
        exercise = "Compare deux jetons avec hmac.compare_digest et affiche leur validité.",
        correction = """
import hmac

a = "abc123"
b = "abc123"

valide = hmac.compare_digest(a, b)
print("Valide" if valide else "Invalide")
""".trimIndent(),
        question = "Quelle fonction compare des secrets en limitant les fuites temporelles ?",
        answers = listOf("==", "hmac.compare_digest()", "hash()", "sorted()"),
        correctAnswerIndex = 1,
        quizExplanation = "compare_digest() est conçue pour comparer des données sensibles de façon adaptée."
    ),

    advancedLesson(
        id = "python-e-057",
        title = "Utiliser les variables d'environnement",
        objective = "Séparer la configuration et les secrets du code source.",
        explanation = "os.environ donne accès aux variables d'environnement du processus. Elles permettent de configurer une application sans inscrire directement les secrets dans le code. Il faut éviter de publier ces valeurs dans les journaux ou le dépôt Git.",
        exampleCode = """
import os

environnement = os.getenv("APP_ENV", "development")
print(environnement)
""".trimIndent(),
        codeWalkthrough = "getenv lit APP_ENV. Si la variable n'existe pas, la valeur development est utilisée.",
        exercise = "Lis la variable DATABASE_URL et affiche une valeur par défaut si elle est absente.",
        correction = """
import os

url = os.getenv("DATABASE_URL", "sqlite:///app.db")
print(url)
""".trimIndent(),
        question = "Quelle fonction lit une variable d'environnement avec une valeur par défaut ?",
        answers = listOf("os.getenv()", "os.chdir()", "os.remove()", "os.listdir()"),
        correctAnswerIndex = 0,
        quizExplanation = "os.getenv() retourne la valeur d'une variable ou la valeur par défaut fournie."
    ),

    advancedLesson(
        id = "python-e-058",
        title = "Configurer les journaux avec logging",
        objective = "Enregistrer les événements et erreurs d'une application.",
        explanation = "Le module logging fournit plusieurs niveaux : DEBUG, INFO, WARNING, ERROR et CRITICAL. Il permet de centraliser les messages de diagnostic et de les envoyer vers un fichier ou la console.",
        exampleCode = """
import logging

logging.basicConfig(
    level=logging.INFO,
    format="%(levelname)s: %(message)s"
)

logging.info("Application démarrée")
logging.warning("Attention")
logging.error("Une erreur est survenue")
""".trimIndent(),
        codeWalkthrough = "basicConfig définit le niveau minimal et le format. Les messages INFO, WARNING et ERROR sont ensuite enregistrés.",
        exercise = "Configure logging au niveau DEBUG et écris un message de démarrage.",
        correction = """
import logging

logging.basicConfig(
    level=logging.DEBUG,
    format="%(asctime)s %(levelname)s %(message)s"
)

logging.debug("Démarrage du programme")
""".trimIndent(),
        question = "Quel niveau logging correspond à un problème qui empêche une opération ?",
        answers = listOf("DEBUG", "INFO", "ERROR", "NOTSET"),
        correctAnswerIndex = 2,
        quizExplanation = "ERROR signale un problème qui empêche une opération de réussir."
    ),

    advancedLesson(
        id = "python-e-059",
        title = "Mesurer les performances avec timeit",
        objective = "Comparer le temps d'exécution de fragments de code.",
        explanation = "timeit mesure le temps d'exécution d'une instruction de manière répétée. Il est utile pour comparer des approches sans se fier à une seule mesure imprécise.",
        exampleCode = """
import timeit

temps = timeit.timeit(
    "sum(range(1000))",
    number=1000
)

print("Temps :", temps)
""".trimIndent(),
        codeWalkthrough = "timeit exécute l'expression mille fois et retourne le temps total mesuré en secondes.",
        exercise = "Mesure le temps nécessaire pour créer une liste de 100 nombres avec une compréhension de liste.",
        correction = """
import timeit

temps = timeit.timeit(
    "[x for x in range(100)]",
    number=1000
)

print(temps)
""".trimIndent(),
        question = "À quoi sert timeit ?",
        answers = listOf("À créer des fichiers", "À mesurer le temps d'exécution", "À crypter les données", "À lancer un serveur"),
        correctAnswerIndex = 1,
        quizExplanation = "timeit sert à mesurer et comparer les performances de petits fragments de code."
    ),

    advancedLesson(
        id = "python-e-060",
        title = "Analyser les performances avec cProfile",
        objective = "Identifier les fonctions qui consomment le plus de temps.",
        explanation = "cProfile profile l'exécution d'un programme et collecte des statistiques par fonction. Les résultats aident à identifier les parties lentes avant de chercher à optimiser.",
        exampleCode = """
import cProfile

def calculer():
    return sum(i * i for i in range(100000))

if __name__ == "__main__":
    cProfile.run("calculer()")
""".trimIndent(),
        codeWalkthrough = "cProfile exécute calculer() tout en enregistrant les appels et leur durée.",
        exercise = "Profile une fonction qui calcule la somme des nombres de 1 à 10000.",
        correction = """
import cProfile

def somme():
    return sum(range(1, 10001))

if __name__ == "__main__":
    cProfile.run("somme()")
""".trimIndent(),
        question = "Quel module standard profile les fonctions Python ?",
        answers = listOf("timeit", "cProfile", "hashlib", "pathlib"),
        correctAnswerIndex = 1,
        quizExplanation = "cProfile collecte des statistiques détaillées sur l'exécution du programme."
    )
)
