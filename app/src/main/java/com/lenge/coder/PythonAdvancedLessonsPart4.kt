package com.lenge.coder

fun pythonAdvancedLessonsPart4(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-a-041",
        "Comprendre la programmation asynchrone",
        "Découvrir comment gérer plusieurs opérations sans bloquer inutilement le programme.",
        "La programmation asynchrone est utile lorsque le programme attend des opérations lentes comme des réponses réseau ou des entrées-sorties. Python utilise async et await avec la bibliothèque asyncio.",
        """
import asyncio

async def telecharger():
    print("Téléchargement commencé")
    await asyncio.sleep(2)
    print("Téléchargement terminé")

asyncio.run(telecharger())
""".trimIndent(),
        "async def définit une fonction asynchrone. await suspend temporairement cette tâche pendant l'attente. asyncio.run lance la fonction asynchrone principale.",
        "Crée une fonction asynchrone qui attend une seconde puis affiche « Travail terminé ».",
        """
import asyncio

async def travail():
    await asyncio.sleep(1)
    print("Travail terminé")

asyncio.run(travail())
""".trimIndent(),
        "Quel mot-clé définit une fonction asynchrone ?",
        listOf("thread", "async", "await", "parallel"),
        1,
        "async def déclare une fonction asynchrone."
    ),

    advancedLesson(
        "python-a-042",
        "Utiliser await",
        "Attendre le résultat d'une opération asynchrone.",
        "await est utilisé à l'intérieur d'une fonction asynchrone pour attendre le résultat d'une coroutine ou d'un objet awaitable. Il permet à la boucle d'événements de gérer d'autres tâches pendant cette attente.",
        """
import asyncio

async def obtenir_nom():
    await asyncio.sleep(1)
    return "Amina"

async def principal():
    nom = await obtenir_nom()
    print("Utilisateur :", nom)

asyncio.run(principal())
""".trimIndent(),
        "obtenir_nom retourne une coroutine. principal attend son résultat avec await avant d'afficher le nom.",
        "Crée une coroutine obtenir_prix() qui attend une seconde et retourne 50. Affiche le résultat dans une fonction principale.",
        """
import asyncio

async def obtenir_prix():
    await asyncio.sleep(1)
    return 50

async def principal():
    prix = await obtenir_prix()
    print(prix)

asyncio.run(principal())
""".trimIndent(),
        "Où peut-on généralement utiliser await ?",
        listOf("Dans une fonction async", "Dans n'importe quelle classe sans condition", "Uniquement dans une boucle for", "Uniquement dans un fichier JSON"),
        0,
        "await s'utilise dans une fonction asynchrone pour attendre un résultat awaitable."
    ),

    advancedLesson(
        "python-a-043",
        "Exécuter plusieurs tâches avec gather",
        "Lancer plusieurs opérations asynchrones et récupérer leurs résultats.",
        "asyncio.gather() permet d'attendre plusieurs opérations asynchrones. Les tâches peuvent progresser pendant que les autres attendent.",
        """
import asyncio

async def operation(nom, duree):
    await asyncio.sleep(duree)
    return f"{nom} terminé"

async def principal():
    resultats = await asyncio.gather(
        operation("A", 2),
        operation("B", 1),
        operation("C", 3)
    )
    print(resultats)

asyncio.run(principal())
""".trimIndent(),
        "gather reçoit trois coroutines et attend leurs résultats. Les résultats sont retournés dans le même ordre que les arguments fournis.",
        "Lance deux tâches asynchrones avec gather : l'une attend une seconde et l'autre deux secondes. Affiche les résultats.",
        """
import asyncio

async def tache(nom, duree):
    await asyncio.sleep(duree)
    return nom + " terminée"

async def principal():
    resultats = await asyncio.gather(
        tache("Première", 1),
        tache("Deuxième", 2)
    )
    print(resultats)

asyncio.run(principal())
""".trimIndent(),
        "À quoi sert asyncio.gather() ?",
        listOf("À attendre plusieurs opérations asynchrones", "À supprimer les tâches", "À créer une base SQL", "À convertir un fichier"),
        0,
        "gather permet de lancer et d'attendre plusieurs opérations asynchrones."
    ),

    advancedLesson(
        "python-a-044",
        "Gérer les tâches avec create_task",
        "Créer une tâche asynchrone indépendante dans une boucle d'événements.",
        "asyncio.create_task() planifie une coroutine pour qu'elle soit exécutée par la boucle d'événements. On peut ensuite attendre son résultat avec await.",
        """
import asyncio

async def sauvegarder():
    await asyncio.sleep(1)
    print("Sauvegarde terminée")

async def principal():
    tache = asyncio.create_task(sauvegarder())
    print("Autre travail")
    await tache

asyncio.run(principal())
""".trimIndent(),
        "create_task planifie sauvegarder. Le programme affiche ensuite « Autre travail » avant d'attendre la fin de la tâche.",
        "Crée une tâche qui attend une seconde puis affiche « Notification envoyée ». Attends sa fin dans principal().",
        """
import asyncio

async def notification():
    await asyncio.sleep(1)
    print("Notification envoyée")

async def principal():
    tache = asyncio.create_task(notification())
    await tache

asyncio.run(principal())
""".trimIndent(),
        "Que retourne généralement asyncio.create_task() ?",
        listOf("Une tâche planifiée", "Un fichier texte", "Une liste triée", "Un dictionnaire JSON"),
        0,
        "create_task planifie une coroutine et retourne un objet Task."
    ),

    advancedLesson(
        "python-a-045",
        "Gérer les erreurs asynchrones",
        "Capturer les exceptions produites par une coroutine.",
        "Une coroutine peut déclencher une exception comme une fonction normale. On peut utiliser try et except autour de await pour gérer cette erreur.",
        """
import asyncio

async def charger():
    await asyncio.sleep(1)
    raise ValueError("Chargement impossible")

async def principal():
    try:
        await charger()
    except ValueError as erreur:
        print("Erreur :", erreur)

asyncio.run(principal())
""".trimIndent(),
        "L'exception ValueError est déclenchée dans charger. Le bloc except de principal la récupère lorsque await attend cette coroutine.",
        "Crée une coroutine qui déclenche RuntimeError puis capture cette exception dans principal().",
        """
import asyncio

async def operation():
    raise RuntimeError("Opération interrompue")

async def principal():
    try:
        await operation()
    except RuntimeError as erreur:
        print(erreur)

asyncio.run(principal())
""".trimIndent(),
        "Comment capture-t-on une exception provenant d'une coroutine attendue ?",
        listOf("Avec try et except autour de await", "Avec print uniquement", "Avec import json", "Avec une boucle infinie"),
        0,
        "Une exception propagée par await peut être traitée avec un bloc try/except."
    ),

    advancedLesson(
        "python-a-046",
        "Comprendre les threads",
        "Découvrir l'exécution de tâches dans plusieurs fils d'exécution.",
        "Un thread est un fil d'exécution au sein d'un processus. Le module threading permet de créer et démarrer des threads. Ils sont souvent utiles pour les opérations d'entrée-sortie.",
        """
import threading
import time

def travail():
    print("Travail commencé")
    time.sleep(1)
    print("Travail terminé")

thread = threading.Thread(target=travail)
thread.start()
thread.join()

print("Programme terminé")
""".trimIndent(),
        "Thread crée un fil d'exécution. start() le démarre. join() attend sa fin avant de continuer le programme principal.",
        "Crée un thread qui exécute une fonction afficher_message() et attends sa fin avec join().",
        """
import threading

def afficher_message():
    print("Message du thread")

thread = threading.Thread(target=afficher_message)
thread.start()
thread.join()

print("Fin du programme")
""".trimIndent(),
        "Quelle méthode démarre un thread ?",
        listOf("join()", "start()", "stop()", "launch()"),
        1,
        "start() démarre l'exécution du thread."
    ),

    advancedLesson(
        "python-a-047",
        "Synchroniser les threads avec Lock",
        "Éviter les modifications concurrentes incorrectes d'une donnée partagée.",
        "Lorsque plusieurs threads modifient une même ressource, des conflits peuvent apparaître. threading.Lock permet de protéger une section critique avec acquire/release ou avec with.",
        """
import threading

compteur = 0
verrou = threading.Lock()

def incrementer():
    global compteur
    for _ in range(1000):
        with verrou:
            compteur += 1

threads = [
    threading.Thread(target=incrementer)
    for _ in range(2)
]

for thread in threads:
    thread.start()

for thread in threads:
    thread.join()

print(compteur)
""".trimIndent(),
        "Le verrou protège l'instruction compteur += 1. Un seul thread à la fois peut entrer dans cette section critique.",
        "Crée un verrou et protège une variable partagée pendant son incrémentation dans une fonction.",
        """
import threading

total = 0
verrou = threading.Lock()

def ajouter():
    global total
    with verrou:
        total += 1

threads = [
    threading.Thread(target=ajouter)
    for _ in range(5)
]

for thread in threads:
    thread.start()

for thread in threads:
    thread.join()

print(total)
""".trimIndent(),
        "Pourquoi utiliser threading.Lock ?",
        listOf("Protéger une section critique", "Créer une interface graphique", "Supprimer les threads", "Convertir les nombres"),
        0,
        "Lock permet de limiter l'accès simultané à une ressource partagée."
    ),

    advancedLesson(
        "python-a-048",
        "Utiliser les processus",
        "Exécuter des tâches dans des processus séparés.",
        "Le module multiprocessing permet de créer plusieurs processus. Contrairement aux threads, les processus ont des espaces mémoire séparés. Ils peuvent être utiles pour les calculs intensifs.",
        """
from multiprocessing import Process

def calculer():
    resultat = sum(range(100000))
    print(resultat)

if __name__ == "__main__":
    processus = Process(target=calculer)
    processus.start()
    processus.join()
    print("Calcul terminé")
""".trimIndent(),
        "Process crée un processus indépendant. start() le lance et join() attend sa terminaison. Le garde __main__ est particulièrement important pour la portabilité, notamment sous Windows.",
        "Crée un processus qui exécute une fonction affichant « Calcul en cours ».",
        """
from multiprocessing import Process

def travail():
    print("Calcul en cours")

if __name__ == "__main__":
    processus = Process(target=travail)
    processus.start()
    processus.join()
""".trimIndent(),
        "Quel module Python permet de créer des processus séparés ?",
        listOf("threading", "multiprocessing", "asyncio", "logging"),
        1,
        "multiprocessing fournit des outils pour exécuter des processus séparés."
    ),

    advancedLesson(
        "python-a-049",
        "Comprendre les files Queue",
        "Transmettre des données entre plusieurs tâches de manière organisée.",
        "Une file Queue permet de stocker des éléments et de les récupérer dans l'ordre premier entré, premier sorti (FIFO). Le module queue fournit une file adaptée à la communication entre threads.",
        """
import queue

taches = queue.Queue()

taches.put("Télécharger")
taches.put("Analyser")
taches.put("Sauvegarder")

while not taches.empty():
    print(taches.get())
""".trimIndent(),
        "put() ajoute un élément dans la file. get() retire et retourne le prochain élément. La file respecte l'ordre d'insertion.",
        "Crée une file contenant trois noms de tâches puis récupère-les un par un.",
        """
import queue

file_taches = queue.Queue()

file_taches.put("Installation")
file_taches.put("Configuration")
file_taches.put("Test")

while not file_taches.empty():
    tache = file_taches.get()
    print(tache)
""".trimIndent(),
        "Quel principe suit généralement une Queue ?",
        listOf("Dernier entré, premier sorti", "Premier entré, premier sorti", "Ordre aléatoire obligatoire", "Tri alphabétique"),
        1,
        "Une Queue classique suit le principe FIFO : premier entré, premier sorti."
    ),

    advancedLesson(
        "python-a-050",
        "Mesurer le temps d'exécution",
        "Évaluer la durée d'une opération avec le module time.",
        "time.perf_counter() fournit un compteur haute résolution adapté à la mesure de durées. On mesure le temps avant et après l'opération puis on calcule la différence.",
        """
import time

debut = time.perf_counter()

total = sum(range(1000000))

fin = time.perf_counter()

print("Résultat :", total)
print("Durée :", fin - debut, "secondes")
""".trimIndent(),
        "debut et fin enregistrent deux mesures. Leur différence représente la durée écoulée pendant le calcul.",
        "Mesure le temps nécessaire pour calculer la somme des nombres de 1 à 100000 avec perf_counter().",
        """
import time

debut = time.perf_counter()

total = sum(range(1, 100001))

fin = time.perf_counter()

print("Somme :", total)
print("Temps :", fin - debut)
""".trimIndent(),
        "Quelle fonction est adaptée à la mesure précise d'une durée ?",
        listOf("time.perf_counter()", "time.print()", "time.measure_file()", "time.clock_text()"),
        0,
        "perf_counter fournit un compteur haute résolution adapté à la mesure du temps écoulé."
    ),

    advancedLesson(
        "python-a-051",
        "Découvrir sqlite3",
        "Créer et utiliser une base de données SQLite directement depuis Python.",
        "sqlite3 est un module standard qui permet de travailler avec des bases SQLite. Une base peut être stockée dans un fichier local et utilisée sans serveur de base de données séparé.",
        """
import sqlite3

connexion = sqlite3.connect("ecole.db")
curseur = connexion.cursor()

curseur.execute(
    "CREATE TABLE IF NOT EXISTS etudiants (id INTEGER PRIMARY KEY, nom TEXT)"
)

connexion.commit()
connexion.close()
""".trimIndent(),
        "connect ouvre ou crée la base. cursor prépare les commandes SQL. execute exécute la création de table. commit valide les changements et close ferme la connexion.",
        "Connecte-toi à une base boutique.db et crée une table produits contenant un identifiant et un nom.",
        """
import sqlite3

connexion = sqlite3.connect("boutique.db")
curseur = connexion.cursor()

curseur.execute(
    "CREATE TABLE IF NOT EXISTS produits (id INTEGER PRIMARY KEY, nom TEXT)"
)

connexion.commit()
connexion.close()
""".trimIndent(),
        "Quel module permet d'utiliser SQLite depuis Python ?",
        listOf("sqlite3", "database", "sqlpython", "storage"),
        0,
        "sqlite3 est le module standard de Python pour accéder aux bases SQLite."
    ),

    advancedLesson(
        "python-a-052",
        "Insérer des données dans SQLite",
        "Ajouter des enregistrements dans une table avec Python.",
        "Une commande SQL INSERT ajoute des lignes. Il est recommandé d'utiliser des paramètres SQL plutôt que de construire une requête en concaténant directement les données.",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute(
    "CREATE TABLE produits (nom TEXT, prix REAL)"
)

curseur.execute(
    "INSERT INTO produits (nom, prix) VALUES (?, ?)",
    ("Clavier", 25.0)
)

connexion.commit()

curseur.execute("SELECT nom, prix FROM produits")
print(curseur.fetchall())

connexion.close()
""".trimIndent(),
        "Les points d'interrogation sont des paramètres. execute transmet les valeurs séparément, ce qui évite de construire manuellement le SQL avec les données.",
        "Crée une table utilisateurs et insère un utilisateur nommé Amina avec un âge de 22 ans en utilisant des paramètres.",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute(
    "CREATE TABLE utilisateurs (nom TEXT, age INTEGER)"
)

curseur.execute(
    "INSERT INTO utilisateurs VALUES (?, ?)",
    ("Amina", 22)
)

connexion.commit()
curseur.execute("SELECT * FROM utilisateurs")
print(curseur.fetchall())

connexion.close()
""".trimIndent(),
        "Pourquoi utiliser des paramètres SQL avec execute() ?",
        listOf("Pour mieux séparer les données de la requête et éviter les injections SQL", "Pour supprimer la table", "Pour rendre le SQL inutile", "Pour accélérer obligatoirement chaque requête"),
        0,
        "Les paramètres séparent les données de la commande SQL et protègent contre les injections SQL."
    ),

    advancedLesson(
        "python-a-053",
        "Lire et filtrer des données SQLite",
        "Récupérer des lignes d'une base avec SELECT et WHERE.",
        "SELECT lit les données d'une table. WHERE filtre les résultats selon une condition. fetchall récupère toutes les lignes restantes, tandis que fetchone récupère une seule ligne.",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute("CREATE TABLE notes (nom TEXT, note INTEGER)")
curseur.executemany(
    "INSERT INTO notes VALUES (?, ?)",
    [("Amina", 16), ("David", 11), ("Sarah", 18)]
)

curseur.execute(
    "SELECT nom, note FROM notes WHERE note >= ?",
    (15,)
)

for ligne in curseur.fetchall():
    print(ligne)

connexion.close()
""".trimIndent(),
        "WHERE note >= 15 filtre les étudiants qui ont au moins 15. fetchall retourne les lignes correspondantes.",
        "Insère trois produits dans une table et affiche uniquement ceux dont le prix est supérieur à 20.",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute("CREATE TABLE produits (nom TEXT, prix REAL)")
curseur.executemany(
    "INSERT INTO produits VALUES (?, ?)",
    [("Stylo", 2), ("Clavier", 25), ("Ecran", 120)]
)

curseur.execute(
    "SELECT nom, prix FROM produits WHERE prix > ?",
    (20,)
)

print(curseur.fetchall())
connexion.close()
""".trimIndent(),
        "Quelle clause SQL permet de filtrer les lignes ?",
        listOf("ORDER", "WHERE", "TABLE", "INSERT"),
        1,
        "WHERE définit une condition pour sélectionner les lignes qui correspondent."
    ),

    advancedLesson(
        "python-a-054",
        "Comprendre les transactions SQL",
        "Valider ou annuler un ensemble de modifications dans une base.",
        "Une transaction regroupe plusieurs opérations de base de données. commit() valide les modifications. rollback() annule les changements non validés depuis le début de la transaction.",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute("CREATE TABLE comptes (nom TEXT, solde INTEGER)")
curseur.execute("INSERT INTO comptes VALUES (?, ?)", ("Amina", 100))

try:
    curseur.execute(
        "UPDATE comptes SET solde = solde - ? WHERE nom = ?",
        (30, "Amina")
    )
    connexion.commit()
except sqlite3.Error:
    connexion.rollback()
    raise

print(curseur.execute("SELECT * FROM comptes").fetchall())
connexion.close()
""".trimIndent(),
        "La modification est validée avec commit. Si une erreur SQL se produit, rollback annule les changements non validés.",
        "Crée une transaction qui insère un produit puis valide le changement avec commit().",
        """
import sqlite3

connexion = sqlite3.connect(":memory:")
curseur = connexion.cursor()

curseur.execute("CREATE TABLE produits (nom TEXT)")
curseur.execute(
    "INSERT INTO produits VALUES (?)",
    ("Souris",)
)

connexion.commit()

print(curseur.execute("SELECT * FROM produits").fetchall())
connexion.close()
""".trimIndent(),
        "Quelle méthode annule les modifications non validées d'une transaction ?",
        listOf("commit()", "rollback()", "close()", "fetchall()"),
        1,
        "rollback() annule les modifications de la transaction qui n'ont pas été validées."
    ),

    advancedLesson(
        "python-a-055",
        "Comprendre le cache",
        "Éviter de recalculer plusieurs fois un résultat coûteux.",
        "Le cache conserve temporairement des résultats afin de les réutiliser. functools.lru_cache permet de mémoriser automatiquement les résultats d'une fonction en fonction de ses arguments.",
        """
from functools import lru_cache

@lru_cache(maxsize=128)
def fibonacci(n):
    if n < 2:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

print(fibonacci(30))
print(fibonacci.cache_info())
""".trimIndent(),
        "lru_cache mémorise les résultats déjà calculés. Un nouvel appel avec les mêmes arguments peut réutiliser le résultat au lieu de refaire tous les calculs.",
        "Ajoute lru_cache à une fonction carre(nombre) et appelle-la plusieurs fois avec le même nombre.",
        """
from functools import lru_cache

@lru_cache(maxsize=32)
def carre(nombre):
    return nombre ** 2

print(carre(8))
print(carre(8))
print(carre.cache_info())
""".trimIndent(),
        "Quel est l'objectif principal d'un cache ?",
        listOf("Réutiliser des résultats déjà calculés", "Effacer les fichiers", "Créer de nouveaux processus", "Remplacer toutes les fonctions"),
        0,
        "Un cache conserve des résultats pour éviter des calculs répétitifs."
    )
)
