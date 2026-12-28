package com.lenge.coder

fun htmlLesson(
    id: String,
    title: String,
    objective: String,
    explanation: String,
    exampleCode: String,
    walkthrough: String,
    exercise: String,
    correction: String,
    question: String,
    answers: List<String>,
    correct: Int,
    quizExplanation: String
): LearningLesson {
    return LearningLesson(
        id = id,
        title = title,
        objective = objective,
        explanation = explanation,
        exampleCode = exampleCode,
        codeWalkthrough = walkthrough,
        exercise = exercise,
        correction = correction,
        quiz = listOf(
            QuizQuestion(
                question = question,
                answers = answers,
                correctAnswerIndex = correct,
                explanation = quizExplanation
            )
        )
    )
}

fun htmlBeginnerLessonsPart1(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-b-001",
        "Introduction au HTML",
        "Comprendre le rôle du HTML dans une page web.",
        "HTML signifie HyperText Markup Language. C'est un langage de balisage utilisé pour organiser le contenu d'une page web : titres, textes, images, liens et formulaires. Il décrit la structure, pas le style.",
        """<h1>Bienvenue sur mon site</h1>
<p>Je découvre le HTML.</p>""",
        "h1 représente un titre principal. p représente un paragraphe. Le navigateur interprète ces balises pour afficher le contenu.",
        "Crée un titre Bienvenue et un paragraphe présentant ton premier site.",
        """<h1>Bienvenue</h1>
<p>Ceci est mon premier site web.</p>""",
        "Que signifie HTML ?",
        listOf("HyperText Markup Language", "HighText Machine Language", "Home Tool Markup Language", "Hyper Transfer Main Link"),
        0,
        "HTML signifie HyperText Markup Language."
    ),

    htmlLesson(
        "html-b-002",
        "Créer un document HTML",
        "Construire la structure minimale d'une page.",
        "Un document HTML moderne commence par DOCTYPE. L'élément html contient toute la page. head contient les informations du document et body contient le contenu visible.",
        """<!DOCTYPE html>
<html>
<head>
    <title>Ma page</title>
</head>
<body>
    <h1>Bonjour !</h1>
</body>
</html>""",
        "DOCTYPE indique HTML5. head contient le titre de l'onglet. body contient le titre visible dans la page.",
        "Crée un document HTML complet avec le titre Mon premier document et un message dans body.",
        """<!DOCTYPE html>
<html>
<head>
    <title>Mon premier document</title>
</head>
<body>
    <h1>Bienvenue sur mon site</h1>
</body>
</html>""",
        "Quelle déclaration indique au navigateur que le document utilise HTML5 ?",
        listOf("<!DOCTYPE html>", "<html5>", "<doctype>", "<head>"),
        0,
        "La déclaration correcte est <!DOCTYPE html>."
    ),

    htmlLesson(
        "html-b-003",
        "Comprendre les balises",
        "Reconnaître les balises ouvrantes et fermantes.",
        "Une balise HTML est généralement écrite entre les caractères inférieur et supérieur. Beaucoup d'éléments possèdent une balise ouvrante et une balise fermante. Le contenu se place entre les deux.",
        """<p>Bonjour le monde</p>
<h2>Mon deuxième titre</h2>""",
        "p ouvre un paragraphe et /p le ferme. h2 ouvre un titre de deuxième niveau et /h2 le ferme.",
        "Écris un paragraphe contenant le texte J'apprends les balises.",
        """<p>J'apprends les balises.</p>""",
        "Quel caractère est utilisé dans une balise fermante ?",
        listOf("/", "#", "@", "&"),
        0,
        "La barre oblique / indique une balise fermante."
    ),

    htmlLesson(
        "html-b-004",
        "Les titres HTML",
        "Utiliser correctement les six niveaux de titres.",
        "HTML propose six niveaux de titres, de h1 à h6. h1 représente le titre principal. Les niveaux suivants organisent les sections et sous-sections.",
        """<h1>Mon entreprise</h1>
<h2>Nos services</h2>
<h3>Développement web</h3>
<h4>Sites vitrines</h4>
<h5>Présentation</h5>
<h6>Informations complémentaires</h6>""",
        "Les titres créent une hiérarchie logique. Ils ne doivent pas être choisis uniquement pour leur taille visuelle.",
        "Crée un titre principal Formations, un sous-titre HTML et un troisième titre Les bases.",
        """<h1>Formations</h1>
<h2>HTML</h2>
<h3>Les bases</h3>""",
        "Quel élément représente le titre principal ?",
        listOf("h1", "h6", "title", "header2"),
        0,
        "h1 représente le titre principal du contenu."
    ),

    htmlLesson(
        "html-b-005",
        "Les paragraphes",
        "Organiser les textes avec l'élément p.",
        "L'élément p représente un paragraphe. Le navigateur ajoute généralement un espace avant et après chaque paragraphe. Pour séparer des idées, crée plusieurs paragraphes.",
        """<p>Je suis étudiant.</p>
<p>J'apprends le développement web.</p>""",
        "Chaque élément p forme un bloc de texte distinct.",
        "Crée deux paragraphes : Je m'appelle Justin et Je développe mon premier site.",
        """<p>Je m'appelle Justin.</p>
<p>Je développe mon premier site.</p>""",
        "Quelle balise crée un paragraphe ?",
        listOf("<p>", "<text>", "<paragraph>", "<h1>"),
        0,
        "L'élément p sert à créer un paragraphe."
    ),

    htmlLesson(
        "html-b-006",
        "Les retours à la ligne",
        "Insérer un saut de ligne avec br.",
        "L'élément br provoque un saut de ligne sans créer un nouveau paragraphe. C'est un élément vide : il ne nécessite pas de balise fermante.",
        """<p>
LENGE TECHNOLOGIES<br>
Développement web<br>
Zambie
</p>""",
        "Chaque br fait passer le texte suivant à la ligne.",
        "Affiche trois lignes : LENGE CODER, Apprendre le code, Construire l'avenir.",
        """<p>
LENGE CODER<br>
Apprendre le code<br>
Construire l'avenir
</p>""",
        "Quelle balise effectue un saut de ligne ?",
        listOf("<br>", "<line>", "<p>", "<hr>"),
        0,
        "br effectue un saut de ligne."
    ),

    htmlLesson(
        "html-b-007",
        "Créer une séparation horizontale",
        "Séparer visuellement des sections.",
        "L'élément hr représente une rupture thématique entre des contenus. Les navigateurs l'affichent souvent sous la forme d'une ligne horizontale.",
        """<h2>Présentation</h2>
<p>Bienvenue sur mon site.</p>
<hr>
<h2>Nos services</h2>
<p>Création de sites web.</p>""",
        "hr sépare les deux sections sans avoir besoin d'une balise fermante.",
        "Crée deux sections À propos et Contact, séparées par une ligne horizontale.",
        """<h2>À propos</h2>
<p>Présentation de mon activité.</p>
<hr>
<h2>Contact</h2>
<p>Écrivez-nous.</p>""",
        "Quel élément représente une séparation thématique ?",
        listOf("hr", "br", "separator", "line"),
        0,
        "hr représente une séparation thématique."
    ),

    htmlLesson(
        "html-b-008",
        "Mettre du texte en valeur",
        "Utiliser strong et em pour donner du sens au texte.",
        "strong indique une importance particulière. em indique une emphase. Ces éléments ont une signification sémantique et ne servent pas seulement à changer l'apparence.",
        """<p>
<strong>Attention :</strong>
respecte les consignes.
</p>
<p>
<em>Apprends chaque jour.</em>
</p>""",
        "strong marque une importance forte. em marque une emphase dans la phrase.",
        "Écris une phrase contenant le mot Important en strong et le mot apprendre en em.",
        """<p><strong>Important :</strong> il faut <em>apprendre</em> régulièrement.</p>""",
        "Quel élément indique une importance particulière ?",
        listOf("strong", "small", "span", "br"),
        0,
        "strong indique que le texte possède une importance particulière."
    ),

    htmlLesson(
        "html-b-009",
        "Le texte barré et le texte ajouté",
        "Découvrir del et ins.",
        "del représente un contenu supprimé. ins représente un contenu ajouté. Ces éléments permettent de montrer les modifications d'un texte.",
        """<p>
Prix : <del>100 $</del>
<ins>80 $</ins>
</p>""",
        "del marque l'ancien prix comme supprimé. ins indique le nouveau contenu ajouté.",
        "Affiche un ancien prix de 50 dollars barré et un nouveau prix de 40 dollars.",
        """<p>
<del>50 $</del>
<ins>40 $</ins>
</p>""",
        "Quel élément représente un contenu ajouté ?",
        listOf("ins", "del", "addtext", "new"),
        0,
        "ins représente un contenu inséré ou ajouté."
    ),

    htmlLesson(
        "html-b-010",
        "Les listes non ordonnées",
        "Créer une liste à puces.",
        "ul crée une liste non ordonnée. Chaque élément de la liste est placé dans un élément li. Le navigateur affiche généralement des puces.",
        """<ul>
    <li>HTML</li>
    <li>CSS</li>
    <li>JavaScript</li>
</ul>""",
        "ul englobe la liste. Chaque li représente un élément de cette liste.",
        "Crée une liste de trois langages : Python, Java et Kotlin.",
        """<ul>
    <li>Python</li>
    <li>Java</li>
    <li>Kotlin</li>
</ul>""",
        "Quel élément crée une liste non ordonnée ?",
        listOf("ul", "ol", "li", "list"),
        0,
        "ul crée une liste non ordonnée."
    ),

    htmlLesson(
        "html-b-011",
        "Les listes ordonnées",
        "Créer une liste numérotée.",
        "ol crée une liste ordonnée. Les éléments li sont présentés dans un ordre, généralement avec une numérotation automatique.",
        """<ol>
    <li>Ouvrir l'éditeur</li>
    <li>Écrire le code</li>
    <li>Tester la page</li>
</ol>""",
        "ol définit la liste numérotée. Le navigateur numérote les éléments li.",
        "Crée une liste numérotée des étapes : apprendre, pratiquer, réaliser un projet.",
        """<ol>
    <li>Apprendre</li>
    <li>Pratiquer</li>
    <li>Réaliser un projet</li>
</ol>""",
        "Quel élément crée une liste numérotée ?",
        listOf("ol", "ul", "li", "number"),
        0,
        "ol crée une liste ordonnée."
    ),

    htmlLesson(
        "html-b-012",
        "Les liens hypertextes",
        "Créer un lien vers une autre page.",
        "L'élément a crée un lien hypertexte. Son attribut href indique la destination. Le texte placé entre les balises devient cliquable.",
        """<a href="https://example.com">
Visiter le site
</a>""",
        "href contient l'adresse de destination. Visiter le site est le texte affiché et cliquable.",
        "Crée un lien vers https://www.wikipedia.org avec le texte Visiter Wikipédia.",
        """<a href="https://www.wikipedia.org">
Visiter Wikipédia
</a>""",
        "Quel attribut définit la destination d'un lien ?",
        listOf("href", "src", "alt", "link"),
        0,
        "href indique l'adresse vers laquelle le lien mène."
    ),

    htmlLesson(
        "html-b-013",
        "Ouvrir un lien dans un nouvel onglet",
        "Utiliser target et rel correctement.",
        "target=\"_blank\" demande au navigateur d'ouvrir le lien dans un nouveau contexte, généralement un nouvel onglet. Pour un lien externe, rel=\"noopener noreferrer\" améliore la sécurité et la confidentialité.",
        """<a href="https://example.com"
   target="_blank"
   rel="noopener noreferrer">
Ouvrir le site
</a>""",
        "target définit le contexte d'ouverture. rel précise la relation et les protections du lien.",
        "Crée un lien vers https://example.com qui s'ouvre dans un nouvel onglet avec les protections appropriées.",
        """<a href="https://example.com" target="_blank" rel="noopener noreferrer">Ouvrir</a>""",
        "Quelle valeur de target demande une ouverture dans un nouvel onglet ?",
        listOf("_blank", "_self", "_newpage", "_tab"),
        0,
        "_blank demande l'ouverture dans un nouveau contexte."
    ),

    htmlLesson(
        "html-b-014",
        "Afficher une image",
        "Insérer une image avec img.",
        "L'élément img affiche une image. src indique le chemin ou l'adresse de l'image. alt fournit une description textuelle utile notamment aux lecteurs d'écran et lorsque l'image ne se charge pas.",
        """<img src="photo.jpg"
     alt="Un paysage de montagne">""",
        "src désigne le fichier image. alt décrit son contenu. img est un élément vide.",
        "Affiche une image nommée logo.png avec une description LENGE CODER.",
        """<img src="logo.png" alt="Logo LENGE CODER">""",
        "Quel attribut indique le fichier image ?",
        listOf("src", "href", "alt", "file"),
        0,
        "src indique l'adresse ou le chemin du fichier image."
    ),

    htmlLesson(
        "html-b-015",
        "Définir la taille d'une image",
        "Utiliser width et height.",
        "Les attributs width et height peuvent définir les dimensions intrinsèques d'une image en pixels. Il est important de respecter ses proportions pour éviter une déformation.",
        """<img src="logo.png"
     alt="Logo"
     width="300"
     height="150">""",
        "width indique la largeur et height la hauteur. Les dimensions doivent correspondre aux proportions souhaitées.",
        "Affiche une image bannière.jpg avec une largeur de 600 et une hauteur de 200.",
        """<img src="banniere.jpg" alt="Bannière du site" width="600" height="200">""",
        "Quel attribut définit la largeur d'une image ?",
        listOf("width", "height", "size", "length"),
        0,
        "width définit la largeur."
    ),

    htmlLesson(
        "html-b-016",
        "Créer un tableau",
        "Comprendre table, tr et td.",
        "table définit un tableau. tr représente une ligne. td représente une cellule contenant des données. Les tableaux servent à présenter des données tabulaires, pas à construire toute la mise en page.",
        """<table>
    <tr>
        <td>Nom</td>
        <td>Âge</td>
    </tr>
    <tr>
        <td>Justin</td>
        <td>20</td>
    </tr>
</table>""",
        "Le tableau contient deux lignes. Chaque ligne contient deux cellules de données.",
        "Crée un tableau avec une ligne contenant Python et Débutant.",
        """<table>
    <tr>
        <td>Python</td>
        <td>Débutant</td>
    </tr>
</table>""",
        "Quel élément représente une ligne de tableau ?",
        listOf("tr", "td", "th", "row"),
        0,
        "tr représente une ligne du tableau."
    ),

    htmlLesson(
        "html-b-017",
        "Les en-têtes de tableau",
        "Utiliser th et thead.",
        "th représente une cellule d'en-tête. thead regroupe les lignes d'en-tête d'un tableau. Ces éléments rendent les tableaux plus compréhensibles.",
        """<table>
    <thead>
        <tr>
            <th>Nom</th>
            <th>Langage</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>Justin</td>
            <td>Python</td>
        </tr>
    </tbody>
</table>""",
        "thead regroupe l'en-tête. th indique les titres des colonnes. tbody contient les données.",
        "Crée un tableau avec les en-têtes Produit et Prix, puis une ligne HTML et Gratuit.",
        """<table>
<thead>
<tr><th>Produit</th><th>Prix</th></tr>
</thead>
<tbody>
<tr><td>HTML</td><td>Gratuit</td></tr>
</tbody>
</table>""",
        "Quel élément représente une cellule d'en-tête ?",
        listOf("th", "td", "tr", "thead"),
        0,
        "th représente une cellule d'en-tête."
    ),

    htmlLesson(
        "html-b-018",
        "Les formulaires HTML",
        "Créer un formulaire simple.",
        "form regroupe des champs permettant à un utilisateur de saisir des informations. L'attribut action indique la destination du traitement et method définit la méthode HTTP utilisée.",
        """<form action="/inscription" method="post">
    <label for="nom">Nom :</label>
    <input id="nom" name="nom">
    <button type="submit">Envoyer</button>
</form>""",
        "form contient le champ et le bouton. label décrit le champ. input permet la saisie. Le traitement nécessite un serveur configuré.",
        "Crée un formulaire avec un champ nom et un bouton Envoyer.",
        """<form action="/inscription" method="post">
<label for="nom">Nom</label>
<input id="nom" name="nom">
<button type="submit">Envoyer</button>
</form>""",
        "Quel élément regroupe les champs d'un formulaire ?",
        listOf("form", "input", "label", "fieldset"),
        0,
        "form regroupe les champs et les contrôles du formulaire."
    ),

    htmlLesson(
        "html-b-019",
        "Les champs de saisie",
        "Utiliser input et ses types.",
        "input permet de saisir une valeur. L'attribut type détermine la nature du champ : text pour du texte, email pour une adresse électronique, number pour un nombre ou password pour un mot de passe.",
        """<input type="text" name="nom">
<input type="email" name="email">
<input type="number" name="age">
<input type="password" name="motdepasse">""",
        "Chaque champ utilise un type adapté à la donnée attendue.",
        "Crée un champ texte pour le nom et un champ email pour l'adresse électronique.",
        """<input type="text" name="nom">
<input type="email" name="email">""",
        "Quel type d'input convient à une adresse électronique ?",
        listOf("email", "text", "password", "date"),
        0,
        "type=\"email\" convient à la saisie d'une adresse électronique."
    ),

    htmlLesson(
        "html-b-020",
        "Associer un label à un champ",
        "Améliorer l'accessibilité des formulaires.",
        "label donne un nom compréhensible à un champ. Son attribut for doit correspondre à l'id du champ. Un clic sur le label peut alors activer le contrôle associé.",
        """<label for="email">Adresse email</label>
<input type="email" id="email" name="email">""",
        "for=\"email\" correspond à id=\"email\". Cette association améliore l'utilisation du formulaire.",
        "Associe le label Téléphone à un champ portant l'id telephone.",
        """<label for="telephone">Téléphone</label>
<input type="tel" id="telephone" name="telephone">""",
        "À quel attribut de input la valeur de for doit-elle correspondre ?",
        listOf("id", "class", "name", "type"),
        0,
        "for doit correspondre à l'id du champ."
    ),

    htmlLesson(
        "html-b-021",
        "Les zones de texte",
        "Créer une zone de saisie multiligne.",
        "textarea permet à l'utilisateur de saisir plusieurs lignes de texte. rows indique le nombre de lignes visibles et cols donne une indication de largeur.",
        """<label for="message">Message</label>
<textarea id="message" name="message" rows="5" cols="30"></textarea>""",
        "textarea est adapté aux commentaires, descriptions et messages plus longs qu'un simple champ texte.",
        "Crée une zone de texte pour un commentaire avec cinq lignes visibles.",
        """<label for="commentaire">Commentaire</label>
<textarea id="commentaire" name="commentaire" rows="5"></textarea>""",
        "Quel élément permet la saisie de plusieurs lignes ?",
        listOf("textarea", "input", "textline", "multitext"),
        0,
        "textarea permet la saisie de texte sur plusieurs lignes."
    ),

    htmlLesson(
        "html-b-022",
        "Les boutons HTML",
        "Créer des boutons adaptés aux formulaires.",
        "button crée un bouton interactif. Dans un formulaire, type=\"submit\" soumet le formulaire, type=\"reset\" réinitialise les champs et type=\"button\" crée un bouton sans action de soumission automatique.",
        """<button type="submit">Envoyer</button>
<button type="reset">Effacer</button>
<button type="button">Action</button>""",
        "Le type détermine le comportement du bouton. Il faut choisir explicitement le type pour éviter les comportements inattendus.",
        "Crée un bouton Envoyer qui soumet un formulaire.",
        """<form>
<button type="submit">Envoyer</button>
</form>""",
        "Quel type de bouton soumet un formulaire ?",
        listOf("submit", "reset", "button", "send"),
        0,
        "submit déclenche la soumission du formulaire."
    ),

    htmlLesson(
        "html-b-023",
        "Les cases à cocher",
        "Utiliser checkbox pour sélectionner plusieurs choix.",
        "input type=\"checkbox\" permet de sélectionner ou désélectionner une option. Plusieurs cases peuvent être cochées simultanément.",
        """<label>
<input type="checkbox" name="langage" value="html">
HTML
</label>
<label>
<input type="checkbox" name="langage" value="css">
CSS
</label>""",
        "Chaque case possède une valeur. Plusieurs cases peuvent être sélectionnées en même temps.",
        "Crée deux cases à cocher pour Python et JavaScript.",
        """<label><input type="checkbox" name="langage" value="python"> Python</label>
<label><input type="checkbox" name="langage" value="javascript"> JavaScript</label>""",
        "Quel type d'input permet plusieurs sélections indépendantes ?",
        listOf("checkbox", "radio", "email", "submit"),
        0,
        "checkbox permet de sélectionner plusieurs options indépendantes."
    ),

    htmlLesson(
        "html-b-024",
        "Les boutons radio",
        "Proposer un choix unique dans un groupe.",
        "input type=\"radio\" permet de choisir une seule option dans un groupe. Les boutons doivent partager le même attribut name pour former ce groupe.",
        """<label>
<input type="radio" name="niveau" value="debutant">
Débutant
</label>
<label>
<input type="radio" name="niveau" value="expert">
Expert
</label>""",
        "Les deux champs partagent name=\"niveau\". Le navigateur permet donc de sélectionner une seule option dans ce groupe.",
        "Crée deux boutons radio de même nom pour les choix Débutant et Avancé.",
        """<label><input type="radio" name="niveau" value="debutant"> Débutant</label>
<label><input type="radio" name="niveau" value="avance"> Avancé</label>""",
        "Quel attribut doit être identique pour grouper les boutons radio ?",
        listOf("name", "id", "class", "value"),
        0,
        "Les boutons radio d'un même groupe partagent le même name."
    ),

    htmlLesson(
        "html-b-025",
        "Créer une liste déroulante",
        "Utiliser select et option.",
        "select crée une liste déroulante. Chaque option est définie avec option. L'attribut value fournit la valeur envoyée lors de la soumission du formulaire.",
        """<label for="pays">Pays</label>
<select id="pays" name="pays">
    <option value="zm">Zambie</option>
    <option value="cd">RDC</option>
    <option value="fr">France</option>
</select>""",
        "select contient les choix. Chaque option représente une possibilité. La valeur sélectionnée peut être envoyée avec le formulaire.",
        "Crée une liste déroulante de langages avec Python, Java et Kotlin.",
        """<label for="langage">Langage</label>
<select id="langage" name="langage">
<option value="python">Python</option>
<option value="java">Java</option>
<option value="kotlin">Kotlin</option>
</select>""",
        "Quel élément crée une liste déroulante ?",
        listOf("select", "option", "dropdown", "input"),
        0,
        "select crée la liste déroulante et option définit ses choix."
    )
)
