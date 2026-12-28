package com.lenge.coder

fun htmlIntermediateLessonsPart1(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-i-001", "Structure sémantique HTML5",
        "Organiser une page avec des éléments sémantiques.",
        "Les éléments sémantiques décrivent le rôle du contenu. Ils améliorent la compréhension du document par les navigateurs, les moteurs de recherche et les technologies d'assistance.",
        """<header>En-tête</header>
<nav>Navigation</nav>
<main>
  <article>
    <h1>Mon article</h1>
    <p>Contenu principal.</p>
  </article>
</main>
<footer>Pied de page</footer>""",
        "header représente l'en-tête, nav les liens de navigation, main le contenu principal, article un contenu autonome et footer le pied de page.",
        "Crée une page avec un en-tête, une navigation, un contenu principal et un pied de page.",
        """<header><h1>Mon site</h1></header>
<nav><a href="#accueil">Accueil</a></nav>
<main id="accueil"><article><h2>Bienvenue</h2></article></main>
<footer>© 2026</footer>""",
        "Quel élément représente le contenu principal unique d'une page ?",
        listOf("main", "footer", "aside", "nav"), 0,
        "main identifie le contenu principal du document."
    ),

    htmlLesson(
        "html-i-002", "Utiliser section et article",
        "Différencier une section et un article.",
        "section regroupe un thème dans une page. article représente un contenu autonome pouvant être réutilisé ou distribué indépendamment.",
        """<section>
  <h2>Actualités</h2>
  <article>
    <h3>Nouvelle technologie</h3>
    <p>Une actualité.</p>
  </article>
</section>""",
        "La section regroupe le thème Actualités. L'article contient une actualité autonome.",
        "Crée une section Blog contenant deux articles avec chacun un titre et un paragraphe.",
        """<section>
  <h2>Blog</h2>
  <article><h3>Article 1</h3><p>Premier texte.</p></article>
  <article><h3>Article 2</h3><p>Deuxième texte.</p></article>
</section>""",
        "Quel élément convient à un article autonome ?",
        listOf("article", "span", "br", "head"), 0,
        "article représente un contenu autonome."
    ),

    htmlLesson(
        "html-i-003", "Créer une navigation accessible",
        "Construire un menu avec des liens compréhensibles.",
        "Un menu de navigation utilise généralement nav et une liste de liens. Les libellés doivent décrire clairement leur destination.",
        """<nav aria-label="Navigation principale">
  <ul>
    <li><a href="index.html">Accueil</a></li>
    <li><a href="cours.html">Cours</a></li>
    <li><a href="contact.html">Contact</a></li>
  </ul>
</nav>""",
        "nav identifie la navigation. aria-label donne un nom à cette zone. Chaque a mène vers une page.",
        "Crée un menu avec Accueil, Services et Contact.",
        """<nav aria-label="Menu principal">
  <ul>
    <li><a href="index.html">Accueil</a></li>
    <li><a href="services.html">Services</a></li>
    <li><a href="contact.html">Contact</a></li>
  </ul>
</nav>""",
        "Quel élément HTML identifie une zone de navigation ?",
        listOf("nav", "menuitem", "header", "link"), 0,
        "nav identifie une section de navigation."
    ),

    htmlLesson(
        "html-i-004", "Maîtriser les tableaux structurés",
        "Organiser les données avec les sections d'un tableau.",
        "Un tableau de données utilise table, thead pour l'en-tête, tbody pour les données et éventuellement tfoot pour le résumé.",
        """<table>
  <thead><tr><th>Produit</th><th>Prix</th></tr></thead>
  <tbody><tr><td>Clavier</td><td>20 $</td></tr></tbody>
  <tfoot><tr><td>Total</td><td>20 $</td></tr></tfoot>
</table>""",
        "thead contient les titres, tbody les lignes de données et tfoot le résumé.",
        "Crée un tableau avec deux produits, leurs prix et une ligne de total.",
        """<table>
<thead><tr><th>Produit</th><th>Prix</th></tr></thead>
<tbody>
<tr><td>Souris</td><td>10 $</td></tr>
<tr><td>Clavier</td><td>20 $</td></tr>
</tbody>
<tfoot><tr><td>Total</td><td>30 $</td></tr></tfoot>
</table>""",
        "Quel élément contient les lignes principales d'un tableau ?",
        listOf("tbody", "thead", "caption", "tfoot"), 0,
        "tbody contient le corps du tableau."
    ),

    htmlLesson(
        "html-i-005", "Fusionner les cellules d'un tableau",
        "Utiliser colspan et rowspan correctement.",
        "colspan permet à une cellule de couvrir plusieurs colonnes. rowspan lui permet de couvrir plusieurs lignes.",
        """<table>
<tr><th>Nom</th><th colspan="2">Notes</th></tr>
<tr><td>Amina</td><td>15</td><td>18</td></tr>
<tr><td colspan="3">Fin du tableau</td></tr>
</table>""",
        "colspan=\"2\" couvre deux colonnes. colspan=\"3\" couvre trois colonnes.",
        "Crée une première ligne avec un titre fusionné sur deux colonnes.",
        """<table>
<tr><th>Étudiant</th><th colspan="2">Résultats</th></tr>
<tr><td>Paul</td><td>14</td><td>17</td></tr>
</table>""",
        "Quel attribut fusionne horizontalement des colonnes ?",
        listOf("colspan", "rowspan", "scope", "headers"), 0,
        "colspan étend une cellule sur plusieurs colonnes."
    ),

    htmlLesson(
        "html-i-006", "Améliorer l'accessibilité des tableaux",
        "Associer les en-têtes aux données.",
        "Les cellules th définissent des en-têtes. L'attribut scope peut préciser si un en-tête concerne une ligne ou une colonne.",
        """<table>
<tr><th scope="col">Nom</th><th scope="col">Âge</th></tr>
<tr><th scope="row">Amina</th><td>20</td></tr>
</table>""",
        "scope=\"col\" indique un en-tête de colonne. scope=\"row\" indique un en-tête de ligne.",
        "Crée un tableau accessible avec les colonnes Nom et Ville et une ligne de données.",
        """<table>
<tr><th scope="col">Nom</th><th scope="col">Ville</th></tr>
<tr><th scope="row">Paul</th><td>Lusaka</td></tr>
</table>""",
        "Quelle valeur de scope désigne un en-tête de colonne ?",
        listOf("col", "row", "table", "cell"), 0,
        "scope=\"col\" associe l'en-tête à une colonne."
    ),

    htmlLesson(
        "html-i-007", "Créer des formulaires avec fieldset",
        "Regrouper des champs liés dans un formulaire.",
        "fieldset regroupe des contrôles de formulaire liés. legend donne un titre à ce groupe et améliore sa compréhension.",
        """<fieldset>
  <legend>Informations personnelles</legend>
  <label for="nom">Nom</label>
  <input id="nom" name="nom">
</fieldset>""",
        "fieldset forme le groupe. legend fournit son intitulé. Le label est associé au champ grâce à for et id.",
        "Crée un groupe Informations de contact contenant un champ e-mail.",
        """<fieldset>
  <legend>Contact</legend>
  <label for="email">E-mail</label>
  <input id="email" name="email" type="email">
</fieldset>""",
        "Quel élément donne un titre à un fieldset ?",
        listOf("legend", "caption", "title", "label"), 0,
        "legend définit la légende du groupe fieldset."
    ),

    htmlLesson(
        "html-i-008", "Valider les formulaires nativement",
        "Utiliser les règles de validation HTML.",
        "Les attributs required, minlength, maxlength, min, max et type permettent au navigateur de vérifier certaines données avant l'envoi.",
        """<form>
  <label for="email">E-mail</label>
  <input id="email" name="email" type="email" required>
  <label for="age">Âge</label>
  <input id="age" name="age" type="number" min="18" max="99">
  <button type="submit">Envoyer</button>
</form>""",
        "required rend le champ obligatoire. type email vérifie le format général. min et max limitent la valeur numérique.",
        "Crée un formulaire avec un e-mail obligatoire et un âge compris entre 18 et 60.",
        """<form>
<label for="email">E-mail</label>
<input id="email" name="email" type="email" required>
<label for="age">Âge</label>
<input id="age" name="age" type="number" min="18" max="60">
<button type="submit">Valider</button>
</form>""",
        "Quel attribut rend un champ obligatoire ?",
        listOf("required", "placeholder", "readonly", "checked"), 0,
        "required demande au navigateur de vérifier que le champ est renseigné."
    ),

    htmlLesson(
        "html-i-009", "Comprendre les types de champs avancés",
        "Choisir les types adaptés aux données saisies.",
        "HTML propose des champs spécialisés : date, time, datetime-local, color, range, url, tel, search et email. Le type choisi facilite la saisie et la validation.",
        """<form>
  <input type="date" name="date">
  <input type="time" name="heure">
  <input type="color" name="couleur">
  <input type="range" name="niveau" min="0" max="10">
  <input type="url" name="site">
</form>""",
        "Chaque type fournit un contrôle adapté. Le navigateur peut proposer une interface différente selon l'appareil.",
        "Crée un formulaire contenant une date, une couleur et une adresse de site web.",
        """<form>
<label for="date">Date</label>
<input id="date" type="date" name="date">
<label for="couleur">Couleur</label>
<input id="couleur" type="color" name="couleur">
<label for="site">Site web</label>
<input id="site" type="url" name="site">
</form>""",
        "Quel type de champ est adapté à une adresse web ?",
        listOf("url", "color", "range", "date"), 0,
        "type=\"url\" est prévu pour saisir une adresse web."
    ),

    htmlLesson(
        "html-i-010", "Utiliser datalist pour les suggestions",
        "Proposer des valeurs tout en laissant la saisie libre.",
        "datalist définit une liste de suggestions pour un champ input. L'utilisateur peut choisir une suggestion ou saisir une autre valeur.",
        """<label for="langage">Langage</label>
<input id="langage" name="langage" list="langages">
<datalist id="langages">
  <option value="Python">
  <option value="Java">
  <option value="Kotlin">
</datalist>""",
        "L'attribut list de input référence l'id de datalist. Les options proposent des valeurs.",
        "Crée un champ de recherche de ville avec trois suggestions.",
        """<label for="ville">Ville</label>
<input id="ville" name="ville" list="villes">
<datalist id="villes">
<option value="Lusaka">
<option value="Ndola">
<option value="Kitwe">
</datalist>""",
        "Quel attribut relie input à datalist ?",
        listOf("list", "for", "href", "src"), 0,
        "L'attribut list contient l'identifiant du datalist associé."
    ),

    htmlLesson(
        "html-i-011", "Comprendre les éléments audio",
        "Intégrer un fichier audio avec des contrôles.",
        "L'élément audio intègre un son. controls affiche les commandes du lecteur. source permet de proposer un ou plusieurs formats.",
        """<audio controls>
  <source src="musique.mp3" type="audio/mpeg">
  Votre navigateur ne prend pas en charge l'audio.
</audio>""",
        "audio crée le lecteur. source indique le fichier et son type MIME. Le texte intérieur sert de solution de remplacement.",
        "Intègre un fichier cours.mp3 avec les contrôles du lecteur.",
        """<audio controls>
<source src="cours.mp3" type="audio/mpeg">
Votre navigateur ne prend pas en charge l'audio.
</audio>""",
        "Quel attribut affiche les commandes du lecteur audio ?",
        listOf("controls", "autoplay", "muted", "loop"), 0,
        "controls affiche les commandes de lecture."
    ),

    htmlLesson(
        "html-i-012", "Intégrer une vidéo accessible",
        "Afficher une vidéo avec plusieurs sources.",
        "video intègre une vidéo dans une page. controls affiche les commandes. poster définit une image d'aperçu. Des éléments source peuvent proposer plusieurs formats.",
        """<video controls poster="aperçu.jpg" width="640">
  <source src="cours.mp4" type="video/mp4">
  <source src="cours.webm" type="video/webm">
  Votre navigateur ne prend pas en charge la vidéo.
</video>""",
        "Le navigateur choisit une source compatible. poster affiche l'image avant la lecture.",
        "Crée un lecteur vidéo avec contrôles et une image d'aperçu.",
        """<video controls poster="image.jpg" width="640">
<source src="presentation.mp4" type="video/mp4">
Votre navigateur ne prend pas en charge la vidéo.
</video>""",
        "Quel attribut définit l'image d'aperçu d'une vidéo ?",
        listOf("poster", "srcset", "alt", "preload"), 0,
        "poster indique l'image affichée avant la lecture."
    ),

    htmlLesson(
        "html-i-013", "Ajouter des sous-titres vidéo",
        "Associer une piste de sous-titres à une vidéo.",
        "track ajoute une piste de texte à un élément audio ou vidéo. Le format WebVTT utilise généralement l'extension .vtt.",
        """<video controls>
  <source src="film.mp4" type="video/mp4">
  <track src="fr.vtt" kind="subtitles" srclang="fr" label="Français" default>
</video>""",
        "kind indique le type de piste. srclang donne la langue et label le nom affiché.",
        "Ajoute une piste de sous-titres anglais à une vidéo.",
        """<video controls>
<source src="video.mp4" type="video/mp4">
<track src="en.vtt" kind="subtitles" srclang="en" label="English" default>
</video>""",
        "Quel élément ajoute une piste de sous-titres ?",
        listOf("track", "caption", "source", "label"), 0,
        "track associe une piste de texte à un média."
    ),

    htmlLesson(
        "html-i-014", "Créer des images adaptatives avec picture",
        "Choisir une image selon les conditions d'affichage.",
        "picture permet de proposer plusieurs images. Le navigateur choisit la première source dont les conditions media ou type conviennent, sinon il utilise img.",
        """<picture>
  <source media="(max-width: 600px)" srcset="petit.jpg">
  <source media="(min-width: 601px)" srcset="grand.jpg">
  <img src="grand.jpg" alt="Paysage">
</picture>""",
        "source propose des variantes. media définit une condition d'affichage. img reste indispensable comme solution de remplacement.",
        "Affiche une image mobile sur petit écran et une image large sur grand écran.",
        """<picture>
<source media="(max-width: 600px)" srcset="mobile.jpg">
<img src="desktop.jpg" alt="Présentation du site">
</picture>""",
        "Quel élément fournit l'image de remplacement dans picture ?",
        listOf("img", "source", "figure", "picture"), 0,
        "img fournit l'image de remplacement et son texte alternatif."
    ),

    htmlLesson(
        "html-i-015", "Optimiser les images avec srcset",
        "Proposer différentes résolutions d'une image.",
        "srcset permet de fournir plusieurs fichiers image avec des indications de largeur ou de densité. Le navigateur choisit une ressource adaptée à l'écran.",
        """<img
  src="photo-800.jpg"
  srcset="photo-400.jpg 400w, photo-800.jpg 800w, photo-1200.jpg 1200w"
  sizes="(max-width: 600px) 100vw, 800px"
  alt="Montagne">""",
        "Les valeurs 400w, 800w et 1200w indiquent les largeurs des fichiers. sizes décrit la largeur prévue de l'image dans la mise en page.",
        "Crée une image avec deux versions dans srcset et un texte alternatif.",
        """<img src="produit-800.jpg"
srcset="produit-400.jpg 400w, produit-800.jpg 800w"
sizes="100vw"
alt="Photo du produit">""",
        "Quel attribut fournit plusieurs fichiers image candidats ?",
        listOf("srcset", "alt", "loading", "title"), 0,
        "srcset propose plusieurs ressources image au navigateur."
    ),

    htmlLesson(
        "html-i-016", "Améliorer le chargement des images",
        "Utiliser le chargement différé et les dimensions.",
        "loading=\"lazy\" permet de différer le chargement d'une image située hors de la zone visible. width et height aident le navigateur à réserver l'espace nécessaire.",
        """<img src="galerie.jpg"
     alt="Galerie de photos"
     width="800"
     height="500"
     loading="lazy">""",
        "lazy retarde le chargement lorsque l'image est éloignée de la zone visible. Les dimensions réduisent les déplacements de mise en page.",
        "Ajoute une image de 600 par 400 pixels avec chargement différé.",
        """<img src="photo.jpg" alt="Photo de démonstration"
width="600" height="400" loading="lazy">""",
        "Quelle valeur de loading active le chargement différé ?",
        listOf("lazy", "slow", "defer", "async"), 0,
        "loading=\"lazy\" active le chargement différé natif."
    ),

    htmlLesson(
        "html-i-017", "Créer des liens de téléchargement",
        "Proposer un fichier à télécharger.",
        "L'attribut download d'un lien indique que la ressource doit être téléchargée plutôt que simplement ouverte, lorsque les règles du navigateur et de l'origine le permettent.",
        """<a href="documents/guide.pdf" download="guide-html.pdf">
  Télécharger le guide
</a>""",
        "href indique le fichier. download peut préciser le nom proposé au téléchargement.",
        "Crée un lien pour télécharger un fichier manuel.pdf sous le nom manuel-cours.pdf.",
        """<a href="manuel.pdf" download="manuel-cours.pdf">
Télécharger le manuel
</a>""",
        "Quel attribut indique qu'un lien propose un téléchargement ?",
        listOf("download", "target", "rel", "type"), 0,
        "download indique un téléchargement et peut proposer un nom de fichier."
    ),

    htmlLesson(
        "html-i-018", "Sécuriser les liens ouverts dans un nouvel onglet",
        "Utiliser correctement target et rel.",
        "target=\"_blank\" demande l'ouverture dans un nouveau contexte. rel=\"noopener\" protège la page d'origine contre l'accès via window.opener. noreferrer masque aussi certaines informations de provenance.",
        """<a href="https://example.com"
   target="_blank"
   rel="noopener noreferrer">
  Visiter le site
</a>""",
        "target choisit le contexte d'ouverture. rel définit la relation et les protections associées.",
        "Crée un lien externe qui s'ouvre dans un nouvel onglet avec les protections adaptées.",
        """<a href="https://example.com" target="_blank"
rel="noopener noreferrer">Site externe</a>""",
        "Quel attribut définit la relation de sécurité du lien ?",
        listOf("rel", "href", "src", "id"), 0,
        "rel permet notamment de préciser noopener et noreferrer."
    ),

    htmlLesson(
        "html-i-019", "Utiliser les attributs data",
        "Stocker des informations personnalisées dans les éléments.",
        "Les attributs data-* permettent d'associer des données personnalisées à un élément HTML. JavaScript peut ensuite les lire via dataset.",
        """<button data-produit-id="42" data-prix="15">
  Acheter
</button>""",
        "data-produit-id et data-prix sont des attributs personnalisés. JavaScript peut les lire avec element.dataset.",
        "Crée un bouton contenant un identifiant de cours et un niveau dans des attributs data.",
        """<button data-cours-id="12" data-niveau="debutant">
Commencer
</button>""",
        "Quel préfixe est utilisé pour les attributs personnalisés ?",
        listOf("data-", "custom-", "info-", "value-"), 0,
        "Les attributs personnalisés HTML commencent par data-."
    ),

    htmlLesson(
        "html-i-020", "Comprendre template",
        "Définir un fragment HTML réutilisable.",
        "template contient du HTML qui n'est pas affiché immédiatement. JavaScript peut cloner son contenu et l'insérer dans le document.",
        """<template id="carte">
  <article class="carte">
    <h2>Titre</h2>
    <p>Description</p>
  </article>
</template>""",
        "Le navigateur conserve le contenu du template sans l'afficher directement. JavaScript peut le réutiliser.",
        "Crée un template contenant une carte de produit avec un titre et un prix.",
        """<template id="produit">
<article>
<h2>Nom du produit</h2>
<p>Prix : 20 $</p>
</article>
</template>""",
        "Le contenu de template est-il affiché directement au chargement ?",
        listOf("Non", "Toujours", "Seulement en gras", "Uniquement dans head"), 0,
        "Le contenu de template est inerte jusqu'à son utilisation par script."
    ),

    htmlLesson(
        "html-i-021", "Créer une fenêtre dialog",
        "Définir une boîte de dialogue native.",
        "dialog représente une boîte de dialogue. L'attribut open l'affiche. JavaScript peut aussi utiliser showModal() et close() pour gérer son ouverture.",
        """<dialog open>
  <h2>Confirmation</h2>
  <p>Voulez-vous continuer ?</p>
  <form method="dialog">
    <button>Fermer</button>
  </form>
</dialog>""",
        "open affiche la boîte. method=\"dialog\" permet au formulaire de fermer la boîte de dialogue.",
        "Crée une boîte de dialogue ouverte avec un titre et un bouton Fermer.",
        """<dialog open>
<h2>Bienvenue</h2>
<p>Votre session est prête.</p>
<form method="dialog"><button>Fermer</button></form>
</dialog>""",
        "Quel élément HTML représente une boîte de dialogue ?",
        listOf("dialog", "modal", "window", "popup"), 0,
        "dialog est l'élément HTML natif pour une boîte de dialogue."
    ),

    htmlLesson(
        "html-i-022", "Comprendre les rôles ARIA",
        "Ajouter une information sémantique aux composants.",
        "ARIA complète la sémantique HTML lorsque les éléments natifs ne suffisent pas. Il faut privilégier les éléments HTML appropriés avant d'ajouter des rôles ARIA.",
        """<div role="status" aria-live="polite">
  Enregistrement terminé.
</div>""",
        "role=status indique une zone de statut. aria-live=polite demande aux technologies d'assistance d'annoncer les changements sans interrompre immédiatement.",
        "Crée une zone de statut annonçant que le formulaire a été envoyé.",
        """<div role="status" aria-live="polite">
Formulaire envoyé avec succès.
</div>""",
        "Que faut-il privilégier lorsque HTML possède déjà un élément sémantique adapté ?",
        listOf("L'élément HTML natif", "Un div avec dix rôles", "Une image", "Un script uniquement"), 0,
        "Les éléments HTML natifs fournissent souvent une sémantique et un comportement accessibles."
    ),

    htmlLesson(
        "html-i-023", "Gérer l'état avec aria-expanded",
        "Indiquer si une zone repliable est ouverte.",
        "aria-expanded indique si un contrôle développe ou replie une zone. Sa valeur doit être mise à jour par JavaScript lorsque l'état change.",
        """<button aria-expanded="false" aria-controls="details">
  Voir les détails
</button>
<div id="details" hidden>
  Informations supplémentaires.
</div>""",
        "aria-controls référence la zone contrôlée. aria-expanded décrit son état. hidden masque ici le contenu initialement.",
        "Crée un bouton qui contrôle une zone de détails avec les attributs ARIA nécessaires.",
        """<button aria-expanded="false" aria-controls="infos">
Afficher les informations
</button>
<div id="infos" hidden>Informations du cours.</div>""",
        "Quelle valeur indique que le contenu est actuellement développé ?",
        listOf("true", "false", "hidden", "open"), 0,
        "aria-expanded=\"true\" indique que le contenu contrôlé est développé."
    ),

    htmlLesson(
        "html-i-024", "Utiliser noscript",
        "Prévoir un message lorsque JavaScript est désactivé.",
        "noscript affiche un contenu alternatif lorsque les scripts ne sont pas pris en charge ou sont désactivés dans le contexte du document.",
        """<script>
  document.write("JavaScript est actif.");
</script>
<noscript>
  <p>Activez JavaScript pour utiliser toutes les fonctions.</p>
</noscript>""",
        "Le contenu de noscript sert de solution de remplacement lorsque les scripts ne sont pas disponibles.",
        "Ajoute un message invitant l'utilisateur à activer JavaScript.",
        """<noscript>
<p>Veuillez activer JavaScript pour profiter de toutes les fonctionnalités.</p>
</noscript>""",
        "Quand le contenu de noscript est-il utilisé ?",
        listOf("Quand les scripts sont désactivés ou non pris en charge", "À chaque clic", "Uniquement dans CSS", "Quand une image manque"), 0,
        "noscript fournit un contenu alternatif lorsque les scripts ne sont pas disponibles."
    ),

    htmlLesson(
        "html-i-025", "Projet intermédiaire : page de cours",
        "Assembler les éléments HTML intermédiaires dans une page cohérente.",
        "Un projet permet de combiner structure sémantique, navigation, tableaux, formulaires, médias et accessibilité. Un bon document conserve une hiérarchie claire et des libellés compréhensibles.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Mes cours</title>
</head>
<body>
  <header><h1>Centre de formation</h1></header>
  <nav aria-label="Navigation principale">
    <a href="#cours">Cours</a>
    <a href="#inscription">Inscription</a>
  </nav>
  <main>
    <section id="cours">
      <h2>Nos cours</h2>
      <article><h3>HTML</h3><p>Apprendre le web.</p></article>
    </section>
    <section id="inscription">
      <h2>Inscription</h2>
      <form>
        <label for="email">E-mail</label>
        <input id="email" name="email" type="email" required>
        <button type="submit">Envoyer</button>
      </form>
    </section>
  </main>
  <footer>© Centre de formation</footer>
</body>
</html>""",
        "La page utilise header, nav, main, section, article et footer. Le formulaire contient un champ e-mail obligatoire associé à son label.",
        "Réalise une page de formation avec un menu, deux cours présentés dans des articles, un tableau des horaires et un formulaire d'inscription accessible.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Formation web</title>
</head>
<body>
<header><h1>Formation web</h1></header>
<nav aria-label="Menu"><a href="#cours">Cours</a> <a href="#inscription">Inscription</a></nav>
<main>
<section id="cours">
<h2>Nos cours</h2>
<article><h3>HTML</h3><p>Structure des pages web.</p></article>
<article><h3>CSS</h3><p>Présentation des pages web.</p></article>
<table>
<caption>Horaires</caption>
<thead><tr><th scope="col">Cours</th><th scope="col">Heure</th></tr></thead>
<tbody><tr><th scope="row">HTML</th><td>09:00</td></tr><tr><th scope="row">CSS</th><td>11:00</td></tr></tbody>
</table>
</section>
<section id="inscription">
<h2>Inscription</h2>
<form><label for="email">E-mail</label><input id="email" name="email" type="email" required><button type="submit">Envoyer</button></form>
</section>
</main>
<footer>© 2026 Formation web</footer>
</body>
</html>""",
        "Quel élément doit contenir le contenu principal unique de cette page ?",
        listOf("main", "footer", "nav", "head"), 0,
        "main regroupe le contenu principal du document."
    )
)
