package com.lenge.coder

fun htmlIntermediateLessonsPart2(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-i-026", "Comprendre les métadonnées Open Graph",
        "Préparer l'aperçu d'une page lorsqu'elle est partagée.",
        "Les métadonnées Open Graph sont placées dans head. Elles indiquent notamment le titre, la description et l'image à utiliser lors du partage d'une page sur les plateformes compatibles.",
        """<meta property="og:title" content="Mon site">
<meta property="og:description" content="Découvrez mes cours.">
<meta property="og:image" content="https://example.com/image.jpg">
<meta property="og:type" content="website">""",
        "og:title définit le titre, og:description la description, og:image l'image et og:type le type de contenu.",
        "Ajoute un titre, une description et une image Open Graph à une page.",
        """<head>
<meta property="og:title" content="Formation HTML">
<meta property="og:description" content="Apprenez le HTML étape par étape.">
<meta property="og:image" content="https://example.com/cours.jpg">
<meta property="og:type" content="website">
</head>""",
        "Où place-t-on généralement les métadonnées Open Graph ?",
        listOf("Dans head", "Dans footer", "Dans body après footer", "Dans un fichier CSS"), 0,
        "Les métadonnées Open Graph sont généralement déclarées dans head."
    ),

    htmlLesson(
        "html-i-027", "Définir une URL canonique",
        "Indiquer l'adresse principale d'une page.",
        "Une URL canonique aide les moteurs de recherche à identifier la version principale d'un contenu lorsque plusieurs URL affichent une page similaire.",
        """<link rel="canonical" href="https://example.com/cours/html">""",
        "rel=\"canonical\" indique le type de relation et href fournit l'adresse de référence.",
        "Ajoute une URL canonique à une page de cours.",
        """<head>
<link rel="canonical" href="https://example.com/cours/html">
</head>""",
        "Quel attribut contient l'adresse canonique ?",
        listOf("href", "src", "alt", "action"), 0,
        "href contient l'URL de référence."
    ),

    htmlLesson(
        "html-i-028", "Comprendre les métadonnées robots",
        "Donner des indications d'indexation aux moteurs.",
        "La métadonnée robots fournit des directives aux robots d'indexation. noindex demande de ne pas indexer la page et follow autorise le suivi des liens. Les robots ne sont pas tous obligés de respecter ces directives.",
        """<meta name="robots" content="noindex, follow">""",
        "name=\"robots\" désigne les robots concernés. content contient les directives.",
        "Indique qu'une page ne doit pas être indexée mais que ses liens peuvent être suivis.",
        """<head>
<meta name="robots" content="noindex, follow">
</head>""",
        "Quelle directive demande de ne pas indexer une page ?",
        listOf("noindex", "nofollow", "index", "follow"), 0,
        "noindex demande aux robots compatibles de ne pas indexer la page."
    ),

    htmlLesson(
        "html-i-029", "Utiliser les liens de ressources",
        "Déclarer des ressources externes dans head.",
        "L'élément link relie le document à une ressource externe. Il peut notamment référencer une feuille CSS, une icône ou une ressource à précharger.",
        """<link rel="stylesheet" href="styles.css">
<link rel="icon" href="favicon.ico">
<link rel="preconnect" href="https://fonts.example.com">""",
        "stylesheet charge une feuille de style. icon définit une icône. preconnect anticipe une connexion à une origine.",
        "Relie une feuille CSS et une icône à ta page.",
        """<head>
<link rel="stylesheet" href="style.css">
<link rel="icon" href="favicon.ico">
</head>""",
        "Quelle valeur de rel référence une feuille CSS ?",
        listOf("stylesheet", "icon", "canonical", "author"), 0,
        "rel=\"stylesheet\" indique une feuille de style."
    ),

    htmlLesson(
        "html-i-030", "Précharger une ressource",
        "Améliorer la disponibilité d'une ressource importante.",
        "rel=\"preload\" demande au navigateur de récupérer tôt une ressource importante. Il faut préciser son type avec as et éviter de précharger des fichiers inutiles.",
        """<link rel="preload"
      href="police.woff2"
      as="font"
      type="font/woff2"
      crossorigin>""",
        "href indique le fichier, as indique sa catégorie et type précise son format. crossorigin est nécessaire dans certains cas pour les polices.",
        "Précharge une police WOFF2 appelée principale.woff2.",
        """<link rel="preload" href="principale.woff2"
as="font" type="font/woff2" crossorigin>""",
        "Quel attribut indique la catégorie de la ressource préchargée ?",
        listOf("as", "rel", "media", "target"), 0,
        "as précise le type de ressource à précharger."
    ),

    htmlLesson(
        "html-i-031", "Comprendre defer et async",
        "Contrôler le chargement des scripts externes.",
        "async télécharge un script en parallèle puis l'exécute dès qu'il est prêt. defer télécharge aussi en parallèle mais exécute le script après l'analyse HTML, en respectant l'ordre des scripts defer.",
        """<script src="analytics.js" async></script>
<script src="application.js" defer></script>""",
        "async convient aux scripts indépendants. defer est souvent adapté aux scripts qui utilisent le document HTML.",
        "Ajoute un script principal avec defer et un script indépendant avec async.",
        """<script src="app.js" defer></script>
<script src="mesure.js" async></script>""",
        "Quel attribut conserve l'ordre d'exécution entre plusieurs scripts defer ?",
        listOf("defer", "async", "src", "type"), 0,
        "Les scripts defer classiques sont exécutés dans l'ordre du document."
    ),

    htmlLesson(
        "html-i-032", "Utiliser les modules JavaScript",
        "Déclarer un script comme module.",
        "type=\"module\" permet d'utiliser les fonctionnalités JavaScript modernes comme import et export. Les modules sont différés par défaut et suivent les règles de sécurité des modules.",
        """<script type="module" src="app.js"></script>""",
        "type=\"module\" indique que le fichier est interprété comme un module JavaScript.",
        "Relie un fichier modules.js comme module JavaScript.",
        """<script type="module" src="modules.js"></script>""",
        "Quelle valeur de type active le système de modules JavaScript ?",
        listOf("module", "text", "javascript-classic", "async-module-only"), 0,
        "type=\"module\" déclare un script JavaScript modulaire."
    ),

    htmlLesson(
        "html-i-033", "Comprendre les formulaires GET et POST",
        "Choisir la méthode d'envoi d'un formulaire.",
        "GET ajoute généralement les données du formulaire à l'URL. POST envoie les données dans le corps de la requête. Le choix dépend de l'action et de la sensibilité des données. HTTPS reste nécessaire pour protéger le transport.",
        """<form action="/recherche" method="get">
  <label for="q">Recherche</label>
  <input id="q" name="q">
  <button type="submit">Rechercher</button>
</form>""",
        "action définit la destination. method définit la méthode HTTP. Les champs doivent posséder un attribut name pour être envoyés.",
        "Crée un formulaire de connexion utilisant POST avec un nom d'utilisateur et un mot de passe.",
        """<form action="/connexion" method="post">
<label for="user">Utilisateur</label>
<input id="user" name="user" required>
<label for="pass">Mot de passe</label>
<input id="pass" name="pass" type="password" required>
<button type="submit">Connexion</button>
</form>""",
        "Quelle méthode place généralement les données du formulaire dans le corps de la requête ?",
        listOf("POST", "GET", "HEAD", "TRACE"), 0,
        "POST transmet généralement les données dans le corps de la requête."
    ),

    htmlLesson(
        "html-i-034", "Envoyer des fichiers avec un formulaire",
        "Créer un formulaire de téléversement.",
        "Pour envoyer un fichier, un formulaire utilise method=\"post\" et enctype=\"multipart/form-data\". Le champ input doit avoir type=\"file\".",
        """<form action="/upload" method="post" enctype="multipart/form-data">
  <label for="fichier">Choisir un fichier</label>
  <input id="fichier" name="fichier" type="file">
  <button type="submit">Envoyer</button>
</form>""",
        "multipart/form-data permet de transmettre les fichiers et les autres champs du formulaire.",
        "Crée un formulaire qui permet de sélectionner une photo et de l'envoyer.",
        """<form action="/photos" method="post" enctype="multipart/form-data">
<label for="photo">Photo</label>
<input id="photo" name="photo" type="file" accept="image/*">
<button type="submit">Téléverser</button>
</form>""",
        "Quel enctype est nécessaire pour envoyer un fichier ?",
        listOf("multipart/form-data", "text/plain", "application/json", "image/html"), 0,
        "multipart/form-data est l'encodage adapté aux formulaires contenant des fichiers."
    ),

    htmlLesson(
        "html-i-035", "Limiter les fichiers sélectionnés",
        "Utiliser accept et multiple.",
        "accept indique les types de fichiers proposés par le sélecteur. multiple autorise la sélection de plusieurs fichiers. Ces attributs ne remplacent pas la validation côté serveur.",
        """<input type="file" name="photos" accept="image/png,image/jpeg" multiple>""",
        "accept propose les formats PNG et JPEG. multiple autorise plusieurs sélections.",
        "Crée un champ autorisant plusieurs fichiers PDF.",
        """<input type="file" name="documents" accept=".pdf,application/pdf" multiple>""",
        "Quel attribut autorise plusieurs fichiers ?",
        listOf("multiple", "required", "readonly", "checked"), 0,
        "multiple autorise la sélection de plusieurs fichiers."
    ),

    htmlLesson(
        "html-i-036", "Créer un formulaire de recherche",
        "Utiliser les champs search et les bons libellés.",
        "type=\"search\" représente un champ de recherche. Il peut être accompagné d'un label et d'un bouton de soumission.",
        """<form action="/recherche" method="get">
  <label for="terme">Rechercher un cours</label>
  <input id="terme" name="q" type="search">
  <button type="submit">Rechercher</button>
</form>""",
        "type search indique la nature du champ. name=q définit le nom du paramètre envoyé.",
        "Crée un formulaire de recherche de produits avec un bouton.",
        """<form action="/produits" method="get">
<label for="produit">Produit</label>
<input id="produit" name="q" type="search">
<button type="submit">Chercher</button>
</form>""",
        "Quel type d'input est adapté à une recherche ?",
        listOf("search", "password", "color", "hidden"), 0,
        "type=\"search\" est destiné à la saisie d'une recherche."
    ),

    htmlLesson(
        "html-i-037", "Associer un champ à un formulaire",
        "Utiliser l'attribut form.",
        "Un contrôle de formulaire peut être placé en dehors de l'élément form et lui être associé grâce à l'attribut form qui référence l'identifiant du formulaire.",
        """<form id="inscription" action="/inscription">
  <button type="submit">Envoyer</button>
</form>
<input form="inscription" name="email" type="email">""",
        "form=\"inscription\" associe le champ au formulaire dont l'id est inscription.",
        "Place un champ de nom hors du formulaire mais associe-le au formulaire inscription.",
        """<form id="inscription" action="/inscription" method="post">
<button type="submit">Envoyer</button>
</form>
<input form="inscription" name="nom" type="text">""",
        "Quelle valeur doit contenir l'attribut form ?",
        listOf("L'id du formulaire associé", "L'URL du serveur", "Le nom du champ", "Le type du champ"), 0,
        "L'attribut form référence l'id du formulaire."
    ),

    htmlLesson(
        "html-i-038", "Comprendre les boutons de formulaire",
        "Différencier submit, reset et button.",
        "submit envoie le formulaire. reset réinitialise les champs à leurs valeurs initiales. button ne possède pas d'action native de formulaire et sert souvent avec JavaScript.",
        """<form>
  <input name="nom">
  <button type="submit">Envoyer</button>
  <button type="reset">Effacer</button>
  <button type="button">Action personnalisée</button>
</form>""",
        "Chaque type décrit le comportement du bouton. Il est important de préciser type pour éviter une soumission involontaire.",
        "Crée un formulaire avec un bouton Envoyer et un bouton Réinitialiser.",
        """<form>
<input name="nom">
<button type="submit">Envoyer</button>
<button type="reset">Réinitialiser</button>
</form>""",
        "Quel type réinitialise les champs d'un formulaire ?",
        listOf("reset", "submit", "button", "clear"), 0,
        "type=\"reset\" rétablit les valeurs initiales des champs."
    ),

    htmlLesson(
        "html-i-039", "Utiliser output",
        "Afficher le résultat d'un calcul dans un formulaire.",
        "output représente le résultat d'un calcul ou d'une action. Il peut être associé à des champs avec l'attribut for.",
        """<form oninput="resultat.value = Number(a.value) + Number(b.value)">
  <input id="a" name="a" type="number" value="2">
  <input id="b" name="b" type="number" value="3">
  <output name="resultat" for="a b">5</output>
</form>""",
        "output affiche le résultat. for référence les champs qui contribuent au calcul. Le calcul de cet exemple est réalisé par JavaScript via oninput.",
        "Crée deux champs numériques et un output destiné à afficher leur somme.",
        """<form oninput="total.value = Number(x.value) + Number(y.value)">
<input id="x" name="x" type="number" value="1">
<input id="y" name="y" type="number" value="2">
<output name="total" for="x y">3</output>
</form>""",
        "Quel élément représente le résultat d'un calcul ?",
        listOf("output", "result", "meter", "summary"), 0,
        "output représente le résultat d'un calcul ou d'une action."
    ),

    htmlLesson(
        "html-i-040", "Créer des formulaires avec autocomplete",
        "Aider le navigateur à reconnaître les données saisies.",
        "autocomplete peut indiquer le type d'information attendu, comme name, email, username ou current-password. Cela aide les navigateurs et gestionnaires de mots de passe.",
        """<form>
  <label for="email">E-mail</label>
  <input id="email" name="email" type="email" autocomplete="email">
  <label for="nom">Nom</label>
  <input id="nom" name="nom" autocomplete="name">
</form>""",
        "autocomplete fournit une indication standardisée sur la donnée attendue.",
        "Crée un champ pour un prénom et un champ pour un e-mail avec les valeurs autocomplete adaptées.",
        """<label for="prenom">Prénom</label>
<input id="prenom" name="prenom" autocomplete="given-name">
<label for="email">E-mail</label>
<input id="email" name="email" type="email" autocomplete="email">""",
        "Quelle valeur autocomplete convient à une adresse e-mail ?",
        listOf("email", "telephone", "country", "birthday"), 0,
        "autocomplete=\"email\" identifie un champ destiné à une adresse e-mail."
    ),

    htmlLesson(
        "html-i-041", "Créer une liste de navigation hiérarchique",
        "Organiser plusieurs niveaux de liens.",
        "Une navigation peut contenir des listes imbriquées pour représenter des catégories et sous-catégories. La structure doit rester compréhensible au clavier et avec les technologies d'assistance.",
        """<nav aria-label="Cours">
  <ul>
    <li><a href="index.html">Accueil</a></li>
    <li>Cours
      <ul>
        <li><a href="html.html">HTML</a></li>
        <li><a href="css.html">CSS</a></li>
      </ul>
    </li>
  </ul>
</nav>""",
        "La seconde ul est imbriquée dans un li et représente les sous-catégories.",
        "Crée une navigation contenant Programmation avec Python et Java comme sous-liens.",
        """<nav aria-label="Cours">
<ul>
<li><a href="index.html">Accueil</a></li>
<li>Programmation
<ul>
<li><a href="python.html">Python</a></li>
<li><a href="java.html">Java</a></li>
</ul>
</li>
</ul>
</nav>""",
        "Quel élément crée une liste non ordonnée ?",
        listOf("ul", "ol", "li", "dl"), 0,
        "ul crée une liste non ordonnée."
    ),

    htmlLesson(
        "html-i-042", "Créer une liste de définitions",
        "Présenter des termes et leurs descriptions.",
        "dl représente une liste de descriptions. dt définit un terme et dd fournit sa description.",
        """<dl>
  <dt>HTML</dt>
  <dd>Langage de balisage du web.</dd>
  <dt>CSS</dt>
  <dd>Langage de présentation.</dd>
</dl>""",
        "dl contient les entrées, dt représente le terme et dd sa description.",
        "Présente les termes HTML et JavaScript avec leur définition.",
        """<dl>
<dt>HTML</dt>
<dd>Structure le contenu web.</dd>
<dt>JavaScript</dt>
<dd>Ajoute des comportements aux pages.</dd>
</dl>""",
        "Quel élément contient le terme dans une liste de descriptions ?",
        listOf("dt", "dd", "dl", "li"), 0,
        "dt représente le terme à décrire."
    ),

    htmlLesson(
        "html-i-043", "Utiliser les attributs de langue",
        "Déclarer la langue d'un passage de texte.",
        "lang peut être placé sur html ou sur un élément particulier. Il permet de préciser la langue d'un contenu, notamment pour la prononciation et les outils d'assistance.",
        """<html lang="fr">
<body>
  <p>Bonjour.</p>
  <p lang="en">Welcome to my website.</p>
</body>
</html>""",
        "La page est principalement en français. Le second paragraphe indique qu'il est en anglais.",
        "Crée une page en français avec une phrase anglaise déclarée avec lang.",
        """<html lang="fr">
<body>
<p>Bienvenue.</p>
<p lang="en">Welcome!</p>
</body>
</html>""",
        "Quel attribut indique la langue d'un élément ?",
        listOf("lang", "language-code", "locale", "charset"), 0,
        "lang indique la langue du contenu."
    ),

    htmlLesson(
        "html-i-044", "Gérer le sens du texte",
        "Afficher correctement les langues de droite à gauche.",
        "dir définit la direction du texte. ltr signifie gauche à droite, rtl signifie droite à gauche et auto laisse le navigateur déterminer la direction à partir du contenu.",
        """<p dir="ltr">Texte français.</p>
<p dir="rtl" lang="ar">مرحبا</p>
<p dir="auto">Texte détecté automatiquement.</p>""",
        "dir=rtl convient notamment à l'arabe et à l'hébreu. La langue et la direction sont deux informations complémentaires.",
        "Crée un paragraphe arabe avec lang et dir appropriés.",
        """<p lang="ar" dir="rtl">مرحبا بكم</p>""",
        "Quelle valeur de dir indique une lecture de droite à gauche ?",
        listOf("rtl", "ltr", "auto-left", "right"), 0,
        "rtl signifie right to left, soit de droite à gauche."
    ),

    htmlLesson(
        "html-i-045", "Améliorer les descriptions d'images",
        "Choisir un texte alternatif pertinent.",
        "Le texte alt décrit la fonction ou l'information importante d'une image. Une image purement décorative utilise généralement alt=\"\" afin d'éviter une annonce inutile.",
        """<img src="graphique.png"
     alt="Les ventes augmentent de 20 % en juin">
<img src="ornement.svg" alt="">""",
        "La première image transmet une information et possède une description. La seconde est décorative et utilise un texte alternatif vide.",
        "Ajoute une image informative avec une description et une image décorative avec alt vide.",
        """<img src="resultats.png" alt="Résultats des examens en hausse">
<img src="decoration.svg" alt="">""",
        "Quelle valeur de alt convient à une image purement décorative ?",
        listOf("Une chaîne vide", "Le nom du fichier", "Aucun attribut alt", "Le mot image"), 0,
        "alt vide indique aux technologies d'assistance que l'image est décorative."
    ),

    htmlLesson(
        "html-i-046", "Utiliser figure et figcaption",
        "Associer une légende à un média ou à une illustration.",
        "figure représente un contenu autonome, comme une image ou un graphique. figcaption fournit sa légende.",
        """<figure>
  <img src="schema.png" alt="Schéma d'un réseau informatique">
  <figcaption>Figure 1 : architecture du réseau.</figcaption>
</figure>""",
        "figure regroupe l'image et sa légende. figcaption décrit le contenu présenté.",
        "Crée une figure contenant une photo et une légende.",
        """<figure>
<img src="ordinateur.jpg" alt="Ordinateur portable sur un bureau">
<figcaption>Un poste de travail informatique.</figcaption>
</figure>""",
        "Quel élément contient la légende d'une figure ?",
        listOf("figcaption", "caption", "legend", "summary"), 0,
        "figcaption fournit la légende de figure."
    ),

    htmlLesson(
        "html-i-047", "Afficher une date sémantique",
        "Utiliser l'élément time.",
        "time représente une date ou une heure. datetime fournit une valeur exploitable par les machines, tandis que le texte intérieur reste lisible par les visiteurs.",
        """<p>Publié le <time datetime="2026-12-28">28 décembre 2026</time>.</p>""",
        "datetime utilise une représentation normalisée de la date. Le texte visible peut être présenté dans la langue du site.",
        "Ajoute une date du 1er janvier 2027 avec une valeur datetime correcte.",
        """<time datetime="2027-01-01">1er janvier 2027</time>""",
        "Quel attribut contient la date normalisée ?",
        listOf("datetime", "date", "value", "timestamp"), 0,
        "datetime fournit la valeur de date ou d'heure lisible par les machines."
    ),

    htmlLesson(
        "html-i-048", "Utiliser les éléments de code",
        "Présenter des extraits de programmation.",
        "code représente un fragment de code informatique. pre conserve les espaces et retours à la ligne. Ils peuvent être combinés pour afficher un bloc de code.",
        """<pre><code>print("Bonjour")
print("HTML et Python")</code></pre>""",
        "pre conserve la mise en forme du bloc. code identifie son contenu comme du code informatique.",
        "Affiche un bloc contenant une instruction Python avec pre et code.",
        """<pre><code>nom = "Justin"
print(nom)</code></pre>""",
        "Quel élément conserve les espaces et retours à la ligne ?",
        listOf("pre", "code", "span", "strong"), 0,
        "pre présente du texte préformaté."
    ),

    htmlLesson(
        "html-i-049", "Présenter les raccourcis clavier",
        "Utiliser kbd et samp.",
        "kbd représente une saisie utilisateur, souvent au clavier. samp représente un exemple de sortie produite par un programme.",
        """<p>Appuyez sur <kbd>Ctrl</kbd> + <kbd>S</kbd>.</p>
<p>Résultat : <samp>Fichier enregistré.</samp></p>""",
        "kbd identifie les touches saisies. samp identifie une sortie d'exemple.",
        "Présente le raccourci Ctrl+C et un message de sortie avec les bons éléments.",
        """<p>Copier : <kbd>Ctrl</kbd> + <kbd>C</kbd></p>
<p><samp>Texte copié.</samp></p>""",
        "Quel élément représente une saisie au clavier ?",
        listOf("kbd", "samp", "code", "var"), 0,
        "kbd représente une entrée utilisateur au clavier."
    ),

    htmlLesson(
        "html-i-050", "Projet intermédiaire : formulaire d'inscription",
        "Construire un formulaire structuré et accessible.",
        "Ce projet combine les labels, fieldset, legend, validation native, autocomplete, types de champs et boutons. La validation HTML améliore l'expérience mais doit être complétée côté serveur.",
        """<form action="/inscription" method="post">
  <fieldset>
    <legend>Créer un compte</legend>
    <label for="nom">Nom</label>
    <input id="nom" name="nom" autocomplete="name" required>
    <label for="email">E-mail</label>
    <input id="email" name="email" type="email" autocomplete="email" required>
    <label for="age">Âge</label>
    <input id="age" name="age" type="number" min="18" max="100">
    <button type="submit">S'inscrire</button>
    <button type="reset">Réinitialiser</button>
  </fieldset>
</form>""",
        "Le formulaire utilise POST, regroupe les champs avec fieldset et legend et associe chaque label à son input. Les contraintes HTML améliorent la saisie mais ne remplacent pas la validation serveur.",
        "Réalise un formulaire d'inscription contenant nom, e-mail, date de naissance, pays avec suggestions et un bouton d'envoi.",
        """<form action="/inscription" method="post">
<fieldset>
<legend>Inscription</legend>
<label for="nom">Nom</label>
<input id="nom" name="nom" autocomplete="name" required>
<label for="email">E-mail</label>
<input id="email" name="email" type="email" autocomplete="email" required>
<label for="naissance">Date de naissance</label>
<input id="naissance" name="naissance" type="date">
<label for="pays">Pays</label>
<input id="pays" name="pays" list="pays-list">
<datalist id="pays-list">
<option value="Zambie">
<option value="RDC">
<option value="France">
</datalist>
<button type="submit">Envoyer</button>
</fieldset>
</form>""",
        "Quel élément regroupe les champs d'un formulaire avec une légende ?",
        listOf("fieldset", "section", "output", "datalist"), 0,
        "fieldset regroupe les contrôles associés et legend donne un titre au groupe."
    )
)
