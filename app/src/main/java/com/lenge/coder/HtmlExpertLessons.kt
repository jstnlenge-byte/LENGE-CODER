package com.lenge.coder

private fun htmlExpertItem(
    id: String,
    title: String,
    objective: String,
    explanation: String,
    code: String,
    exercise: String,
    correction: String,
    question: String,
    answers: List<String>,
    correct: Int,
    quizExplanation: String
): LearningLesson = htmlLesson(
    id, title, objective, explanation, code,
    "Étudie le code ligne par ligne. Repère les éléments HTML utilisés, leur rôle et leurs relations dans le document.",
    exercise, correction, question, answers, correct, quizExplanation
)

fun htmlExpertLessons(): List<LearningLesson> = listOf(

    // 001–010 : normes et structure avancée
    htmlExpertItem("html-e-001", "Comprendre le HTML Living Standard", "Comprendre l'évolution continue du standard HTML.", "Le HTML Living Standard décrit les règles actuelles du langage. Il évolue avec les navigateurs et les besoins du Web.", """<!doctype html>
<html lang="fr">
<head><meta charset="UTF-8"><title>Standard</title></head>
<body><main><h1>Document moderne</h1></main></body>
</html>""", "Crée une page HTML5 valide avec une langue et un titre.", "Déclare <!doctype html>, définis lang=\"fr\", ajoute charset UTF-8 et un titre descriptif.", "Quel document définit les règles actuelles du HTML ?", listOf("HTML Living Standard", "CSS Grid", "ECMAScript uniquement"), 0, "Le Living Standard décrit le comportement attendu du HTML."),

    htmlExpertItem("html-e-002", "Catégories de contenu HTML", "Identifier les catégories de contenu.", "Les éléments HTML appartiennent à des catégories comme flow content, phrasing content, metadata content et interactive content. Ces catégories déterminent les contextes autorisés.", """<main>
  <p>Texte <strong>important</strong></p>
  <button type="button">Valider</button>
</main>""", "Identifie les catégories de main, p, strong et button.", "main et p sont du flow content ; strong est aussi du phrasing content ; button est interactif.", "À quelle catégorie appartient principalement un paragraphe ?", listOf("Flow content", "Metadata content", "Embedded content uniquement"), 0, "Un paragraphe appartient au flow content et au phrasing content."),

    htmlExpertItem("html-e-003", "Flow et phrasing content", "Distinguer contenu de flux et contenu textuel.", "Le flow content représente la majorité du contenu du body. Le phrasing content décrit le texte et les éléments intégrés à une phrase.", """<article>
  <p>Apprends <em>progressivement</em> le HTML.</p>
</article>""", "Ajoute un paragraphe avec un mot mis en évidence.", "Utilise p pour le paragraphe et em pour l'emphase du mot.", "Quel élément est typiquement du phrasing content ?", listOf("em", "main", "article"), 0, "em sert à marquer une emphase dans le texte."),

    htmlExpertItem("html-e-004", "Éléments transparents", "Comprendre les modèles de contenu transparents.", "Certains éléments, comme a, acceptent un contenu dépendant du contexte où ils sont placés. Ce modèle est appelé transparent content model.", """<p>Consulte <a href="/guide"><strong>notre guide</strong></a>.</p>""", "Crée un lien dans un paragraphe qui contient un élément strong.", "Place strong à l'intérieur de a, lui-même placé dans p.", "Que signifie le modèle de contenu transparent ?", listOf("Le contenu autorisé dépend du contexte parent", "L'élément est invisible", "L'élément ne possède aucun contenu"), 0, "Le contexte du parent détermine le contenu accepté."),

    htmlExpertItem("html-e-005", "Éléments vides et balises fermantes", "Maîtriser les éléments void.", "Les éléments void n'ont pas de contenu ni de balise fermante en HTML, par exemple img, input, br, meta et link.", """<img src="logo.png" alt="Logo">
<input type="email" name="email">
<br>""", "Ajoute une image et un champ email sans fausse balise fermante.", "Écris img et input sans balise de fermeture.", "Lequel est un élément void ?", listOf("img", "section", "textarea"), 0, "img est un élément void."),

    htmlExpertItem("html-e-006", "Balises facultatives", "Comprendre les balises dont la fermeture peut être omise.", "Certaines balises ont des règles de fermeture facultative, mais les écrire explicitement améliore souvent la lisibilité et la maintenance.", """<ul>
  <li>HTML
  <li>CSS
</ul>""", "Réécris cet exemple avec des fermetures explicites.", "Ferme chaque li avec </li> pour rendre la structure claire.", "Pourquoi préférer des fermetures explicites ?", listOf("Pour faciliter la lecture et la maintenance", "Pour accélérer toujours le réseau", "Pour supprimer le DOM"), 0, "Une structure explicite est plus facile à relire."),

    htmlExpertItem("html-e-007", "Encodage et caractères Unicode", "Éviter les erreurs d'encodage.", "UTF-8 permet de représenter les caractères de nombreuses langues. La déclaration charset doit apparaître tôt dans head.", """<head>
  <meta charset="UTF-8">
  <title>Éducation numérique</title>
</head>""", "Prépare une page qui affiche correctement les accents français.", "Place meta charset UTF-8 au début de head.", "Quel encodage est recommandé pour les pages Web modernes ?", listOf("UTF-8", "ASCII seulement", "Binaire brut"), 0, "UTF-8 couvre les caractères de nombreuses langues."),

    htmlExpertItem("html-e-008", "Langue principale et sous-langues", "Déclarer correctement les langues.", "L'attribut lang aide les lecteurs d'écran, les moteurs de recherche et les outils de traduction à interpréter le texte.", """<html lang="fr">
<body>
  <p>Bonjour</p>
  <p lang="en">Welcome</p>
</body>
</html>""", "Crée une page française avec une phrase en anglais.", "Déclare lang=\"fr\" sur html et lang=\"en\" sur la phrase anglaise.", "Où déclare-t-on généralement la langue principale ?", listOf("Sur l'élément html", "Sur chaque image uniquement", "Dans le nom du fichier"), 0, "L'attribut lang de html définit la langue principale."),

    htmlExpertItem("html-e-009", "DOM et arbre du document", "Comprendre la représentation arborescente du HTML.", "Le navigateur transforme le balisage en arbre DOM. Les relations parent, enfant et frère permettent aux scripts et aux styles de cibler les éléments.", """<main>
  <h1>Titre</h1>
  <p>Introduction</p>
</main>""", "Dessine l'arbre DOM de cet exemple.", "main est parent de h1 et p ; h1 et p sont frères.", "Dans cet exemple, quel élément est le parent de h1 ?", listOf("main", "p", "html uniquement"), 0, "main contient directement h1 et p."),

    htmlExpertItem("html-e-010", "Réparation du HTML par le navigateur", "Comprendre la récupération des erreurs de balisage.", "Les navigateurs tentent de construire un DOM même si le HTML contient des erreurs. Cette récupération ne remplace pas la validation du document.", """<p>Texte
<div>Bloc</div>
</p>""", "Corrige la structure pour éviter un bloc div imbriqué dans un paragraphe.", "Ferme p avant div, car p ne peut pas contenir un élément de flux comme div.", "La récupération du navigateur garantit-elle un HTML conforme ?", listOf("Non", "Oui, toujours", "Elle supprime toutes les erreurs"), 0, "Un rendu possible ne signifie pas que le document est conforme."),

    // 011–020 : formulaires experts
    htmlExpertItem("html-e-011", "Constraint Validation API", "Comprendre la validation native des formulaires.", "HTML fournit une API de validation avec checkValidity, reportValidity et setCustomValidity. Elle complète les attributs required, min et pattern.", """<input id="age" type="number" min="18" required>
<script>
const age = document.querySelector("#age");
console.log(age.checkValidity());
</script>""", "Ajoute une validation qui exige un âge minimum de 18 ans.", "Utilise type number, min=\"18\" et required.", "Quelle méthode vérifie la validité sans afficher automatiquement le message ?", listOf("checkValidity()", "focus()", "append()"), 0, "checkValidity retourne un booléen indiquant la validité."),

    htmlExpertItem("html-e-012", "Messages de validation personnalisés", "Personnaliser les erreurs de formulaire.", "setCustomValidity définit un message d'erreur personnalisé. Une chaîne vide réinitialise l'erreur personnalisée.", """<input id="code" required>
<script>
const field = document.querySelector("#code");
field.setCustomValidity("Ce champ est obligatoire.");
</script>""", "Crée un champ qui affiche un message personnalisé lorsqu'il est invalide.", "Appelle setCustomValidity avec le message puis réinitialise-le quand la valeur devient valide.", "Comment effacer une erreur personnalisée ?", listOf("setCustomValidity(\"\")", "remove()", "resetValidity()"), 0, "Une chaîne vide efface le message personnalisé."),

    htmlExpertItem("html-e-013", "Attribut autocomplete avancé", "Utiliser les jetons autocomplete.", "autocomplete accepte des valeurs normalisées comme name, email, street-address, postal-code et current-password. Ces indications améliorent le remplissage automatique.", """<form>
  <input name="name" autocomplete="name">
  <input name="email" type="email" autocomplete="email">
</form>""", "Ajoute les champs nom, email et téléphone avec les bons jetons.", "Utilise name, email et tel comme valeurs autocomplete.", "Quel jeton correspond à une adresse électronique ?", listOf("email", "mailbox-id", "electronic-address-only"), 0, "email est le jeton standard."),

    htmlExpertItem("html-e-014", "Formulaires et méthode POST", "Choisir la méthode d'envoi appropriée.", "GET place les données dans l'URL et convient souvent à une recherche. POST envoie les données dans le corps de la requête et convient à de nombreuses soumissions.", """<form action="/inscription" method="post">
  <input name="email" type="email" required>
  <button type="submit">Créer un compte</button>
</form>""", "Crée un formulaire d'inscription envoyé en POST.", "Définis method=\"post\" et une action correspondant à la route du serveur.", "Quelle méthode envoie les données dans le corps de la requête ?", listOf("POST", "GET", "HEAD"), 0, "POST transmet les données dans le corps de la requête."),

    htmlExpertItem("html-e-015", "Encodage multipart des formulaires", "Envoyer des fichiers avec un formulaire.", "Pour envoyer un fichier, un formulaire utilise généralement method POST et enctype multipart/form-data.", """<form action="/upload" method="post" enctype="multipart/form-data">
  <input type="file" name="document">
  <button>Envoyer</button>
</form>""", "Construis un formulaire d'envoi de fichier PDF.", "Utilise input type file et enctype multipart/form-data.", "Quel enctype permet l'envoi de fichiers ?", listOf("multipart/form-data", "text/plain seulement", "application/json"), 0, "multipart/form-data encode les fichiers et les champs."),

    htmlExpertItem("html-e-016", "FormData et soumission", "Comprendre les données collectées dans un formulaire.", "L'événement formdata et l'objet FormData permettent de lire et compléter les données construites à partir des champs du formulaire.", """<form id="f">
  <input name="email" value="a@example.com">
</form>
<script>
const data = new FormData(document.querySelector("#f"));
console.log(data.get("email"));
</script>""", "Récupère la valeur du champ email avec FormData.", "Crée FormData à partir du formulaire puis appelle get(\"email\").", "Quelle méthode lit un champ dans FormData ?", listOf("get()", "query()", "selectValue()"), 0, "get retourne la valeur associée au nom demandé."),

    htmlExpertItem("html-e-017", "Boutons submit et formnovalidate", "Contrôler la validation selon le bouton utilisé.", "L'attribut formnovalidate sur un bouton submit permet d'ignorer la validation native pour cette soumission particulière.", """<form>
  <input type="email" required>
  <button type="submit">Envoyer</button>
  <button type="submit" formnovalidate>Enregistrer brouillon</button>
</form>""", "Ajoute un bouton de brouillon qui ne déclenche pas la validation native.", "Place formnovalidate sur le bouton de brouillon uniquement.", "Quel attribut désactive la validation pour un bouton de soumission ?", listOf("formnovalidate", "novalidate-button", "skip-check"), 0, "formnovalidate s'applique au bouton submit concerné."),

    htmlExpertItem("html-e-018", "Attributs form et association externe", "Associer un contrôle à un formulaire distant dans le DOM.", "L'attribut form permet à certains contrôles de référencer un formulaire par son id même s'ils ne sont pas imbriqués dans celui-ci.", """<form id="commande">
  <input name="article">
</form>
<button type="submit" form="commande">Valider</button>""", "Place un bouton de soumission à l'extérieur du formulaire.", "Donne un id au formulaire et référence cet id avec l'attribut form.", "Quel attribut associe le bouton au formulaire ?", listOf("form", "for", "target"), 0, "form référence l'identifiant du formulaire."),

    htmlExpertItem("html-e-019", "Champs désactivés et readonly", "Distinguer disabled et readonly.", "Un champ disabled n'est généralement ni modifiable ni envoyé avec le formulaire. Un champ readonly ne peut pas être modifié par l'utilisateur, mais sa valeur est soumise.", """<input name="reference" value="CMD-42" readonly>
<input name="option" value="A" disabled>""", "Crée une référence non modifiable qui doit être envoyée au serveur.", "Utilise readonly pour la référence, pas disabled.", "Quelle propriété permet encore l'envoi de la valeur ?", listOf("readonly", "disabled", "hidden uniquement"), 0, "readonly conserve la participation à la soumission."),

    htmlExpertItem("html-e-020", "Sécurité des données de formulaire", "Ne pas confondre validation HTML et sécurité serveur.", "Les contraintes HTML améliorent l'expérience mais peuvent être contournées. Le serveur doit toujours vérifier, normaliser et autoriser les données reçues.", """<form method="post" action="/profile">
  <input name="age" type="number" min="18" required>
  <button>Envoyer</button>
</form>""", "Explique quelles vérifications le serveur doit refaire.", "Vérifie côté serveur le type, les limites, les autorisations et les règles métier.", "La validation HTML suffit-elle à sécuriser une application ?", listOf("Non, le serveur doit valider aussi", "Oui, toujours", "Oui si le champ est required"), 0, "Le client peut être manipulé ; le serveur reste responsable."),

    // 021–030 : accessibilité
    htmlExpertItem("html-e-021", "Nom accessible d'un contrôle", "Fournir un nom compréhensible aux technologies d'assistance.", "Un champ doit posséder un nom accessible. La méthode la plus robuste est souvent un label associé avec for et id.", """<label for="phone">Téléphone</label>
<input id="phone" name="phone" type="tel">""", "Ajoute un label associé à un champ téléphone.", "L'id du champ doit correspondre à la valeur for du label.", "Quel attribut associe label et input ?", listOf("for avec id", "href avec name", "src avec alt"), 0, "for référence l'id du contrôle."),

    htmlExpertItem("html-e-022", "ARIA name role value", "Comprendre les informations exposées aux technologies d'assistance.", "Les technologies d'assistance s'appuient notamment sur le nom, le rôle et la valeur d'un contrôle. Le HTML natif fournit souvent ces informations automatiquement.", """<button type="button">Ouvrir le menu</button>""", "Remplace un faux bouton construit avec div par un bouton natif.", "Utilise button, qui fournit déjà le rôle et le comportement clavier.", "Pourquoi préférer un bouton natif ?", listOf("Il fournit un rôle et un comportement accessibles", "Il est toujours plus coloré", "Il supprime le besoin de texte"), 0, "Le HTML natif fournit des comportements intégrés."),

    htmlExpertItem("html-e-023", "aria-label et aria-labelledby", "Nommer un élément lorsque le texte visible ne suffit pas.", "aria-label fournit un nom accessible. aria-labelledby référence un ou plusieurs éléments qui contiennent le nom.", """<h2 id="search-title">Recherche</h2>
<form aria-labelledby="search-title">
  <input type="search" aria-label="Mots recherchés">
</form>""", "Nomme un formulaire en référençant son titre.", "Ajoute un id au titre et aria-labelledby sur le formulaire.", "Quel attribut référence un autre élément pour le nom accessible ?", listOf("aria-labelledby", "aria-hidden", "aria-live"), 0, "aria-labelledby utilise les contenus des éléments référencés."),

    htmlExpertItem("html-e-024", "aria-hidden et contenu décoratif", "Masquer du contenu non pertinent aux lecteurs d'écran.", "aria-hidden=\"true\" retire un élément de l'arbre d'accessibilité sans nécessairement le masquer visuellement. Ne l'utilise pas sur un contrôle qui doit rester accessible.", """<button type="button">
  <span aria-hidden="true">★</span>
  Ajouter aux favoris
</button>""", "Ajoute une étoile décorative à un bouton sans répéter son nom accessible.", "Masque uniquement le symbole décoratif avec aria-hidden=\"true\".", "aria-hidden masque-t-il forcément visuellement l'élément ?", listOf("Non", "Oui", "Il supprime toujours l'élément du DOM"), 0, "Il agit sur l'arbre d'accessibilité, pas directement sur l'affichage."),

    htmlExpertItem("html-e-025", "Attribut inert", "Désactiver temporairement une zone d'interface.", "L'attribut inert rend une sous-arborescence non interactive et l'exclut de l'ordre de navigation et de l'arbre d'accessibilité.", """<main inert>
  <button>Action indisponible</button>
</main>""", "Explique comment inert peut être utilisé pendant l'ouverture d'une boîte de dialogue.", "Applique inert à la zone arrière-plan pendant que la boîte de dialogue est active.", "Quel est l'effet principal de inert ?", listOf("Désactiver l'interaction dans une sous-arborescence", "Changer la langue", "Compresser les images"), 0, "inert neutralise l'interaction avec la zone concernée."),

    htmlExpertItem("html-e-026", "Gestion du focus dans une interface", "Préserver une navigation clavier cohérente.", "Le focus indique l'élément qui reçoit les interactions clavier. Lorsqu'une interface change, il faut guider le focus de manière prévisible.", """<button id="open">Ouvrir</button>
<section id="panel" hidden>
  <button>Fermer</button>
</section>""", "Décris le déplacement du focus à l'ouverture et à la fermeture d'un panneau.", "À l'ouverture, place le focus dans le panneau ; à la fermeture, rends le focus au bouton d'ouverture.", "Où le focus doit-il revenir après la fermeture ?", listOf("Au contrôle qui a ouvert le panneau", "Au hasard", "Toujours à la barre d'adresse"), 0, "Le retour du focus maintient une navigation cohérente."),

    htmlExpertItem("html-e-027", "Dialog natif", "Créer une boîte de dialogue HTML.", "L'élément dialog fournit une boîte de dialogue native. showModal ouvre une fenêtre modale et close la ferme.", """<dialog id="confirm">
  <p>Confirmer l'action ?</p>
  <button onclick="document.querySelector('#confirm').close()">Fermer</button>
</dialog>""", "Ajoute un bouton qui ouvre cette boîte de dialogue avec showModal().", "Sélectionne dialog et appelle showModal() depuis le bouton d'ouverture.", "Quelle méthode ouvre une boîte de dialogue modale ?", listOf("showModal()", "openModal()", "displayDialog()"), 0, "showModal ouvre dialog en mode modal."),

    htmlExpertItem("html-e-028", "Régions live ARIA", "Annoncer les changements dynamiques.", "aria-live permet d'indiquer qu'une région change et que ses mises à jour peuvent être annoncées par les technologies d'assistance.", """<p id="status" aria-live="polite">Prêt</p>""", "Crée une zone de statut pour annoncer la fin d'un téléchargement.", "Utilise aria-live=\"polite\" pour une annonce non urgente.", "Quelle valeur est adaptée à une annonce non urgente ?", listOf("polite", "hidden", "disabled"), 0, "polite laisse généralement finir l'annonce en cours."),

    htmlExpertItem("html-e-029", "Tableaux accessibles complexes", "Structurer les tableaux avec des en-têtes.", "Les tableaux de données doivent associer les cellules à leurs en-têtes. scope, th, caption et parfois headers/id rendent ces relations explicites.", """<table>
  <caption>Résultats</caption>
  <tr><th scope="col">Nom</th><th scope="col">Score</th></tr>
  <tr><th scope="row">Amina</th><td>95</td></tr>
</table>""", "Ajoute un titre et des en-têtes de colonnes et de lignes.", "Utilise caption, th scope=\"col\" et th scope=\"row\".", "Quel attribut indique un en-tête de ligne ?", listOf("scope=\"row\"", "scope=\"column\"", "role=\"line\""), 0, "scope row identifie un en-tête de ligne."),

    htmlExpertItem("html-e-030", "Accessibilité des images complexes", "Décrire les graphiques et images informatives.", "Une image informative nécessite un texte alternatif qui transmet son information. Pour un graphique complexe, une description détaillée associée peut être nécessaire.", """<figure>
  <img src="ventes.png" alt="Les ventes augmentent chaque trimestre.">
  <figcaption>Évolution des ventes sur quatre trimestres.</figcaption>
</figure>""", "Ajoute une légende et un texte alternatif utile à un graphique.", "Décris la tendance essentielle dans alt et complète avec figcaption.", "Quel attribut fournit le texte alternatif d'une image ?", listOf("alt", "title uniquement", "caption"), 0, "alt transmet l'information essentielle de l'image."),

    // 031–040 : médias et ressources
    htmlExpertItem("html-e-031", "Art direction avec picture", "Adapter une image à la composition de l'écran.", "picture permet de proposer plusieurs sources selon des conditions media ou des formats. img reste l'élément de repli.", """<picture>
  <source media="(max-width: 600px)" srcset="mobile.jpg">
  <img src="desktop.jpg" alt="Paysage">
</picture>""", "Prévois une image mobile et une image ordinateur.", "Ajoute source avec media puis img comme solution de repli.", "Quel élément fournit l'image de repli ?", listOf("img", "source", "picture uniquement"), 0, "img est l'élément image final."),

    htmlExpertItem("html-e-032", "srcset et descripteurs de largeur", "Fournir plusieurs tailles d'image.", "srcset peut proposer des fichiers avec des descripteurs de largeur en w. L'attribut sizes indique la largeur prévue dans la mise en page.", """<img src="small.jpg"
 srcset="small.jpg 480w, large.jpg 1200w"
 sizes="(max-width: 600px) 100vw, 600px"
 alt="Montagne">""", "Ajoute deux tailles d'une image et une règle sizes.", "Déclare les largeurs en w et adapte sizes à la mise en page.", "Que signifie le descripteur 1200w ?", listOf("La largeur intrinsèque annoncée est de 1200 pixels", "La hauteur vaut 1200 pixels", "Le fichier pèse 1200 octets"), 0, "w décrit la largeur intrinsèque de la ressource en pixels."),

    htmlExpertItem("html-e-033", "Chargement différé des images", "Réduire les téléchargements inutiles.", "loading=\"lazy\" permet de différer le chargement de certaines images hors écran. Évite de retarder l'image principale visible immédiatement.", """<img src="article-5.jpg" alt="Illustration" loading="lazy">""", "Active le chargement différé sur les images d'une longue page.", "Ajoute loading=\"lazy\" aux images secondaires.", "Quel attribut active le chargement différé natif ?", listOf("loading=\"lazy\"", "defer-image", "async=\"lazy\""), 0, "loading lazy indique au navigateur de différer le chargement."),

    htmlExpertItem("html-e-034", "Décodage des images", "Comprendre l'indication decoding.", "decoding peut indiquer au navigateur comment planifier le décodage d'une image. async peut éviter de bloquer le rendu sur le décodage.", """<img src="gallery.jpg" alt="Galerie" decoding="async">""", "Ajoute une image secondaire avec une indication de décodage asynchrone.", "Utilise decoding=\"async\" sur l'image concernée.", "Quelle valeur indique un décodage asynchrone ?", listOf("async", "lazy", "defer"), 0, "async est une valeur de decoding."),

    htmlExpertItem("html-e-035", "Priorité de chargement des images", "Comprendre fetchpriority.", "fetchpriority est une indication de priorité relative pour certaines ressources. Elle doit être utilisée avec mesure, pas sur toutes les images.", """<img src="hero.jpg" alt="Accueil" fetchpriority="high">""", "Indique une priorité élevée à l'image principale de la page.", "Utilise fetchpriority=\"high\" uniquement pour une ressource vraiment prioritaire.", "Quelle valeur indique une priorité élevée ?", listOf("high", "urgent-now", "first"), 0, "high est une valeur reconnue de fetchpriority."),

    htmlExpertItem("html-e-036", "Préchargement des ressources", "Découvrir link rel preload.", "preload demande au navigateur de récupérer tôt une ressource essentielle au rendu. Il faut préciser son type lorsque nécessaire.", """<link rel="preload" href="/fonts/site.woff2" as="font" type="font/woff2" crossorigin>""", "Précharge une police WOFF2 utilisée dès le début de la page.", "Utilise rel preload, as font et crossorigin pour la police.", "Quel attribut précise le type de ressource à précharger ?", listOf("as", "role", "media"), 0, "as indique la destination de la ressource."),

    htmlExpertItem("html-e-037", "Préconnexion aux domaines externes", "Réduire le coût de connexion à une origine.", "rel preconnect permet de commencer plus tôt la connexion à une origine externe importante. Limite les préconnexions aux domaines réellement utilisés.", """<link rel="preconnect" href="https://cdn.example.com" crossorigin>""", "Ajoute une préconnexion vers un CDN utilisé par le site.", "Place le lien dans head et indique l'origine exacte.", "Quel rel établit une préconnexion ?", listOf("preconnect", "prefetch-html", "connect-now"), 0, "preconnect prépare la connexion à une origine."),

    htmlExpertItem("html-e-038", "Pistes de sous-titres WebVTT", "Ajouter des sous-titres à une vidéo.", "track permet d'associer des pistes de sous-titres ou d'autres données temporelles à un média.", """<video controls>
  <source src="cours.mp4" type="video/mp4">
  <track kind="captions" src="fr.vtt" srclang="fr" label="Français" default>
</video>""", "Ajoute une piste de sous-titres français à une vidéo.", "Utilise track kind captions avec src et srclang.", "Quel élément ajoute une piste de sous-titres ?", listOf("track", "caption", "subtitle"), 0, "track associe une piste textuelle au média."),

    htmlExpertItem("html-e-039", "Sécurité des iframes", "Isoler un contenu intégré.", "sandbox limite les capacités d'une iframe. N'accorde que les permissions nécessaires et vérifie les risques avant d'ajouter des exceptions.", """<iframe src="contenu.html" sandbox title="Contenu intégré"></iframe>""", "Intègre une page externe avec une politique sandbox restrictive.", "Ajoute sandbox sans permissions supplémentaires par défaut.", "Quel attribut limite les capacités d'une iframe ?", listOf("sandbox", "allow-all", "secure-frame"), 0, "sandbox applique des restrictions au document intégré."),

    htmlExpertItem("html-e-040", "Referrer policy", "Contrôler les informations de provenance transmises.", "referrerpolicy permet de limiter les informations d'URL envoyées comme référent lors du chargement d'une ressource.", """<img src="https://cdn.example.com/photo.jpg"
 alt="Photo" referrerpolicy="no-referrer">""", "Empêche l'envoi du référent lors du chargement de cette image.", "Utilise referrerpolicy=\"no-referrer\".", "Quelle valeur empêche l'envoi du référent ?", listOf("no-referrer", "unsafe-url", "origin-when-cross-origin"), 0, "no-referrer n'envoie aucune information de référent."),

    // 041–050 : Web Components
    htmlExpertItem("html-e-041", "Introduction aux Custom Elements", "Comprendre les éléments personnalisés.", "Les Custom Elements permettent de définir des balises réutilisables. Leur nom doit contenir un tiret et être enregistré avec customElements.define.", """<script>
class UserCard extends HTMLElement {}
customElements.define("user-card", UserCard);
</script>
<user-card></user-card>""", "Crée un élément personnalisé nommé user-card.", "Déclare une classe qui étend HTMLElement et enregistre user-card.", "Quel caractère doit apparaître dans le nom d'un Custom Element ?", listOf("Un tiret", "Un espace", "Un point final"), 0, "Le nom d'un élément personnalisé contient un tiret."),

    htmlExpertItem("html-e-042", "Cycle de vie des composants", "Utiliser connectedCallback.", "connectedCallback est appelé lorsque l'élément personnalisé est connecté au document. Il sert notamment à initialiser son comportement.", """<script>
class HelloBox extends HTMLElement {
  connectedCallback() {
    this.textContent = "Bonjour";
  }
}
customElements.define("hello-box", HelloBox);
</script>""", "Affiche un message quand hello-box est ajouté au document.", "Implémente connectedCallback dans la classe.", "Quand connectedCallback est-il appelé ?", listOf("Quand l'élément est connecté au document", "À chaque clic uniquement", "Lors de la compilation CSS"), 0, "Cette méthode intervient lors de la connexion au DOM."),

    htmlExpertItem("html-e-043", "Attributs observés", "Réagir aux changements d'attributs.", "observedAttributes indique les attributs suivis. attributeChangedCallback est appelé lorsque l'un de ces attributs change.", """<script>
class StatusTag extends HTMLElement {
  static get observedAttributes() { return ["status"]; }
  attributeChangedCallback(name, oldValue, newValue) {
    this.textContent = newValue;
  }
}
customElements.define("status-tag", StatusTag);
</script>""", "Surveille l'attribut status d'un élément personnalisé.", "Retourne status dans observedAttributes et traite le changement.", "Quelle méthode reçoit les changements d'attributs observés ?", listOf("attributeChangedCallback", "connectedCallback", "renderCSS"), 0, "attributeChangedCallback reçoit le nom et les valeurs."),

    htmlExpertItem("html-e-044", "Shadow DOM", "Isoler la structure interne d'un composant.", "Shadow DOM crée un arbre DOM encapsulé attaché à un élément hôte. Il aide à isoler les styles et la structure interne.", """<div id="host"></div>
<script>
const host = document.querySelector("#host");
const root = host.attachShadow({mode: "open"});
root.innerHTML = "<strong>Composant</strong>";
</script>""", "Attache un Shadow Root ouvert à un élément hôte.", "Appelle attachShadow avec mode open.", "Quelle méthode crée un Shadow Root ?", listOf("attachShadow()", "createShadow()", "shadowRoot()"), 0, "attachShadow attache l'arbre Shadow DOM."),

    htmlExpertItem("html-e-045", "Slots et contenu projeté", "Insérer du contenu fourni par l'utilisateur du composant.", "slot définit un emplacement dans un Shadow DOM. Le contenu de l'hôte peut être projeté dans cet emplacement.", """<template id="card">
  <article><slot name="title"></slot></article>
</template>
<user-card><h2 slot="title">Profil</h2></user-card>""", "Crée un emplacement nommé title dans un composant.", "Utilise slot name=\"title\" et slot=\"title\" sur le contenu fourni.", "Quel attribut associe un élément à un slot nommé ?", listOf("slot", "part", "exportparts"), 0, "slot choisit l'emplacement nommé."),

    htmlExpertItem("html-e-046", "Événement slotchange", "Détecter les changements de contenu projeté.", "L'événement slotchange est déclenché lorsque les nœuds affectés à un slot changent.", """<slot id="items"></slot>
<script>
document.querySelector("#items")
  .addEventListener("slotchange", () => console.log("Contenu modifié"));
</script>""", "Ajoute un écouteur slotchange sur un slot.", "Enregistre un écouteur d'événement sur l'élément slot.", "Quel événement signale un changement d'affectation à un slot ?", listOf("slotchange", "slotupdate", "shadowchange"), 0, "slotchange signale une modification du contenu affecté."),

    htmlExpertItem("html-e-047", "CSS Shadow Parts", "Exposer certaines parties stylables d'un composant.", "L'attribut part expose un nom de partie interne que l'extérieur peut cibler avec le pseudo-élément ::part.", """<template id="panel">
  <style>button { padding: 1rem; }</style>
  <button part="action">Valider</button>
</template>""", "Expose un bouton interne sous le nom action.", "Ajoute part=\"action\" au bouton puis utilise ::part(action) depuis l'extérieur.", "Quel pseudo-élément cible une partie exposée ?", listOf("::part()", "::slot()", "::shadow()"), 0, "::part cible les parties exposées par un composant."),

    htmlExpertItem("html-e-048", "Declarative Shadow DOM", "Comprendre la déclaration du Shadow DOM dans le HTML.", "Le Declarative Shadow DOM permet de déclarer un arbre shadow avec template shadowrootmode, ce qui peut améliorer le rendu initial et l'intégration serveur.", """<user-card>
  <template shadowrootmode="open">
    <strong>Profil</strong>
  </template>
</user-card>""", "Écris un modèle déclaratif avec un Shadow Root ouvert.", "Place template shadowrootmode=\"open\" dans l'élément hôte.", "Quel attribut active le mode déclaratif ?", listOf("shadowrootmode", "shadowmode", "root-type"), 0, "shadowrootmode définit le mode du Shadow Root."),

    htmlExpertItem("html-e-049", "Composants personnalisés et formulaires", "Découvrir les composants associés aux formulaires.", "Les composants personnalisés associés aux formulaires peuvent participer à la soumission et à la validation grâce à l'API ElementInternals.", """<script>
class RatingInput extends HTMLElement {
  static formAssociated = true;
  constructor() {
    super();
    this.internals = this.attachInternals();
  }
}
</script>""", "Identifie les deux mécanismes nécessaires à l'association formulaire.", "Déclare static formAssociated = true et utilise attachInternals().", "Quelle API donne accès aux capacités internes du formulaire ?", listOf("ElementInternals", "FormShadow", "InputController"), 0, "ElementInternals fournit les capacités de participation au formulaire."),

    htmlExpertItem("html-e-050", "Sémantique des composants Web", "Garder une interface personnalisée accessible.", "Un composant réutilisable doit conserver une sémantique claire, des noms accessibles, une navigation clavier et un comportement prévisible.", """<user-alert role="status" aria-live="polite">
  Enregistrement terminé
</user-alert>""", "Crée un composant d'état qui annonce un message non urgent.", "Utilise une sémantique status ou aria-live polite adaptée au contenu.", "Quel attribut peut annoncer les mises à jour d'un composant ?", listOf("aria-live", "srcset", "download"), 0, "aria-live indique comment annoncer les changements."),

    // 051–060 : métadonnées et données structurées
    htmlExpertItem("html-e-051", "Lien canonical", "Indiquer l'URL de référence d'une page.", "rel canonical signale l'URL préférée d'un contenu lorsque plusieurs URL peuvent afficher la même page.", """<link rel="canonical" href="https://example.com/cours/html">""", "Ajoute une URL canonique absolue dans head.", "Utilise link rel canonical avec l'adresse principale de la page.", "Quel rel indique une URL canonique ?", listOf("canonical", "alternate-only", "primary-url"), 0, "canonical signale la version de référence."),

    htmlExpertItem("html-e-052", "Liens hreflang", "Déclarer des variantes linguistiques.", "alternate avec hreflang peut indiquer les versions linguistiques équivalentes d'une page.", """<link rel="alternate" hreflang="fr" href="https://example.com/fr">
<link rel="alternate" hreflang="en" href="https://example.com/en">""", "Déclare les versions française et anglaise d'une page.", "Ajoute deux liens alternate avec les codes de langue correspondants.", "Quel attribut indique la langue de la variante ?", listOf("hreflang", "langlink", "locale-id"), 0, "hreflang identifie la langue de la ressource liée."),

    htmlExpertItem("html-e-053", "Robots meta", "Donner des indications d'indexation.", "La balise meta robots peut fournir des directives d'indexation comme noindex. Les politiques réelles dépendent aussi des moteurs de recherche.", """<meta name="robots" content="noindex,follow">""", "Empêche l'indexation d'une page tout en autorisant le suivi des liens.", "Utilise content=\"noindex,follow\".", "Quelle directive demande de ne pas indexer la page ?", listOf("noindex", "nofollow-only", "noarchive-only"), 0, "noindex demande de ne pas indexer la page."),

    htmlExpertItem("html-e-054", "Open Graph", "Préparer l'aperçu d'une page partagée.", "Les métadonnées Open Graph décrivent le titre, la description, l'image et l'URL d'une page pour les aperçus sur les plateformes compatibles.", """<meta property="og:title" content="Cours HTML">
<meta property="og:description" content="Apprendre le Web">
<meta property="og:image" content="https://example.com/cover.jpg">""", "Ajoute un titre et une image Open Graph.", "Déclare og:title, og:description et og:image dans head.", "Quel préfixe est utilisé pour les propriétés Open Graph ?", listOf("og:", "social:", "share-"), 0, "Les propriétés Open Graph utilisent le préfixe og:."),

    htmlExpertItem("html-e-055", "Métadonnées pour les réseaux sociaux", "Compléter les métadonnées de partage.", "Certaines plateformes utilisent des métadonnées spécifiques en complément d'Open Graph. Les aperçus doivent rester cohérents avec le contenu réel.", """<meta name="twitter:card" content="summary_large_image">
<meta name="twitter:title" content="Cours HTML">""", "Ajoute le type de carte et le titre pour un aperçu social.", "Utilise twitter:card et twitter:title.", "Quelle valeur crée une carte avec grande image ?", listOf("summary_large_image", "compact_text", "wide_video_only"), 0, "summary_large_image demande une carte avec grande image."),

    htmlExpertItem("html-e-056", "JSON-LD et données structurées", "Ajouter des données structurées à une page.", "JSON-LD permet de décrire des entités avec un script de type application/ld+json. Les données doivent correspondre au contenu visible.", """<script type="application/ld+json">
{
  "@context": "https://schema.org",
  "@type": "Organization",
  "name": "LENGE TECHNOLOGIES"
}
</script>""", "Décris une organisation avec JSON-LD.", "Utilise le contexte schema.org et le type Organization.", "Quel type MIME est utilisé pour JSON-LD ?", listOf("application/ld+json", "text/html", "application/xml"), 0, "application/ld+json est le type standard des blocs JSON-LD."),

    htmlExpertItem("html-e-057", "Données structurées Course", "Décrire un cours en ligne.", "Le type Course de Schema.org peut décrire un cours, son nom et sa description. Les propriétés doivent refléter une information réelle.", """<script type="application/ld+json">
{
  "@context": "https://schema.org",
  "@type": "Course",
  "name": "HTML Expert",
  "description": "Formation avancée HTML"
}
</script>""", "Décris un cours HTML avec son nom et sa description.", "Utilise @type Course et des propriétés cohérentes avec le cours.", "Quel type Schema.org représente un cours ?", listOf("Course", "Vehicle", "Recipe"), 0, "Course est le type prévu pour un cours."),

    htmlExpertItem("html-e-058", "Données structurées Product", "Décrire un produit.", "Product permet de décrire un produit. Les informations de prix, disponibilité et avis doivent être exactes et à jour.", """<script type="application/ld+json">
{
  "@context": "https://schema.org",
  "@type": "Product",
  "name": "Clavier",
  "description": "Clavier mécanique"
}
</script>""", "Crée les données structurées d'un produit sans inventer de prix.", "Utilise le type Product et les propriétés réellement connues.", "Quel type décrit un produit ?", listOf("Product", "Event", "Person"), 0, "Product est le type Schema.org destiné aux produits."),

    htmlExpertItem("html-e-059", "Microdata HTML", "Reconnaître le format Microdata.", "Microdata ajoute des annotations structurées au HTML avec itemscope, itemtype et itemprop. JSON-LD est une autre approche souvent plus facile à maintenir.", """<div itemscope itemtype="https://schema.org/Person">
  <span itemprop="name">Amina</span>
</div>""", "Marque un bloc comme une personne avec un nom.", "Ajoute itemscope, itemtype et itemprop.", "Quel attribut identifie une propriété Microdata ?", listOf("itemprop", "itemscope", "itemtype"), 0, "itemprop nomme une propriété de l'entité."),

    htmlExpertItem("html-e-060", "Métadonnées de confidentialité", "Limiter les fuites d'informations de navigation.", "Les politiques de référent, les permissions et la minimisation des données contribuent à la confidentialité. N'expose pas d'informations sensibles dans les URL.", """<meta name="referrer" content="strict-origin-when-cross-origin">""", "Définis une politique de référent prudente pour le document.", "Utilise une valeur adaptée comme strict-origin-when-cross-origin.", "Pourquoi éviter les données sensibles dans une URL ?", listOf("Elles peuvent apparaître dans l'historique et les journaux", "Les URL ne sont jamais transmises", "Les URL sont toujours chiffrées séparément"), 0, "Les URL peuvent être enregistrées ou transmises comme référent."),

    // 061–070 : sécurité
    htmlExpertItem("html-e-061", "Injection HTML", "Comprendre les risques liés au contenu non fiable.", "Insérer du texte utilisateur comme HTML peut permettre une injection de balisage ou de scripts. Préfère textContent pour afficher du texte brut.", """<div id="message"></div>
<script>
const input = "<img src=x onerror=alert(1)>";
document.querySelector("#message").textContent = input;
</script>""", "Affiche une chaîne fournie par un utilisateur sans l'interpréter comme HTML.", "Utilise textContent au lieu de innerHTML.", "Quelle propriété affiche du texte sans l'interpréter comme balisage ?", listOf("textContent", "innerHTML", "outerHTML"), 0, "textContent insère du texte brut."),

    htmlExpertItem("html-e-062", "Éviter innerHTML non sécurisé", "Identifier les usages dangereux de innerHTML.", "innerHTML analyse une chaîne comme du HTML. Ne lui transmets pas directement des données non fiables sans une stratégie de nettoyage robuste.", """const target = document.querySelector("#result");
target.textContent = userProvidedText;""", "Corrige une interface qui affiche une saisie utilisateur avec innerHTML.", "Remplace innerHTML par textContent lorsque le contenu doit être du texte.", "Pourquoi innerHTML peut-il être dangereux ?", listOf("Il interprète la chaîne comme du HTML", "Il chiffre le contenu", "Il désactive le JavaScript"), 0, "Une chaîne non fiable peut créer des éléments inattendus."),

    htmlExpertItem("html-e-063", "Trusted Types", "Découvrir une protection contre certaines injections DOM.", "Trusted Types est une technologie de navigateur qui peut imposer l'utilisation de valeurs contrôlées pour certains puits sensibles comme innerHTML.", """<meta http-equiv="Content-Security-Policy"
 content="require-trusted-types-for 'script'">""", "Explique le rôle de Trusted Types dans une politique de sécurité.", "Active la directive appropriée après avoir préparé le code pour produire des valeurs fiables.", "Quel risque Trusted Types aide-t-il à réduire ?", listOf("Les injections DOM", "Les erreurs de syntaxe CSS", "La perte de résolution des images"), 0, "Trusted Types aide à contrôler les valeurs utilisées dans des puits sensibles."),

    htmlExpertItem("html-e-064", "Liens target blank sécurisés", "Sécuriser les liens qui ouvrent un nouvel onglet.", "Lorsqu'un lien utilise target blank, rel noopener évite que la page ouverte puisse contrôler la page d'origine via window.opener.", """<a href="https://example.com"
 target="_blank" rel="noopener noreferrer">Visiter</a>""", "Sécurise un lien externe qui s'ouvre dans un nouvel onglet.", "Ajoute rel=\"noopener noreferrer\".", "Quelle valeur empêche l'accès via window.opener ?", listOf("noopener", "nofollow", "external-only"), 0, "noopener coupe la relation window.opener."),

    htmlExpertItem("html-e-065", "Subresource Integrity", "Vérifier l'intégrité d'une ressource externe.", "L'attribut integrity permet au navigateur de vérifier qu'une ressource correspond à un hachage attendu. Le hachage doit être calculé et géré correctement.", """<script src="https://cdn.example.com/lib.js"
 integrity="sha384-VALEUR_DE_HACHAGE"
 crossorigin="anonymous"></script>""", "Ajoute l'attribut integrity à un script CDN en utilisant son vrai hachage.", "Remplace la valeur illustrative par le hachage exact fourni par la source fiable.", "Quel attribut vérifie le hachage d'une ressource ?", listOf("integrity", "checksum-html", "verify-src"), 0, "integrity compare la ressource à un hachage attendu."),

    htmlExpertItem("html-e-066", "Content Security Policy", "Comprendre la politique de sécurité du contenu.", "CSP limite les sources autorisées pour les scripts, styles, images et autres ressources. Une politique stricte réduit la surface d'attaque.", """<meta http-equiv="Content-Security-Policy"
 content="default-src 'self'; img-src 'self' https:">""", "Écris une politique qui limite les ressources par défaut à la même origine.", "Utilise default-src 'self' et ajoute des exceptions nécessaires avec prudence.", "Quelle directive définit la règle générale par défaut ?", listOf("default-src", "base-uri-only", "form-name"), 0, "default-src fournit la politique de repli."),

    htmlExpertItem("html-e-067", "Nonce CSP", "Comprendre les nonces pour les scripts autorisés.", "Un nonce CSP est une valeur aléatoire générée par le serveur pour autoriser certains scripts inline. Il doit être imprévisible et renouvelé selon la politique.", """<script nonce="VALEUR_NONCE_SERVEUR">
  console.log("Script autorisé");
</script>""", "Explique pourquoi un nonce ne doit pas être une valeur fixe publique.", "Le serveur génère une valeur imprévisible et l'utilise dans l'en-tête CSP et le script autorisé.", "Qui doit générer le nonce de sécurité ?", listOf("Le serveur", "Le visiteur au hasard", "Le nom du fichier HTML"), 0, "Le serveur doit produire un nonce imprévisible."),

    htmlExpertItem("html-e-068", "Attribut download", "Comprendre le téléchargement de fichiers.", "download indique qu'une ressource liée doit être téléchargée lorsque les règles du navigateur et de l'origine le permettent.", """<a href="/documents/guide.pdf" download="guide-html.pdf">Télécharger le guide</a>""", "Crée un lien de téléchargement avec un nom de fichier suggéré.", "Utilise download avec un nom clair.", "Quel attribut suggère le téléchargement d'une ressource ?", listOf("download", "save-as", "attachment-name"), 0, "download indique une intention de téléchargement."),

    htmlExpertItem("html-e-069", "Liens externes et relation", "Décrire la relation avec une ressource externe.", "rel peut décrire la relation d'un lien, par exemple external ou nofollow selon le contexte. Ces valeurs ne remplacent pas les protections de sécurité.", """<a href="https://example.org" rel="external">Site partenaire</a>""", "Marque un lien comme externe.", "Ajoute rel=\"external\" au lien concerné.", "Quel attribut décrit la relation du lien ?", listOf("rel", "alt", "scope"), 0, "rel décrit la relation entre la page et la cible."),

    htmlExpertItem("html-e-070", "Sécurité des contenus embarqués", "Évaluer les permissions accordées à un contenu tiers.", "Les contenus intégrés doivent recevoir le minimum de permissions. Vérifie sandbox, allow, origine, politique de référent et nécessité de l'intégration.", """<iframe src="https://video.example/embed/1"
 title="Vidéo" sandbox="allow-scripts" referrerpolicy="no-referrer"></iframe>""", "Propose une intégration tierce avec des permissions minimales.", "N'ajoute que les permissions indispensables et documente leur justification.", "Quel principe guide les permissions d'une iframe ?", listOf("Le moindre privilège", "Tout autoriser", "Désactiver toutes les protections"), 0, "Le moindre privilège limite les capacités accordées."),

    // 071–080 : performance et architecture
    htmlExpertItem("html-e-071", "Critical Rendering Path", "Comprendre le chemin critique du rendu.", "Le navigateur analyse le HTML, construit le DOM et coordonne CSS, scripts et ressources pour afficher la page. Les ressources bloquantes peuvent retarder le rendu.", """<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="/site.css">
</head>""", "Identifie les ressources qui peuvent retarder l'affichage initial.", "Examine les feuilles de style et les scripts bloquants, puis optimise leur chargement.", "Quel arbre le navigateur construit à partir du HTML ?", listOf("DOM", "Binaire CSS", "Table SQL"), 0, "Le DOM représente la structure du document."),

    htmlExpertItem("html-e-072", "Scripts defer", "Charger un script externe sans bloquer l'analyse HTML.", "defer télécharge le script externe pendant l'analyse HTML et l'exécute après l'analyse, en respectant l'ordre des scripts différés.", """<script src="/js/app.js" defer></script>""", "Ajoute un script applicatif qui dépend du DOM initial.", "Utilise defer sur le script externe.", "Quand un script defer est-il exécuté ?", listOf("Après l'analyse du document", "Avant le premier octet HTML", "À chaque redimensionnement"), 0, "defer reporte l'exécution après l'analyse HTML."),

    htmlExpertItem("html-e-073", "Scripts async", "Comprendre le chargement asynchrone.", "async télécharge le script en parallèle et l'exécute dès qu'il est prêt. L'ordre d'exécution n'est pas garanti entre plusieurs scripts async.", """<script src="https://cdn.example.com/analytics.js" async></script>""", "Choisis async pour un script indépendant de l'ordre des autres scripts.", "Utilise async uniquement lorsque l'exécution indépendante est acceptable.", "L'ordre de plusieurs scripts async est-il garanti ?", listOf("Non", "Oui, toujours", "Seulement sur mobile"), 0, "Les scripts async s'exécutent dès qu'ils sont prêts."),

    htmlExpertItem("html-e-074", "Lazy loading des iframes", "Différer le chargement d'un contenu intégré.", "loading lazy sur iframe peut différer le chargement d'un contenu intégré hors écran, ce qui réduit le travail initial.", """<iframe src="https://video.example/embed/42"
 title="Présentation" loading="lazy"></iframe>""", "Diffère le chargement d'une vidéo intégrée située plus bas dans la page.", "Ajoute loading=\"lazy\" et un titre descriptif.", "Quel attribut diffère le chargement d'une iframe ?", listOf("loading=\"lazy\"", "defer-frame", "async-frame"), 0, "loading lazy peut différer le chargement hors écran."),

    htmlExpertItem("html-e-075", "Responsive design avec viewport", "Configurer la zone d'affichage mobile.", "La meta viewport permet au navigateur mobile d'utiliser une largeur de mise en page adaptée à l'écran.", """<meta name="viewport" content="width=device-width, initial-scale=1">""", "Ajoute une configuration viewport moderne.", "Utilise width=device-width et initial-scale=1.", "Quelle valeur adapte la largeur à l'appareil ?", listOf("width=device-width", "width=desktop", "scale=100"), 0, "device-width utilise la largeur de l'écran."),

    htmlExpertItem("html-e-076", "Tailles d'images responsives", "Éviter de télécharger une image disproportionnée.", "srcset et sizes permettent au navigateur de choisir une ressource adaptée à la taille d'affichage et à la densité de l'écran.", """<img src="photo-800.jpg"
 srcset="photo-400.jpg 400w, photo-800.jpg 800w"
 sizes="100vw" alt="Photo">""", "Fournis deux variantes d'une image pour un affichage fluide.", "Déclare les largeurs avec srcset et la taille attendue avec sizes.", "Quel attribut décrit la taille prévue dans la mise en page ?", listOf("sizes", "width-policy", "media-src"), 0, "sizes aide le navigateur à choisir la bonne variante."),

    htmlExpertItem("html-e-077", "Cache et ressources versionnées", "Préparer des ressources faciles à mettre en cache.", "Les URL versionnées ou fingerprintées permettent d'associer un fichier à son contenu et de gérer les mises à jour de cache avec des en-têtes adaptés côté serveur.", """<link rel="stylesheet" href="/assets/app.a83f2.css">""", "Explique pourquoi un nom de fichier avec empreinte facilite le cache.", "Quand le contenu change, le nom change et le navigateur demande la nouvelle ressource.", "Quel est l'avantage d'une URL fingerprintée ?", listOf("Identifier une version précise du fichier", "Rendre le fichier invisible", "Remplacer le serveur"), 0, "L'empreinte permet de distinguer les versions."),

    htmlExpertItem("html-e-078", "Ordre des ressources dans head", "Organiser les métadonnées et ressources critiques.", "L'ordre dans head influence la découverte des ressources. Place tôt l'encodage, les métadonnées essentielles et les liens vers les ressources nécessaires.", """<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Application</title>
  <link rel="stylesheet" href="/app.css">
</head>""", "Organise un head avec encodage, viewport, titre et CSS.", "Place les métadonnées essentielles avant les ressources externes.", "Quel élément déclare le titre du document ?", listOf("title", "header", "caption"), 0, "title définit le titre du document."),

    htmlExpertItem("html-e-079", "Navigation et structure des pages", "Créer une architecture HTML maintenable.", "Une page professionnelle utilise des régions cohérentes : header, nav, main, aside et footer lorsque leur rôle est pertinent.", """<header>En-tête</header>
<nav aria-label="Principale">...</nav>
<main><article>Contenu</article></main>
<footer>Pied de page</footer>""", "Structure une page d'actualités avec les régions sémantiques adaptées.", "Utilise une seule région main principale et des régions clairement nommées.", "Quel élément représente le contenu principal ?", listOf("main", "aside", "footer"), 0, "main contient le contenu principal du document."),

    htmlExpertItem("html-e-080", "Architecture multi-pages", "Créer une navigation cohérente entre plusieurs pages.", "Un site multi-pages doit utiliser des URL stables, des liens explicites, des titres distincts et une navigation cohérente.", """<nav aria-label="Principale">
  <a href="/index.html">Accueil</a>
  <a href="/cours.html">Cours</a>
  <a href="/contact.html">Contact</a>
</nav>""", "Crée une navigation entre trois pages du même site.", "Utilise des liens a avec des destinations valides et des libellés compréhensibles.", "Quel élément crée un lien de navigation ?", listOf("a", "link-button sans href", "span"), 0, "a avec href crée un lien hypertexte."),

    // 081–090 : tests et qualité
    htmlExpertItem("html-e-081", "Validation W3C", "Vérifier la conformité du document.", "Un validateur HTML détecte de nombreuses erreurs de syntaxe et de structure. La validation ne garantit cependant pas à elle seule l'accessibilité ou la qualité du contenu.", """<!doctype html>
<html lang="fr">
<head><meta charset="UTF-8"><title>Test</title></head>
<body><main><h1>Bonjour</h1></main></body>
</html>""", "Prépare une page simple à soumettre à un validateur HTML.", "Vérifie la structure, les attributs et les erreurs signalées.", "Que vérifie principalement un validateur HTML ?", listOf("La conformité du balisage", "La qualité du Wi-Fi", "Le prix du serveur"), 0, "Le validateur contrôle les règles du langage."),

    htmlExpertItem("html-e-082", "Tests d'accessibilité automatisés", "Utiliser des outils de contrôle d'accessibilité.", "Les outils automatisés détectent certaines erreurs, comme des noms manquants ou des contrastes insuffisants. Ils ne remplacent pas les tests humains.", """<button type="button" aria-label="Fermer">
  <span aria-hidden="true">×</span>
</button>""", "Explique pourquoi un outil automatique ne suffit pas.", "Complète les audits automatiques par des tests clavier et lecteur d'écran.", "Les tests automatisés détectent-ils tous les problèmes d'accessibilité ?", listOf("Non", "Oui, absolument tous", "Ils vérifient seulement les couleurs"), 0, "Une partie des problèmes nécessite une vérification humaine."),

    htmlExpertItem("html-e-083", "Audit Lighthouse", "Comprendre les audits de qualité Web.", "Lighthouse fournit des audits de performance, accessibilité, bonnes pratiques et SEO. Les résultats sont des indicateurs à analyser, pas une garantie absolue.", """<img src="hero.jpg" alt="Vue du paysage" width="1200" height="600">""", "Choisis une amélioration HTML qui peut aider l'accessibilité ou les performances.", "Ajoute un alt utile et des dimensions adaptées aux images.", "Quel domaine est évalué par Lighthouse ?", listOf("Performance", "Température du processeur uniquement", "Solde bancaire"), 0, "Lighthouse analyse plusieurs aspects de qualité Web."),

    htmlExpertItem("html-e-084", "Tests clavier", "Vérifier une page sans souris.", "La navigation clavier permet de vérifier l'ordre du focus, l'accès aux contrôles et l'activation des boutons et liens.", """<a href="/cours">Voir les cours</a>
<button type="button">Continuer</button>""", "Teste ces contrôles avec Tab, Maj+Tab, Entrée et Espace.", "Vérifie que le focus est visible et que chaque action fonctionne au clavier.", "Quelle touche permet généralement de parcourir les contrôles ?", listOf("Tab", "Échap uniquement", "Verr Maj"), 0, "Tab déplace généralement le focus vers le contrôle suivant."),

    htmlExpertItem("html-e-085", "Tests avec lecteur d'écran", "Vérifier les informations annoncées.", "Un lecteur d'écran interprète les noms, rôles, états et relations accessibles. Les tests doivent inclure des parcours réalistes.", """<nav aria-label="Navigation principale">
  <a href="/">Accueil</a>
  <a href="/help">Aide</a>
</nav>""", "Prépare un menu avec un nom de navigation explicite.", "Ajoute aria-label au nav et des textes de liens compréhensibles.", "Quel attribut nomme cette région nav ?", listOf("aria-label", "placeholder", "download"), 0, "aria-label fournit un nom accessible à la région."),

    htmlExpertItem("html-e-086", "Tests sur mobile", "Vérifier les interactions tactiles et la mise en page.", "Les tests mobiles contrôlent le viewport, les formulaires, les zones tactiles, le zoom et le comportement du contenu sur petit écran.", """<meta name="viewport" content="width=device-width, initial-scale=1">
<button type="button">Continuer</button>""", "Prépare une page mobile et vérifie qu'elle reste utilisable avec le zoom.", "Ne bloque pas le zoom et vérifie les contrôles sur petit écran.", "Pourquoi ne faut-il pas empêcher le zoom utilisateur ?", listOf("Pour préserver l'accessibilité", "Pour augmenter la taille du fichier", "Pour désactiver les lecteurs d'écran"), 0, "Le zoom aide les personnes qui ont besoin d'agrandir le contenu."),

    htmlExpertItem("html-e-087", "Compatibilité navigateurs", "Concevoir un HTML robuste entre navigateurs.", "Le HTML standard favorise l'interopérabilité. Teste les fonctions modernes et prévois un comportement de repli lorsque nécessaire.", """<video controls>
  <source src="video.mp4" type="video/mp4">
  Votre navigateur ne prend pas en charge la vidéo.
</video>""", "Ajoute un texte de repli à un média.", "Place un texte compréhensible dans video après les éléments source.", "Où placer le contenu de repli d'une vidéo ?", listOf("À l'intérieur de video", "Dans title uniquement", "Dans le nom du fichier"), 0, "Le contenu enfant peut servir de repli."),

    htmlExpertItem("html-e-088", "Tests de liens et ressources", "Détecter les liens cassés et ressources manquantes.", "Un audit de liens vérifie les destinations, les images, les scripts et les feuilles de style. Les chemins relatifs doivent être cohérents avec l'arborescence du site.", """<a href="/contact.html">Contact</a>
<img src="/images/logo.png" alt="Logo">""", "Vérifie les chemins des liens et des images dans un petit site.", "Confirme que chaque destination existe et que les chemins correspondent à la structure réelle.", "Quel attribut contient la destination d'un lien ?", listOf("href", "src", "alt"), 0, "href définit la destination du lien."),

    htmlExpertItem("html-e-089", "Tests de formulaires", "Vérifier les parcours de soumission.", "Un test de formulaire vérifie les champs obligatoires, les erreurs, les types, les états désactivés et le retour utilisateur.", """<form>
  <label for="mail">Email</label>
  <input id="mail" name="email" type="email" required>
  <button type="submit">Envoyer</button>
</form>""", "Établis trois scénarios de test pour ce formulaire.", "Teste champ vide, adresse invalide et adresse valide.", "Quel attribut rend le champ obligatoire ?", listOf("required", "checked", "multiple"), 0, "required impose une valeur avant validation."),

    htmlExpertItem("html-e-090", "Checklist de revue HTML", "Mettre en place une revue qualité.", "Une revue vérifie la structure, la sémantique, les noms accessibles, les médias, la sécurité, les métadonnées et les performances.", """<main>
  <h1>Documentation</h1>
  <p>Guide de référence.</p>
</main>""", "Écris une checklist de revue pour une page de documentation.", "Inclue titre, langue, hiérarchie, liens, images, formulaires et validation.", "Quel aspect ne doit pas être oublié dans une revue HTML ?", listOf("Accessibilité", "Seulement la couleur du fond", "Le nom de l'ordinateur du développeur"), 0, "L'accessibilité fait partie de la qualité du document."),

    // 091–100 : architecture et projet final
    htmlExpertItem("html-e-091", "Internationalisation d'un site", "Préparer un document multilingue.", "L'internationalisation tient compte de la langue, du sens d'écriture, des formats et des contenus. lang et dir permettent de déclarer des informations essentielles.", """<html lang="ar" dir="rtl">
<body><p>مرحبا</p></body>
</html>""", "Prépare un extrait en arabe avec une direction droite-à-gauche.", "Utilise lang=\"ar\" et dir=\"rtl\" sur l'élément approprié.", "Quel attribut définit le sens d'écriture ?", listOf("dir", "lang", "charset"), 0, "dir déclare la direction du texte."),

    htmlExpertItem("html-e-092", "Contenu multilingue localisé", "Structurer plusieurs versions linguistiques.", "Une version localisée ne se limite pas à traduire les mots. Elle adapte aussi les formats, les unités, les conventions et les liens entre variantes.", """<html lang="fr">
<body>
  <p>Prix : 25 USD</p>
  <a href="/en/" hreflang="en">English version</a>
</body>
</html>""", "Ajoute un lien vers la version anglaise d'une page française.", "Déclare hreflang=\"en\" sur le lien de variante.", "Quel attribut décrit la langue de la page liée ?", listOf("hreflang", "charset", "target"), 0, "hreflang décrit la langue de la ressource liée."),

    htmlExpertItem("html-e-093", "HTML et progressive enhancement", "Créer une base fonctionnelle sans JavaScript.", "L'amélioration progressive consiste à fournir d'abord un contenu et des actions essentiels en HTML, puis à enrichir l'expérience avec CSS et JavaScript.", """<form action="/search" method="get">
  <label for="q">Recherche</label>
  <input id="q" name="q">
  <button type="submit">Chercher</button>
</form>""", "Crée une recherche qui fonctionne par soumission HTML standard.", "Utilise un formulaire GET avec un champ nommé et un bouton submit.", "Quel principe place d'abord la fonctionnalité de base ?", listOf("Amélioration progressive", "JavaScript obligatoire", "Image de fond"), 0, "L'amélioration progressive part d'une base HTML fonctionnelle."),

    htmlExpertItem("html-e-094", "HTML pour un site offline-friendly", "Préparer le contenu pour une expérience hors ligne.", "Un HTML robuste utilise des liens et ressources locaux cohérents. Le fonctionnement hors ligne complet nécessite aussi une stratégie de cache, souvent avec un service worker.", """<main>
  <h1>Guide local</h1>
  <a href="./chapitre-2.html">Chapitre suivant</a>
</main>""", "Prépare deux pages liées localement et explique ce qui manque pour un vrai mode hors ligne.", "Ajoute les pages locales ; un service worker et une stratégie de cache seront nécessaires pour le mode hors ligne.", "Le HTML seul garantit-il un site entièrement hors ligne ?", listOf("Non", "Oui dans tous les navigateurs", "Seulement avec h1"), 0, "Le mode hors ligne nécessite une stratégie de mise en cache."),

    htmlExpertItem("html-e-095", "Architecture d'un site de formation", "Organiser les pages d'une plateforme éducative.", "Une plateforme de formation peut séparer catalogue, cours, leçons, exercices, profil et aide. Les liens doivent être cohérents et les titres uniques.", """<nav aria-label="Principale">
  <a href="/courses/">Cours</a>
  <a href="/practice/">Pratique</a>
  <a href="/profile/">Profil</a>
</nav>""", "Propose une navigation pour une plateforme d'apprentissage.", "Utilise des liens explicites vers les sections principales.", "Quel attribut donne un nom à cette navigation ?", listOf("aria-label", "download", "poster"), 0, "aria-label nomme la région de navigation."),

    htmlExpertItem("html-e-096", "Modèle de contenu pour un CMS", "Structurer du contenu administrable.", "Un CMS sépare les données éditoriales de leur présentation. Le HTML sémantique permet de rendre les titres, résumés, dates et contenus de manière cohérente.", """<article>
  <h2>Nouvelle leçon</h2>
  <time datetime="2026-12-28">28 décembre 2026</time>
  <p>Résumé de la leçon.</p>
</article>""", "Crée une carte de leçon avec titre, date et résumé.", "Utilise article, heading, time datetime et p.", "Quel élément représente une date ou une heure ?", listOf("time", "date-label", "calendar"), 0, "time représente une date ou une heure."),

    htmlExpertItem("html-e-097", "Documentation HTML professionnelle", "Créer une documentation technique structurée.", "Une documentation claire utilise des titres hiérarchisés, des exemples, des listes, des tableaux lorsque nécessaire et des liens internes.", """<article>
  <h1>Guide API</h1>
  <section>
    <h2>Authentification</h2>
    <p>Présentation du mécanisme.</p>
  </section>
</article>""", "Crée une page de documentation avec deux sections hiérarchisées.", "Utilise h1 pour le titre principal et h2 pour les sections.", "Quel titre doit représenter le sujet principal ?", listOf("h1", "h4 obligatoirement", "footer"), 0, "h1 représente le titre principal du contenu."),

    htmlExpertItem("html-e-098", "Audit complet d'une page", "Effectuer un audit HTML de niveau professionnel.", "Un audit complet examine conformité, accessibilité, sécurité, SEO, performance, internationalisation et maintenabilité. Chaque problème doit être documenté et priorisé.", """<!doctype html>
<html lang="fr">
<head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Audit</title></head>
<body><main><h1>Audit HTML</h1></main></body>
</html>""", "Établis un plan d'audit de cette page avant sa mise en production.", "Contrôle les métadonnées, la sémantique, les liens, les formulaires, l'accessibilité et la sécurité.", "Un audit professionnel doit-il couvrir uniquement la syntaxe ?", listOf("Non, plusieurs dimensions de qualité", "Oui", "Seulement le titre"), 0, "La qualité HTML comprend bien plus que la syntaxe."),

    htmlExpertItem("html-e-099", "Projet final : plateforme éducative", "Concevoir l'ossature HTML d'une plateforme complète.", "Le projet rassemble les compétences du niveau expert : navigation, sémantique, formulaires, médias, accessibilité, métadonnées et composants réutilisables.", """<header><h1>LENGE CODER</h1></header>
<nav aria-label="Principale">...</nav>
<main>
  <section><h2>Mes cours</h2></section>
  <section><h2>Exercices</h2></section>
</main>
<footer>© LENGE TECHNOLOGIES</footer>""", "Conçois la structure HTML d'une plateforme de cours avec accueil, catalogue, leçon, exercices et profil.", "Utilise les régions sémantiques, des titres hiérarchisés, des liens explicites et des formulaires accessibles.", "Quel élément doit contenir le contenu principal de la plateforme ?", listOf("main", "footer", "aside uniquement"), 0, "main identifie le contenu principal du document."),

    htmlExpertItem("html-e-100", "Examen final HTML Expert", "Valider la maîtrise des concepts HTML professionnels.", "Un développeur expert sait produire un document conforme, sémantique, accessible, sécurisé, performant et maintenable. Il sait aussi tester ses choix et expliquer leurs limites.", """<!doctype html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Projet final</title>
</head>
<body>
  <header><h1>Projet final</h1></header>
  <main><p>Document structuré et accessible.</p></main>
</body>
</html>""", "Construis une page complète et fais une revue de conformité, accessibilité, sécurité et performance.", "Livre un document valide, des titres cohérents, des formulaires accessibles, des ressources optimisées et une checklist de tests.", "Quel est le meilleur indicateur d'un HTML expert ?", listOf("Un document sémantique, accessible, sécurisé et maintenable", "Le plus grand nombre de balises", "L'utilisation de div partout"), 0, "L'expertise se mesure à la qualité globale du document, pas au nombre de balises.")
)
