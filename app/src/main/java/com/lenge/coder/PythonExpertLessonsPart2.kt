package com.lenge.coder

fun pythonExpertLessonsPart2() = listOf(

    advancedLesson(
        id = "python-e-021",
        title = "Comprendre async et await",
        objective = "Créer des fonctions asynchrones.",
        explanation = "async def déclare une coroutine. await permet d'attendre le résultat d'une opération asynchrone sans bloquer inutilement la boucle d'événements.",
        exampleCode = """
import asyncio

async def saluer():
    await asyncio.sleep(1)
    return "Bonjour Python"

async def main():
    resultat = await saluer()
    print(resultat)

asyncio.run(main())
""".trimIndent(),
        codeWalkthrough = "saluer() retourne une coroutine. main() l'attend avec await. asyncio.run() démarre la boucle d'événements.",
        exercise = "Crée une coroutine qui attend une seconde puis affiche Traitement terminé.",
        correction = """
import asyncio

async def traitement():
    await asyncio.sleep(1)
    print("Traitement terminé")

asyncio.run(traitement())
""".trimIndent(),
        question = "Quel mot-clé déclare une coroutine ?",
        answers = listOf("await", "async", "yield", "thread"),
        correctAnswerIndex = 1,
        quizExplanation = "async def déclare une fonction asynchrone."
    ),

    advancedLesson(
        id = "python-e-022",
        title = "Exécuter plusieurs coroutines avec gather",
        objective = "Lancer plusieurs opérations asynchrones ensemble.",
        explanation = "asyncio.gather() permet d'attendre plusieurs coroutines. Elles peuvent progresser de manière concurrente pendant leurs opérations d'attente.",
        exampleCode = """
import asyncio

async def tache(nom, delai):
    await asyncio.sleep(delai)
    print(nom)

async def main():
    await asyncio.gather(
        tache("A", 2),
        tache("B", 1),
        tache("C", 3)
    )

asyncio.run(main())
""".trimIndent(),
        codeWalkthrough = "Les trois tâches sont lancées ensemble. La fonction main attend que toutes soient terminées.",
        exercise = "Lance trois coroutines qui affichent chacune un message après une durée différente.",
        correction = """
import asyncio

async def afficher(message, delai):
    await asyncio.sleep(delai)
    print(message)

async def main():
    await asyncio.gather(
        afficher("Premier", 1),
        afficher("Deuxième", 2),
        afficher("Troisième", 1)
    )

asyncio.run(main())
""".trimIndent(),
        question = "À quoi sert asyncio.gather() ?",
        answers = listOf("À créer une classe", "À attendre plusieurs coroutines", "À supprimer un fichier", "À compiler Python"),
        correctAnswerIndex = 1,
        quizExplanation = "gather permet de planifier et d'attendre plusieurs opérations asynchrones."
    ),

    advancedLesson(
        id = "python-e-023",
        title = "Créer des tâches avec create_task",
        objective = "Planifier une coroutine comme tâche indépendante.",
        explanation = "asyncio.create_task() planifie une coroutine pour qu'elle s'exécute dans la boucle d'événements. On peut ensuite attendre cette tâche avec await.",
        exampleCode = """
import asyncio

async def travail():
    await asyncio.sleep(1)
    return "Travail terminé"

async def main():
    tache = asyncio.create_task(travail())
    print(await tache)

asyncio.run(main())
""".trimIndent(),
        codeWalkthrough = "create_task programme la coroutine. await tache attend son résultat.",
        exercise = "Crée une tâche asynchrone qui retourne le résultat de 10 + 20.",
        correction = """
import asyncio

async def calculer():
    await asyncio.sleep(1)
    return 10 + 20

async def main():
    tache = asyncio.create_task(calculer())
    resultat = await tache
    print(resultat)

asyncio.run(main())
""".trimIndent(),
        question = "Quelle fonction planifie une coroutine comme tâche ?",
        answers = listOf("asyncio.create_task()", "asyncio.open()", "asyncio.start()", "asyncio.new_thread()"),
        correctAnswerIndex = 0,
        quizExplanation = "asyncio.create_task() planifie une coroutine dans la boucle d'événements."
    ),

    advancedLesson(
        id = "python-e-024",
        title = "Gérer les délais avec wait_for",
        objective = "Limiter la durée d'une opération asynchrone.",
        explanation = "asyncio.wait_for() attend une opération avec un délai maximal. Si ce délai est dépassé, une TimeoutError est levée et l'opération est normalement annulée.",
        exampleCode = """
import asyncio

async def operation():
    await asyncio.sleep(3)
    return "Terminé"

async def main():
    try:
        resultat = await asyncio.wait_for(operation(), timeout=1)
        print(resultat)
    except TimeoutError:
        print("Délai dépassé")

asyncio.run(main())
""".trimIndent(),
        codeWalkthrough = "L'opération dure trois secondes mais le délai maximal est d'une seconde. Le programme traite donc TimeoutError.",
        exercise = "Limite une coroutine à deux secondes et gère le dépassement du délai.",
        correction = """
import asyncio

async def longue_tache():
    await asyncio.sleep(5)
    return "OK"

async def main():
    try:
        print(await asyncio.wait_for(longue_tache(), timeout=2))
    except TimeoutError:
        print("Temps dépassé")

asyncio.run(main())
""".trimIndent(),
        question = "Quelle exception signale le dépassement du délai ?",
        answers = listOf("IndexError", "TimeoutError", "KeyError", "StopIteration"),
        correctAnswerIndex = 1,
        quizExplanation = "TimeoutError indique que l'opération a dépassé le délai autorisé."
    ),

    advancedLesson(
        id = "python-e-025",
        title = "Annuler une tâche asynchrone",
        objective = "Interrompre proprement une tâche asyncio.",
        explanation = "La méthode cancel() demande l'annulation d'une tâche. La coroutine peut intercepter asyncio.CancelledError pour effectuer son nettoyage avant de terminer.",
        exampleCode = """
import asyncio

async def travail():
    try:
        await asyncio.sleep(10)
    except asyncio.CancelledError:
        print("Nettoyage avant arrêt")
        raise

async def main():
    tache = asyncio.create_task(travail())
    await asyncio.sleep(1)
    tache.cancel()

    try:
        await tache
    except asyncio.CancelledError:
        print("Tâche annulée")

asyncio.run(main())
""".trimIndent(),
        codeWalkthrough = "cancel() demande l'arrêt. La coroutine reçoit CancelledError et peut effectuer son nettoyage.",
        exercise = "Crée une tâche annulable qui affiche un message lorsqu'elle reçoit une demande d'annulation.",
        correction = """
import asyncio

async def tache():
    try:
        await asyncio.sleep(10)
    except asyncio.CancelledError:
        print("Annulation reçue")
        raise

async def main():
    travail = asyncio.create_task(tache())
    await asyncio.sleep(1)
    travail.cancel()

    try:
        await travail
    except asyncio.CancelledError:
        print("Arrêt confirmé")

asyncio.run(main())
""".trimIndent(),
        question = "Quelle méthode demande l'annulation d'une tâche asyncio ?",
        answers = listOf("stop()", "cancel()", "close()", "remove()"),
        correctAnswerIndex = 1,
        quizExplanation = "cancel() demande l'annulation de la tâche."
    ),

    advancedLesson(
        id = "python-e-026",
        title = "Les threads avec threading",
        objective = "Exécuter plusieurs tâches dans des threads.",
        explanation = "Le module threading permet de créer plusieurs fils d'exécution dans un même processus. Il est utile notamment pour les opérations d'entrée-sortie qui passent beaucoup de temps à attendre.",
        exampleCode = """
import threading

def travail(nom):
    print("Travail :", nom)

t1 = threading.Thread(target=travail, args=("A",))
t2 = threading.Thread(target=travail, args=("B",))

t1.start()
t2.start()

t1.join()
t2.join()
""".trimIndent(),
        codeWalkthrough = "Thread crée les threads. start() les démarre et join() attend leur terminaison.",
        exercise = "Crée deux threads qui exécutent une fonction affichant leur nom.",
        correction = """
import threading

def afficher(nom):
    print("Thread :", nom)

threads = [
    threading.Thread(target=afficher, args=("Un",)),
    threading.Thread(target=afficher, args=("Deux",))
]

for thread in threads:
    thread.start()

for thread in threads:
    thread.join()
""".trimIndent(),
        question = "Quelle méthode démarre un thread ?",
        answers = listOf("run()", "start()", "join()", "begin()"),
        correctAnswerIndex = 1,
        quizExplanation = "start() démarre le thread et déclenche l'exécution de sa fonction."
    ),

    advancedLesson(
        id = "python-e-027",
        title = "Synchroniser les threads avec Lock",
        objective = "Protéger une ressource partagée.",
        explanation = "Plusieurs threads peuvent accéder simultanément à une même donnée. Un Lock garantit qu'une section critique est utilisée par un seul thread à la fois.",
        exampleCode = """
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
    for _ in range(4)
]

for t in threads:
    t.start()

for t in threads:
    t.join()

print(compteur)
""".trimIndent(),
        codeWalkthrough = "Le bloc with verrou protège l'incrémentation. Les threads utilisent le même verrou.",
        exercise = "Protège une variable partagée avec Lock pendant que deux threads l'incrémentent.",
        correction = """
import threading

valeur = 0
lock = threading.Lock()

def augmenter():
    global valeur
    for _ in range(100):
        with lock:
            valeur += 1

a = threading.Thread(target=augmenter)
b = threading.Thread(target=augmenter)

a.start()
b.start()
a.join()
b.join()

print(valeur)
""".trimIndent(),
        question = "Quel est le rôle principal de Lock ?",
        answers = listOf("Accélérer toutes les fonctions", "Protéger une section critique", "Créer un processus", "Fermer Python"),
        correctAnswerIndex = 1,
        quizExplanation = "Lock empêche plusieurs threads d'entrer simultanément dans une section protégée."
    ),

    advancedLesson(
        id = "python-e-028",
        title = "Les files d'attente thread-safe",
        objective = "Transmettre des données entre threads en sécurité.",
        explanation = "queue.Queue fournit une file d'attente adaptée aux échanges entre threads. Les opérations put() et get() sont synchronisées.",
        exampleCode = """
import queue
import threading

file = queue.Queue()

def producteur():
    for nombre in range(3):
        file.put(nombre)

def consommateur():
    while True:
        valeur = file.get()
        if valeur is None:
            file.task_done()
            break
        print(valeur)
        file.task_done()

p = threading.Thread(target=producteur)
c = threading.Thread(target=consommateur)

c.start()
p.start()
p.join()

file.put(None)
file.join()
c.join()
""".trimIndent(),
        codeWalkthrough = "Le producteur ajoute des valeurs. Le consommateur les récupère. None sert ici de signal d'arrêt.",
        exercise = "Crée une Queue, ajoute trois messages et récupère-les dans l'ordre.",
        correction = """
import queue

file = queue.Queue()

file.put("A")
file.put("B")
file.put("C")

while not file.empty():
    print(file.get())
""".trimIndent(),
        question = "Quelle méthode ajoute un élément dans queue.Queue ?",
        answers = listOf("get()", "put()", "append()", "insert()"),
        correctAnswerIndex = 1,
        quizExplanation = "put() ajoute un élément dans la file d'attente."
    ),

    advancedLesson(
        id = "python-e-029",
        title = "Les pools de threads",
        objective = "Réutiliser des threads pour exécuter plusieurs tâches.",
        explanation = "ThreadPoolExecutor du module concurrent.futures gère un ensemble de threads réutilisables. submit() programme une fonction et retourne un Future.",
        exampleCode = """
from concurrent.futures import ThreadPoolExecutor

def carre(nombre):
    return nombre ** 2

with ThreadPoolExecutor(max_workers=3) as pool:
    resultats = list(pool.map(carre, [1, 2, 3, 4]))

print(resultats)
""".trimIndent(),
        codeWalkthrough = "Le pool utilise au maximum trois workers. map() applique carre à chaque valeur et renvoie les résultats.",
        exercise = "Utilise ThreadPoolExecutor pour calculer le double de cinq nombres.",
        correction = """
from concurrent.futures import ThreadPoolExecutor

def doubler(nombre):
    return nombre * 2

with ThreadPoolExecutor(max_workers=2) as pool:
    resultats = list(pool.map(doubler, [1, 2, 3, 4, 5]))

print(resultats)
""".trimIndent(),
        question = "Quel paramètre limite le nombre de workers ?",
        answers = listOf("max_workers", "max_tasks", "thread_limit", "workers_count"),
        correctAnswerIndex = 0,
        quizExplanation = "max_workers définit le nombre maximal de threads du pool."
    ),

    advancedLesson(
        id = "python-e-030",
        title = "Les processus avec multiprocessing",
        objective = "Exécuter des calculs dans plusieurs processus.",
        explanation = "multiprocessing crée des processus indépendants. Chaque processus possède son propre espace mémoire. Cette approche peut exploiter plusieurs cœurs pour les tâches intensives en calcul.",
        exampleCode = """
from multiprocessing import Process

def calculer():
    print("Calcul dans un processus")

if __name__ == "__main__":
    p = Process(target=calculer)
    p.start()
    p.join()
""".trimIndent(),
        codeWalkthrough = "Process crée un processus. start() le démarre et join() attend sa fin. Le contrôle __main__ protège le lancement sur les plateformes concernées.",
        exercise = "Crée un processus qui affiche le carré d'un nombre.",
        correction = """
from multiprocessing import Process

def carre(nombre):
    print(nombre ** 2)

if __name__ == "__main__":
    p = Process(target=carre, args=(8,))
    p.start()
    p.join()
""".trimIndent(),
        question = "Quel module permet de créer plusieurs processus ?",
        answers = listOf("threading", "multiprocessing", "queue", "typing"),
        correctAnswerIndex = 1,
        quizExplanation = "multiprocessing permet de créer et gérer plusieurs processus."
    ),

    advancedLesson(
        id = "python-e-031",
        title = "Les pools de processus",
        objective = "Distribuer des calculs sur plusieurs processus.",
        explanation = "ProcessPoolExecutor gère un groupe de processus. Il convient aux calculs intensifs qui peuvent être répartis entre plusieurs tâches indépendantes.",
        exampleCode = """
from concurrent.futures import ProcessPoolExecutor

def carre(n):
    return n * n

if __name__ == "__main__":
    with ProcessPoolExecutor(max_workers=2) as pool:
        resultats = list(pool.map(carre, [2, 3, 4, 5]))
    print(resultats)
""".trimIndent(),
        codeWalkthrough = "map distribue les valeurs entre les processus et rassemble les résultats dans l'ordre.",
        exercise = "Calcule les cubes de 1 à 5 avec ProcessPoolExecutor.",
        correction = """
from concurrent.futures import ProcessPoolExecutor

def cube(n):
    return n ** 3

if __name__ == "__main__":
    with ProcessPoolExecutor(max_workers=2) as pool:
        resultats = list(pool.map(cube, range(1, 6)))
    print(resultats)
""".trimIndent(),
        question = "Quel executor utilise plusieurs processus ?",
        answers = listOf("ThreadPoolExecutor", "ProcessPoolExecutor", "AsyncExecutor", "QueueExecutor"),
        correctAnswerIndex = 1,
        quizExplanation = "ProcessPoolExecutor distribue les tâches entre plusieurs processus."
    ),

    advancedLesson(
        id = "python-e-032",
        title = "Comprendre les objets Future",
        objective = "Récupérer le résultat d'une tâche exécutée en arrière-plan.",
        explanation = "Un Future représente le résultat éventuel d'une opération asynchrone ou exécutée dans un pool. result() attend le résultat. done() permet de vérifier si la tâche est terminée.",
        exampleCode = """
from concurrent.futures import ThreadPoolExecutor

def calculer():
    return 7 * 6

with ThreadPoolExecutor() as pool:
    futur = pool.submit(calculer)
    print(futur.done())
    print(futur.result())
""".trimIndent(),
        codeWalkthrough = "submit() retourne un Future. result() attend la fin de la tâche et récupère sa valeur.",
        exercise = "Soumets une fonction qui retourne Bonjour dans un pool et récupère son résultat.",
        correction = """
from concurrent.futures import ThreadPoolExecutor

def message():
    return "Bonjour"

with ThreadPoolExecutor() as pool:
    futur = pool.submit(message)
    resultat = futur.result()
    print(resultat)
""".trimIndent(),
        question = "Quelle méthode récupère le résultat d'un Future ?",
        answers = listOf("done()", "cancel()", "result()", "start()"),
        correctAnswerIndex = 2,
        quizExplanation = "result() attend la fin de la tâche si nécessaire et retourne son résultat."
    ),

    advancedLesson(
        id = "python-e-033",
        title = "Synchronisation avec Event",
        objective = "Coordonner plusieurs threads avec un signal.",
        explanation = "threading.Event fournit un signal partagé. Un thread peut attendre avec wait() et un autre déclencher le signal avec set(). clear() remet le signal à zéro.",
        exampleCode = """
import threading
import time

evenement = threading.Event()

def travailleur():
    print("En attente")
    evenement.wait()
    print("Signal reçu")

t = threading.Thread(target=travailleur)
t.start()

time.sleep(1)
evenement.set()
t.join()
""".trimIndent(),
        codeWalkthrough = "Le travailleur attend le signal. set() débloque les threads qui attendent sur l'événement.",
        exercise = "Crée un Event et fais attendre un thread jusqu'à l'appel de set().",
        correction = """
import threading

signal = threading.Event()

def attendre():
    signal.wait()
    print("Prêt à continuer")

t = threading.Thread(target=attendre)
t.start()

signal.set()
t.join()
""".trimIndent(),
        question = "Quelle méthode déclenche un Event ?",
        answers = listOf("wait()", "set()", "join()", "start()"),
        correctAnswerIndex = 1,
        quizExplanation = "set() active le signal et réveille les threads en attente."
    ),

    advancedLesson(
        id = "python-e-034",
        title = "Synchronisation avec Condition",
        objective = "Attendre qu'une condition partagée soit satisfaite.",
        explanation = "threading.Condition permet à des threads d'attendre une notification. wait() libère temporairement le verrou et attend. notify() réveille un thread en attente et notify_all() les réveille tous.",
        exampleCode = """
import threading

condition = threading.Condition()
pret = False

def consommateur():
    global pret
    with condition:
        while not pret:
            condition.wait()
        print("Donnée disponible")

def producteur():
    global pret
    with condition:
        pret = True
        condition.notify()

t = threading.Thread(target=consommateur)
t.start()
producteur()
t.join()
""".trimIndent(),
        codeWalkthrough = "Le consommateur attend tant que pret est faux. Le producteur modifie la condition et envoie une notification.",
        exercise = "Crée une Condition pour réveiller un thread lorsqu'une donnée devient disponible.",
        correction = """
import threading

condition = threading.Condition()
disponible = False

def attendre():
    global disponible
    with condition:
        while not disponible:
            condition.wait()
        print("Donnée prête")

t = threading.Thread(target=attendre)
t.start()

with condition:
    disponible = True
    condition.notify_all()

t.join()
""".trimIndent(),
        question = "Quelle méthode réveille tous les threads en attente ?",
        answers = listOf("notify()", "notify_all()", "set()", "release_all()"),
        correctAnswerIndex = 1,
        quizExplanation = "notify_all() notifie tous les threads qui attendent sur la condition."
    ),

    advancedLesson(
        id = "python-e-035",
        title = "Les sémaphores",
        objective = "Limiter le nombre de threads accédant simultanément à une ressource.",
        explanation = "threading.Semaphore utilise un compteur. acquire() consomme une autorisation et release() la restitue. Il est utile pour limiter le nombre de connexions ou d'opérations simultanées.",
        exampleCode = """
import threading
import time

semaphore = threading.Semaphore(2)

def acces(numero):
    with semaphore:
        print("Accès", numero)
        time.sleep(1)

threads = [
    threading.Thread(target=acces, args=(i,))
    for i in range(5)
]

for t in threads:
    t.start()

for t in threads:
    t.join()
""".trimIndent(),
        codeWalkthrough = "Le sémaphore autorise deux accès simultanés. Les autres threads attendent qu'une autorisation soit libérée.",
        exercise = "Crée un sémaphore qui autorise au maximum deux threads dans une section protégée.",
        correction = """
import threading

limite = threading.Semaphore(2)

def utiliser(numero):
    with limite:
        print("Ressource utilisée par", numero)

threads = [
    threading.Thread(target=utiliser, args=(i,))
    for i in range(4)
]

for t in threads:
    t.start()

for t in threads:
    t.join()
""".trimIndent(),
        question = "Quel est le rôle d'un sémaphore ?",
        answers = listOf("Supprimer les threads", "Limiter les accès simultanés", "Créer des classes", "Convertir les types"),
        correctAnswerIndex = 1,
        quizExplanation = "Un sémaphore limite le nombre d'opérations pouvant accéder simultanément à une ressource."
    ),

    advancedLesson(
        id = "python-e-036",
        title = "Les verrous réentrants RLock",
        objective = "Autoriser un même thread à reprendre un verrou qu'il possède déjà.",
        explanation = "RLock est un verrou réentrant. Le thread qui le possède peut l'acquérir plusieurs fois, à condition de le libérer autant de fois. Il est utile pour des fonctions imbriquées qui partagent le même verrou.",
        exampleCode = """
import threading

verrou = threading.RLock()

def interne():
    with verrou:
        print("Fonction interne")

def externe():
    with verrou:
        print("Fonction externe")
        interne()

externe()
""".trimIndent(),
        codeWalkthrough = "externe acquiert le verrou puis appelle interne. Le même thread peut acquérir à nouveau ce RLock.",
        exercise = "Crée deux fonctions imbriquées qui utilisent le même RLock.",
        correction = """
import threading

lock = threading.RLock()

def seconde():
    with lock:
        print("Seconde fonction")

def premiere():
    with lock:
        print("Première fonction")
        seconde()

premiere()
""".trimIndent(),
        question = "Quelle caractéristique distingue RLock de Lock ?",
        answers = listOf("Il ne peut jamais être libéré", "Le même thread peut le reprendre", "Il crée un processus", "Il remplace asyncio"),
        correctAnswerIndex = 1,
        quizExplanation = "RLock autorise le thread propriétaire à acquérir plusieurs fois le verrou."
    ),

    advancedLesson(
        id = "python-e-037",
        title = "Les variables locales aux threads",
        objective = "Stocker des données séparées pour chaque thread.",
        explanation = "threading.local() crée un espace d'attributs local à chaque thread. Deux threads peuvent utiliser le même nom d'attribut sans partager sa valeur.",
        exampleCode = """
import threading

donnees = threading.local()

def travail(nom):
    donnees.utilisateur = nom
    print(donnees.utilisateur)

a = threading.Thread(target=travail, args=("Alice",))
b = threading.Thread(target=travail, args=("Bob",))

a.start()
b.start()
a.join()
b.join()
""".trimIndent(),
        codeWalkthrough = "Chaque thread possède sa propre valeur donnees.utilisateur. Les données ne sont pas partagées entre les deux threads.",
        exercise = "Crée une variable locale aux threads nommée identifiant et attribue une valeur différente à chaque thread.",
        correction = """
import threading

contexte = threading.local()

def afficher(valeur):
    contexte.identifiant = valeur
    print(contexte.identifiant)

threads = [
    threading.Thread(target=afficher, args=(10,)),
    threading.Thread(target=afficher, args=(20,))
]

for t in threads:
    t.start()

for t in threads:
    t.join()
""".trimIndent(),
        question = "À quoi sert threading.local() ?",
        answers = listOf("À partager une variable globale", "À isoler des données par thread", "À lancer un serveur", "À arrêter un processus"),
        correctAnswerIndex = 1,
        quizExplanation = "threading.local() fournit des attributs distincts pour chaque thread."
    ),

    advancedLesson(
        id = "python-e-038",
        title = "Les primitives Barrier",
        objective = "Faire attendre plusieurs threads jusqu'à ce qu'ils soient tous arrivés.",
        explanation = "threading.Barrier synchronise un nombre défini de threads. Chaque thread appelle wait(). Aucun ne poursuit avant que le nombre attendu de participants ait atteint la barrière.",
        exampleCode = """
import threading

barriere = threading.Barrier(3)

def travail(numero):
    print("Prêt", numero)
    barriere.wait()
    print("Départ", numero)

threads = [
    threading.Thread(target=travail, args=(i,))
    for i in range(3)
]

for t in threads:
    t.start()

for t in threads:
    t.join()
""".trimIndent(),
        codeWalkthrough = "La barrière attend trois participants. Lorsque le troisième arrive, tous peuvent continuer.",
        exercise = "Crée une barrière pour deux threads et fais-les attendre avant d'afficher la suite.",
        correction = """
import threading

barriere = threading.Barrier(2)

def participant(nom):
    print(nom, "est prêt")
    barriere.wait()
    print(nom, "continue")

a = threading.Thread(target=participant, args=("A",))
b = threading.Thread(target=participant, args=("B",))

a.start()
b.start()
a.join()
b.join()
""".trimIndent(),
        question = "Quand les threads franchissent-ils une Barrier ?",
        answers = listOf("Dès le premier thread", "Quand tous les participants requis arrivent", "Après dix secondes", "Quand le programme se ferme"),
        correctAnswerIndex = 1,
        quizExplanation = "La barrière libère les participants lorsque le nombre attendu est atteint."
    ),

    advancedLesson(
        id = "python-e-039",
        title = "Détecter les erreurs dans les Future",
        objective = "Gérer les exceptions produites par une tâche exécutée en arrière-plan.",
        explanation = "Une tâche soumise à un executor peut échouer. L'appel à Future.result() relance l'exception dans le thread qui récupère le résultat. Il faut donc utiliser try et except.",
        exampleCode = """
from concurrent.futures import ThreadPoolExecutor

def diviser(a, b):
    return a / b

with ThreadPoolExecutor() as pool:
    futur = pool.submit(diviser, 10, 0)

    try:
        print(futur.result())
    except ZeroDivisionError:
        print("Division impossible")
""".trimIndent(),
        codeWalkthrough = "La fonction échoue dans le worker. result() transmet l'exception au code appelant, qui la traite.",
        exercise = "Soumets une division dans un pool et gère une éventuelle division par zéro.",
        correction = """
from concurrent.futures import ThreadPoolExecutor

def calculer(a, b):
    return a / b

with ThreadPoolExecutor() as pool:
    futur = pool.submit(calculer, 8, 0)

    try:
        resultat = futur.result()
        print(resultat)
    except ZeroDivisionError:
        print("Erreur : division par zéro")
""".trimIndent(),
        question = "Quand une tâche Future échoue, où son exception peut-elle être relancée ?",
        answers = listOf("Dans result()", "Dans start()", "Dans print()", "Dans import"),
        correctAnswerIndex = 0,
        quizExplanation = "Future.result() relance l'exception produite par la tâche."
    ),

    advancedLesson(
        id = "python-e-040",
        title = "Choisir entre asyncio, threads et processus",
        objective = "Sélectionner le bon modèle de concurrence selon le travail.",
        explanation = "asyncio convient aux nombreuses opérations d'entrée-sortie asynchrones. Les threads sont utiles pour les entrées-sorties utilisant des API bloquantes. Les processus conviennent aux calculs intensifs qui peuvent être répartis sur plusieurs cœurs.",
        exampleCode = """
import asyncio
from concurrent.futures import ThreadPoolExecutor, ProcessPoolExecutor

async def attente_reseau():
    await asyncio.sleep(1)
    return "Réponse réseau"

def lecture_fichier():
    return "Fichier lu"

def calcul_intensif(n):
    return sum(i * i for i in range(n))

async def main():
    print(await attente_reseau())

asyncio.run(main())

with ThreadPoolExecutor() as pool:
    print(pool.submit(lecture_fichier).result())

if __name__ == "__main__":
    with ProcessPoolExecutor() as pool:
        print(pool.submit(calcul_intensif, 1000).result())
""".trimIndent(),
        codeWalkthrough = "L'exemple distingue une attente asynchrone, une opération bloquante et un calcul pouvant utiliser un processus séparé.",
        exercise = "Explique quel modèle tu choisirais pour une requête réseau asynchrone, une lecture bloquante et un calcul mathématique intensif.",
        correction = """
# Requête réseau asynchrone : asyncio
# Lecture bloquante : ThreadPoolExecutor
# Calcul intensif : ProcessPoolExecutor

import asyncio

async def requete():
    await asyncio.sleep(1)
    return "Réponse reçue"

print(asyncio.run(requete()))
""".trimIndent(),
        question = "Quel outil est généralement adapté aux calculs intensifs répartis sur plusieurs cœurs ?",
        answers = listOf("asyncio uniquement", "ProcessPoolExecutor", "threading.local()", "queue.Queue uniquement"),
        correctAnswerIndex = 1,
        quizExplanation = "ProcessPoolExecutor distribue les calculs entre plusieurs processus."
    )
)
