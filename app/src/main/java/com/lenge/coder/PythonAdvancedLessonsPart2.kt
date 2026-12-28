package com.lenge.coder

fun pythonAdvancedLessonsPart2(): List<LearningLesson> = listOf(

    advancedLesson(
        "python-a-011",
        "Approfondir les classes",
        "Organiser les données et comportements dans des classes réutilisables.",
        "Une classe définit la structure et les comportements de ses objets. L'initialisation se fait avec __init__. Chaque objet possède ses propres attributs d'instance.",
        """
class Etudiant:
    def __init__(self, nom, note):
        self.nom = nom
        self.note = note

    def afficher(self):
        print(f"{self.nom} : {self.note}/20")

etudiant = Etudiant("Amina", 17)
etudiant.afficher()
""".trimIndent(),
        "Etudiant est la classe. __init__ initialise nom et note. afficher est une méthode qui utilise les données de l'objet grâce à self.",
        "Crée une classe Produit avec nom et prix, puis une méthode afficher() qui présente le produit.",
        """
class Produit:
    def __init__(self, nom, prix):
        self.nom = nom
        self.prix = prix

    def afficher(self):
        print(f"{self.nom} coûte {self.prix} euros")

produit = Produit("Clavier", 25)
produit.afficher()
""".trimIndent(),
        "Quel est le rôle de self dans une méthode d'instance ?",
        listOf("Référencer l'objet courant", "Créer un nouveau module", "Supprimer la classe", "Arrêter Python"),
        0,
        "self représente l'instance sur laquelle la méthode est appelée."
    ),

    advancedLesson(
        "python-a-012",
        "Comprendre l'héritage",
        "Réutiliser les propriétés et méthodes d'une classe parent.",
        "L'héritage permet à une classe enfant de récupérer les attributs et méthodes d'une classe parent. Cela facilite la réutilisation et la spécialisation du code.",
        """
class Animal:
    def parler(self):
        print("L'animal fait un bruit")

class Chien(Animal):
    def aboyer(self):
        print("Wouf !")

chien = Chien()
chien.parler()
chien.aboyer()
""".trimIndent(),
        "Chien hérite de Animal. L'objet chien peut donc utiliser parler() et sa propre méthode aboyer().",
        "Crée une classe Vehicule avec une méthode demarrer(), puis une classe Voiture qui hérite de Vehicule.",
        """
class Vehicule:
    def demarrer(self):
        print("Le véhicule démarre")

class Voiture(Vehicule):
    pass

ma_voiture = Voiture()
ma_voiture.demarrer()
""".trimIndent(),
        "Comment une classe hérite-t-elle d'une autre en Python ?",
        listOf("Avec le mot-clé extends", "En mettant la classe parent entre parenthèses", "Avec import", "Avec return"),
        1,
        "La classe parent est indiquée entre parenthèses après le nom de la classe enfant."
    ),

    advancedLesson(
        "python-a-013",
        "Redéfinir une méthode",
        "Personnaliser dans une classe enfant une méthode héritée.",
        "Une classe enfant peut redéfinir une méthode héritée pour lui donner un comportement différent. C'est une forme de spécialisation du comportement.",
        """
class Animal:
    def parler(self):
        print("Son inconnu")

class Chat(Animal):
    def parler(self):
        print("Miaou")

animal = Animal()
chat = Chat()

animal.parler()
chat.parler()
""".trimIndent(),
        "Chat possède sa propre version de parler(). Lorsqu'on appelle cette méthode sur un objet Chat, c'est la version redéfinie qui est exécutée.",
        "Crée une classe Oiseau héritant de Animal et redéfinis parler() pour afficher « Cui cui ».",
        """
class Animal:
    def parler(self):
        print("Son inconnu")

class Oiseau(Animal):
    def parler(self):
        print("Cui cui")

oiseau = Oiseau()
oiseau.parler()
""".trimIndent(),
        "Que signifie redéfinir une méthode ?",
        listOf("Créer une méthode de même nom dans la classe enfant", "Supprimer toutes les méthodes", "Importer une bibliothèque", "Créer un fichier"),
        0,
        "La classe enfant fournit sa propre implémentation d'une méthode héritée."
    ),

    advancedLesson(
        "python-a-014",
        "Utiliser super()",
        "Appeler les méthodes de la classe parent depuis une classe enfant.",
        "super() permet d'accéder à une implémentation définie dans la hiérarchie des classes. Il est souvent utilisé pour compléter l'initialisation du parent.",
        """
class Personne:
    def __init__(self, nom):
        self.nom = nom

class Employe(Personne):
    def __init__(self, nom, poste):
        super().__init__(nom)
        self.poste = poste

employe = Employe("David", "Développeur")
print(employe.nom)
print(employe.poste)
""".trimIndent(),
        "super().__init__(nom) appelle le constructeur de Personne. Employe ajoute ensuite son attribut poste.",
        "Crée une classe Animal avec un attribut nom, puis une classe Chat qui ajoute un attribut couleur en utilisant super().",
        """
class Animal:
    def __init__(self, nom):
        self.nom = nom

class Chat(Animal):
    def __init__(self, nom, couleur):
        super().__init__(nom)
        self.couleur = couleur

chat = Chat("Milo", "noir")
print(chat.nom, chat.couleur)
""".trimIndent(),
        "À quoi sert super() ?",
        listOf("Appeler une implémentation dans la classe parente ou la hiérarchie", "Supprimer un objet", "Créer un dictionnaire", "Remplacer self partout"),
        0,
        "super() donne accès à la prochaine implémentation dans la résolution des méthodes."
    ),

    advancedLesson(
        "python-a-015",
        "Les méthodes de classe",
        "Créer des méthodes qui travaillent avec la classe plutôt qu'une instance.",
        "Une méthode de classe utilise le décorateur @classmethod. Son premier paramètre est généralement nommé cls et représente la classe elle-même.",
        """
class Utilisateur:
    nombre = 0

    def __init__(self, nom):
        self.nom = nom
        Utilisateur.nombre += 1

    @classmethod
    def afficher_nombre(cls):
        return cls.nombre

Utilisateur("Amina")
Utilisateur("David")

print(Utilisateur.afficher_nombre())
""".trimIndent(),
        "classmethod transforme afficher_nombre en méthode de classe. cls permet d'accéder à l'attribut partagé nombre.",
        "Crée une classe Livre qui compte le nombre de livres créés et fournit une méthode de classe pour afficher ce nombre.",
        """
class Livre:
    nombre = 0

    def __init__(self, titre):
        self.titre = titre
        Livre.nombre += 1

    @classmethod
    def compter(cls):
        return cls.nombre

Livre("Python")
Livre("Java")

print(Livre.compter())
""".trimIndent(),
        "Quel décorateur transforme une méthode en méthode de classe ?",
        listOf("@staticmethod", "@classmethod", "@property", "@abstractmethod"),
        1,
        "@classmethod transmet la classe comme premier argument, généralement appelé cls."
    ),

    advancedLesson(
        "python-a-016",
        "Les méthodes statiques",
        "Créer des fonctions liées à une classe sans accès automatique à l'instance.",
        "Une méthode statique utilise @staticmethod. Elle ne reçoit automatiquement ni self ni cls. Elle est utile pour regrouper une fonction logique avec une classe.",
        """
class Calculatrice:
    @staticmethod
    def additionner(a, b):
        return a + b

print(Calculatrice.additionner(8, 5))
""".trimIndent(),
        "additionner ne dépend d'aucun attribut d'objet ou de classe. Elle peut être appelée directement depuis Calculatrice.",
        "Ajoute une méthode statique est_pair(nombre) qui retourne True si le nombre est pair.",
        """
class Nombres:
    @staticmethod
    def est_pair(nombre):
        return nombre % 2 == 0

print(Nombres.est_pair(8))
print(Nombres.est_pair(5))
""".trimIndent(),
        "Une méthode statique reçoit-elle automatiquement self ?",
        listOf("Oui", "Non", "Seulement avec return", "Seulement dans une boucle"),
        1,
        "Une méthode statique ne reçoit automatiquement ni self ni cls."
    ),

    advancedLesson(
        "python-a-017",
        "Les propriétés avec @property",
        "Contrôler l'accès à un attribut avec une propriété.",
        "Le décorateur @property permet d'utiliser une méthode comme un attribut. Il aide à protéger les données et à contrôler leur lecture.",
        """
class Compte:
    def __init__(self, solde):
        self._solde = solde

    @property
    def solde(self):
        return self._solde

compte = Compte(500)
print(compte.solde)
""".trimIndent(),
        "solde est une propriété. On peut la lire comme un attribut avec compte.solde sans appeler explicitement une méthode.",
        "Crée une classe Personne avec un attribut privé par convention _nom et une propriété nom qui retourne ce nom.",
        """
class Personne:
    def __init__(self, nom):
        self._nom = nom

    @property
    def nom(self):
        return self._nom

personne = Personne("Amina")
print(personne.nom)
""".trimIndent(),
        "Quel est l'avantage de @property ?",
        listOf("Utiliser une méthode comme un attribut", "Supprimer une classe", "Créer automatiquement un fichier", "Exécuter une boucle"),
        0,
        "@property permet de contrôler l'accès à une donnée tout en gardant une syntaxe d'attribut."
    ),

    advancedLesson(
        "python-a-018",
        "Modifier une propriété avec setter",
        "Valider une valeur avant de modifier un attribut.",
        "Le décorateur @nom.setter permet de définir comment une propriété est modifiée. On peut ainsi vérifier les valeurs avant de les enregistrer.",
        """
class Produit:
    def __init__(self, prix):
        self._prix = prix

    @property
    def prix(self):
        return self._prix

    @prix.setter
    def prix(self, valeur):
        if valeur < 0:
            raise ValueError("Le prix ne peut pas être négatif")
        self._prix = valeur

produit = Produit(20)
produit.prix = 35
print(produit.prix)
""".trimIndent(),
        "Le setter vérifie que le nouveau prix n'est pas négatif. Si la valeur est incorrecte, ValueError est déclenchée.",
        "Crée une propriété age qui refuse les âges négatifs.",
        """
class Personne:
    def __init__(self, age):
        self._age = age

    @property
    def age(self):
        return self._age

    @age.setter
    def age(self, valeur):
        if valeur < 0:
            raise ValueError("Âge invalide")
        self._age = valeur

personne = Personne(20)
personne.age = 21
print(personne.age)
""".trimIndent(),
        "Quel décorateur permet de définir la modification d'une propriété ?",
        listOf("@property.setter", "@classmethod", "@staticmethod", "@override"),
        0,
        "Le setter associé à une propriété permet de contrôler les nouvelles valeurs."
    ),

    advancedLesson(
        "python-a-019",
        "Les méthodes spéciales",
        "Personnaliser le comportement des objets avec les méthodes à double soulignement.",
        "Les méthodes spéciales, aussi appelées méthodes magiques, permettent de définir le comportement d'un objet avec les opérations Python. Exemples : __str__, __len__ et __eq__.",
        """
class Equipe:
    def __init__(self, membres):
        self.membres = membres

    def __len__(self):
        return len(self.membres)

equipe = Equipe(["Amina", "David", "Sarah"])
print(len(equipe))
""".trimIndent(),
        "La méthode __len__ permet à len() de connaître le nombre de membres de l'objet Equipe.",
        "Crée une classe Panier contenant une liste d'articles et définis __len__ pour retourner le nombre d'articles.",
        """
class Panier:
    def __init__(self, articles):
        self.articles = articles

    def __len__(self):
        return len(self.articles)

panier = Panier(["Pain", "Lait", "Riz"])
print(len(panier))
""".trimIndent(),
        "À quoi servent les méthodes spéciales ?",
        listOf("Personnaliser le comportement des objets", "Installer Python", "Supprimer les variables", "Créer uniquement des chaînes"),
        0,
        "Les méthodes spéciales permettent aux objets de participer aux opérations et protocoles intégrés de Python."
    ),

    advancedLesson(
        "python-a-020",
        "Personnaliser l'affichage avec __str__",
        "Définir une représentation lisible d'un objet.",
        "__str__ retourne une chaîne destinée à l'utilisateur. Elle est appelée notamment par print() lorsqu'on affiche un objet.",
        """
class Etudiant:
    def __init__(self, nom, niveau):
        self.nom = nom
        self.niveau = niveau

    def __str__(self):
        return f"{self.nom} - Niveau {self.niveau}"

etudiant = Etudiant("David", "Avancé")
print(etudiant)
""".trimIndent(),
        "print(etudiant) appelle automatiquement etudiant.__str__() et affiche la chaîne retournée.",
        "Crée une classe Ordinateur avec marque et memoire, puis une représentation lisible grâce à __str__.",
        """
class Ordinateur:
    def __init__(self, marque, memoire):
        self.marque = marque
        self.memoire = memoire

    def __str__(self):
        return f"{self.marque} - {self.memoire} Go RAM"

pc = Ordinateur("Lenovo", 16)
print(pc)
""".trimIndent(),
        "Que doit retourner __str__ ?",
        listOf("Un entier", "Une chaîne de caractères", "Une classe", "Une liste obligatoirement"),
        1,
        "__str__ doit retourner une chaîne représentant l'objet de manière lisible."
    ),

    advancedLesson(
        "python-a-021",
        "Comparer des objets avec __eq__",
        "Définir comment deux objets sont considérés égaux.",
        "Par défaut, deux instances distinctes ne sont généralement pas égales. En définissant __eq__, on peut comparer leur contenu selon les règles de son application.",
        """
class Produit:
    def __init__(self, reference):
        self.reference = reference

    def __eq__(self, autre):
        if not isinstance(autre, Produit):
            return NotImplemented
        return self.reference == autre.reference

a = Produit("P100")
b = Produit("P100")

print(a == b)
""".trimIndent(),
        "__eq__ compare les références. NotImplemented indique que cette comparaison n'est pas prise en charge pour l'autre type.",
        "Crée une classe Carte avec un numéro et compare deux cartes grâce à __eq__.",
        """
class Carte:
    def __init__(self, numero):
        self.numero = numero

    def __eq__(self, autre):
        if not isinstance(autre, Carte):
            return NotImplemented
        return self.numero == autre.numero

print(Carte(10) == Carte(10))
print(Carte(10) == Carte(20))
""".trimIndent(),
        "Quelle méthode spéciale personnalise l'opérateur == ?",
        listOf("__str__", "__len__", "__eq__", "__init__"),
        2,
        "__eq__ définit le comportement de comparaison d'égalité."
    ),

    advancedLesson(
        "python-a-022",
        "Surcharger les opérateurs",
        "Définir le comportement de l'addition pour ses propres objets.",
        "La surcharge d'opérateurs permet d'utiliser des opérateurs comme + sur des objets personnalisés. La méthode __add__ définit le comportement de l'addition.",
        """
class Point:
    def __init__(self, x, y):
        self.x = x
        self.y = y

    def __add__(self, autre):
        return Point(self.x + autre.x, self.y + autre.y)

    def __str__(self):
        return f"({self.x}, {self.y})"

p1 = Point(2, 3)
p2 = Point(4, 5)

print(p1 + p2)
""".trimIndent(),
        "p1 + p2 appelle __add__. Une nouvelle instance Point est créée avec les coordonnées additionnées.",
        "Crée une classe Prix dont l'addition de deux objets additionne leurs montants.",
        """
class Prix:
    def __init__(self, montant):
        self.montant = montant

    def __add__(self, autre):
        return Prix(self.montant + autre.montant)

    def __str__(self):
        return str(self.montant)

a = Prix(20)
b = Prix(15)

print(a + b)
""".trimIndent(),
        "Quelle méthode spéciale est associée à l'opérateur + ?",
        listOf("__add__", "__plus__", "__sum__", "__join__"),
        0,
        "__add__ définit le comportement de l'opérateur + pour les objets."
    ),

    advancedLesson(
        "python-a-023",
        "Comprendre l'encapsulation",
        "Protéger les données et contrôler les accès dans une classe.",
        "L'encapsulation consiste à regrouper les données et les méthodes qui les manipulent. En Python, un underscore initial signale une donnée interne par convention. Deux underscores déclenchent généralement le name mangling, mais ne garantissent pas une sécurité absolue.",
        """
class Banque:
    def __init__(self, solde):
        self.__solde = solde

    def consulter(self):
        return self.__solde

    def deposer(self, montant):
        if montant > 0:
            self.__solde += montant

compte = Banque(100)
compte.deposer(50)
print(compte.consulter())
""".trimIndent(),
        "__solde est un attribut à double underscore. Les méthodes consulter et deposer fournissent une interface contrôlée pour accéder au solde.",
        "Crée une classe Coffre avec un attribut __code et une méthode verifier(code) qui retourne True si le code correspond.",
        """
class Coffre:
    def __init__(self, code):
        self.__code = code

    def verifier(self, code):
        return self.__code == code

coffre = Coffre("2580")
print(coffre.verifier("2580"))
print(coffre.verifier("0000"))
""".trimIndent(),
        "Que cherche à faire l'encapsulation ?",
        listOf("Organiser et contrôler l'accès aux données", "Rendre toutes les données publiques", "Supprimer les méthodes", "Accélérer Internet"),
        0,
        "L'encapsulation organise les données et propose des méthodes contrôlées pour les manipuler."
    ),

    advancedLesson(
        "python-a-024",
        "Les classes abstraites",
        "Définir une structure commune que les classes enfants doivent compléter.",
        "Le module abc fournit ABC et abstractmethod. Une classe abstraite peut définir des méthodes obligatoires que les classes concrètes doivent implémenter.",
        """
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

carre = Carre(4)
print(carre.aire())
""".trimIndent(),
        "Forme impose la méthode aire(). Carre implémente cette méthode et peut donc être instanciée.",
        "Crée une classe abstraite Animal avec une méthode son(), puis une classe Chien qui retourne « Wouf ».",
        """
from abc import ABC, abstractmethod

class Animal(ABC):
    @abstractmethod
    def son(self):
        pass

class Chien(Animal):
    def son(self):
        return "Wouf"

chien = Chien()
print(chien.son())
""".trimIndent(),
        "Quel décorateur marque une méthode abstraite ?",
        listOf("@property", "@abstractmethod", "@staticmethod", "@classmethod"),
        1,
        "@abstractmethod indique qu'une méthode doit être implémentée par une classe concrète."
    ),

    advancedLesson(
        "python-a-025",
        "Comprendre le polymorphisme",
        "Utiliser une même interface avec plusieurs types d'objets.",
        "Le polymorphisme permet d'appeler une même méthode sur des objets différents, chaque objet fournissant son propre comportement. Python favorise souvent le duck typing : ce qui compte est le comportement disponible.",
        """
class Chien:
    def parler(self):
        return "Wouf"

class Chat:
    def parler(self):
        return "Miaou"

def faire_parler(animal):
    print(animal.parler())

animaux = [Chien(), Chat()]

for animal in animaux:
    faire_parler(animal)
""".trimIndent(),
        "La fonction faire_parler accepte différents objets tant qu'ils possèdent une méthode parler(). Chaque classe fournit son propre résultat.",
        "Crée deux classes PDF et Image avec une méthode ouvrir(). Écris une fonction afficher_document(objet) qui appelle ouvrir().",
        """
class PDF:
    def ouvrir(self):
        return "Ouverture du PDF"

class Image:
    def ouvrir(self):
        return "Ouverture de l'image"

def afficher_document(objet):
    print(objet.ouvrir())

afficher_document(PDF())
afficher_document(Image())
""".trimIndent(),
        "Quel est le principe du polymorphisme ?",
        listOf("Une interface commune avec des comportements adaptés", "Une seule classe dans tout programme", "Interdire l'héritage", "Transformer toutes les variables en nombres"),
        0,
        "Le polymorphisme permet d'utiliser une même opération avec des objets dont les comportements peuvent différer."
    )
)
