package com.lenge.coder

fun htmlIntermediateLessonsPart3(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-i-051", "Créer un menu déroulant accessible",
        "Construire un menu avec details et summary.",
        "details crée un composant qui peut être ouvert ou fermé. summary fournit son titre interactif. Le navigateur gère son état sans JavaScript.",
        """<details>
  <summary>Voir les informations</summary>
  <p>Voici les détails du cours HTML.</p>
</details>""",
        "summary représente le titre cliquable. Le contenu suivant reste masqué tant que details est fermé.",
        "Crée une section FAQ avec une question et sa réponse dans details.",
        """<details>
<summary>Qu'est-ce que HTML ?</summary>
<p>HTML structure le contenu d'une page web.</p>
</details>""",
        "Quel élément représente le titre interactif de details ?",
        listOf("summary", "legend", "caption", "title"), 0,
        "summary fournit le résumé ou titre interactif de details."
    ),

    htmlLesson(
        "html-i-052", "Utiliser l'élément progress",
        "Afficher l'avancement d'une tâche.",
        "progress représente la progression d'une tâche. value indique la progression actuelle et max sa valeur maximale. Sans value, l'état est indéterminé.",
        """<label for="telechargement">Téléchargement</label>
<progress id="telechargement" value="70" max="100">70 %</progress>""",
        "La valeur 70 sur un maximum de 100 représente 70 % d'avancement.",
        "Affiche une progression de 40 sur 80.",
        """<progress value="40" max="80">50 %</progress>""",
        "Quel élément représente la progression d'une tâche ?",
        listOf("progress", "meter", "output", "range"), 0,
        "progress est utilisé pour représenter l'avancement d'une tâche."
    ),

    htmlLesson(
        "html-i-053", "Utiliser l'élément meter",
        "Représenter une mesure dans une plage connue.",
        "meter représente une mesure dans un intervalle défini, par exemple un niveau de batterie ou une note. Il ne doit pas être utilisé pour représenter l'avancement d'une tâche.",
        """<label for="niveau">Niveau de batterie</label>
<meter id="niveau" min="0" max="100" value="65">65 %</meter>""",
        "min et max définissent les limites. value donne la mesure actuelle.",
        "Affiche une note de 15 sur 20 avec meter.",
        """<meter min="0" max="20" value="15">15 sur 20</meter>""",
        "Quel élément convient à une mesure dans une plage connue ?",
        listOf("meter", "progress", "output", "details"), 0,
        "meter représente une mesure dans un intervalle connu."
    ),

    htmlLesson(
        "html-i-054", "Comprendre les formulaires désactivés",
        "Différencier disabled et readonly.",
        "disabled rend un contrôle inactif et il n'est généralement pas envoyé avec le formulaire. readonly empêche la modification mais la valeur reste normalement envoyée.",
        """<input name="ville" value="Lusaka" readonly>
<input name="code" value="ABC123" disabled>""",
        "Le champ readonly reste sélectionnable et soumis. Le champ disabled est inactif et exclu des données du formulaire.",
        "Crée un champ de référence non modifiable mais envoyé, puis un champ désactivé.",
        """<input name="reference" value="REF-100" readonly>
<input name="ancien-code" value="OLD" disabled>""",
        "Quel attribut empêche la modification tout en conservant normalement l'envoi de la valeur ?",
        listOf("readonly", "disabled", "hidden", "required"), 0,
        "readonly bloque la modification sans exclure normalement la valeur de la soumission."
    ),

    htmlLesson(
        "html-i-055", "Comprendre les éléments personnalisés",
        "Découvrir les Custom Elements.",
        "Les éléments personnalisés permettent de créer de nouveaux éléments HTML avec JavaScript. Leur nom contient obligatoirement un tiret et ils sont enregistrés avec customElements.define().",
        """<mon-message></mon-message>

<script>
class MonMessage extends HTMLElement {
  connectedCallback() {
    this.textContent = "Bienvenue !";
  }
}
customElements.define("mon-message", MonMessage);
</script>""",
        "La classe hérite de HTMLElement. connectedCallback est appelé lorsque l'élément est connecté au document.",
        "Crée un élément personnalisé nom-carte qui affiche Bonjour.",
        """<nom-carte></nom-carte>
<script>
class NomCarte extends HTMLElement {
  connectedCallback() {
    this.textContent = "Bonjour";
  }
}
customElements.define("nom-carte", NomCarte);
</script>""",
        "Quelle méthode enregistre un élément personnalisé ?",
        listOf("customElements.define()", "document.create()", "HTMLElement.register()", "custom.define()"), 0,
        "customElements.define() enregistre un élément personnalisé."
    ),

    htmlLesson(
        "html-i-056", "Découvrir Shadow DOM",
        "Comprendre l'encapsulation du contenu d'un composant.",
        "Shadow DOM permet d'attacher un arbre DOM isolé à un élément. Il aide à encapsuler la structure et les styles d'un composant web.",
        """<div id="carte"></div>
<script>
const carte = document.querySelector("#carte");
const ombre = carte.attachShadow({ mode: "open" });
ombre.innerHTML = "<p>Contenu isolé</p>";
</script>""",
        "attachShadow crée une racine Shadow DOM. Le mode open permet d'y accéder via shadowRoot.",
        "Attache une racine Shadow DOM ouverte à un élément portant l'id composant.",
        """<div id="composant"></div>
<script>
const element = document.querySelector("#composant");
const racine = element.attachShadow({mode: "open"});
racine.innerHTML = "<h2>Mon composant</h2>";
</script>""",
        "Quelle méthode attache un Shadow DOM à un élément ?",
        listOf("attachShadow()", "createShadow()", "addShadow()", "shadowRoot()"), 0,
        "attachShadow() crée et attache une racine Shadow DOM."
    ),

    htmlLesson(
        "html-i-057", "Comprendre les slots des composants",
        "Distribuer du contenu dans un composant web.",
        "slot est utilisé dans un Shadow DOM pour définir un emplacement où le contenu fourni par l'utilisateur du composant sera affiché.",
        """<mon-carte>
  <span slot="titre">Mon cours</span>
</mon-carte>

<script>
class MonCarte extends HTMLElement {
  connectedCallback() {
    if (!this.shadowRoot) {
      const root = this.attachShadow({mode: "open"});
      root.innerHTML = "<article><h2><slot name='titre'></slot></h2><slot></slot></article>";
    }
  }
}
customElements.define("mon-carte", MonCarte);
</script>""",
        "slot name=\"titre\" reçoit le contenu qui possède slot=\"titre\". Le slot sans nom reçoit le contenu par défaut.",
        "Crée un composant avec un emplacement titre et un emplacement de contenu.",
        """<ma-boite>
<span slot="titre">Actualités</span>
<p>Les nouveautés du site.</p>
</ma-boite>
<script>
class MaBoite extends HTMLElement {
connectedCallback() {
const root = this.attachShadow({mode:"open"});
root.innerHTML = "<h2><slot name='titre'></slot></h2><slot></slot>";
}
}
customElements.define("ma-boite", MaBoite);
</script>""",
        "Quel élément définit un emplacement dans un Shadow DOM ?",
        listOf("slot", "template", "section", "target"), 0,
        "slot définit un emplacement de contenu dans un composant web."
    ),

    htmlLesson(
        "html-i-058", "Comprendre les attributs globaux",
        "Identifier les attributs utilisables sur de nombreux éléments.",
        "Certains attributs sont globaux : id, class, title, lang, dir, hidden, tabindex, contenteditable et data-*. Ils peuvent être utilisés sur différents éléments HTML selon leur fonction.",
        """<p id="intro" class="important"
   title="Informations"
   lang="fr"
   contenteditable="true">
  Texte modifiable.
</p>""",
        "id identifie l'élément. class le classe. title fournit une information complémentaire. contenteditable autorise la modification du contenu.",
        "Crée un paragraphe avec une classe, un identifiant et un contenu modifiable.",
        """<p id="note" class="information" contenteditable="true">
Tu peux modifier ce texte.
</p>""",
        "Quel attribut autorise la modification directe du contenu dans le navigateur ?",
        listOf("contenteditable", "readonly", "required", "download"), 0,
        "contenteditable permet de rendre le contenu modifiable par l'utilisateur."
    ),

    htmlLesson(
        "html-i-059", "Gérer le focus au clavier",
        "Comprendre tabindex et la navigation clavier.",
        "tabindex permet de contrôler la possibilité de recevoir le focus. tabindex=\"0\" intègre normalement un élément dans l'ordre naturel du clavier. tabindex=\"-1\" permet un focus programmatique sans ajout à l'ordre de tabulation.",
        """<button>Action</button>
<div tabindex="0">Zone accessible au clavier</div>
<div id="message" tabindex="-1">Message</div>""",
        "Un bouton est naturellement accessible au clavier. tabindex=0 rend la zone focalisable. tabindex=-1 permet notamment de déplacer le focus par script.",
        "Crée une zone d'information pouvant recevoir le focus avec la touche Tab.",
        """<div tabindex="0" role="region" aria-label="Informations">
Contenu accessible au clavier.
</div>""",
        "Quelle valeur de tabindex ajoute normalement un élément à l'ordre de tabulation ?",
        listOf("0", "-1", "5 uniquement", "false"), 0,
        "tabindex=0 suit l'ordre de tabulation naturel du document."
    ),

    htmlLesson(
        "html-i-060", "Comprendre hidden et aria-hidden",
        "Différencier le masquage HTML et ARIA.",
        "hidden masque un élément dans le rendu du document. aria-hidden=\"true\" retire un contenu de l'arbre d'accessibilité sans nécessairement le masquer visuellement. Il faut éviter de cacher aux technologies d'assistance un contenu qui reste important pour l'utilisateur.",
        """<p hidden>Contenu masqué.</p>
<span aria-hidden="true">★</span>
<span>Note : 5 étoiles</span>""",
        "hidden masque le paragraphe. aria-hidden retire l'étoile décorative de l'arbre d'accessibilité, tandis que le texte fournit l'information.",
        "Crée une icône décorative masquée aux technologies d'assistance et un texte descriptif visible.",
        """<span aria-hidden="true">★</span>
<span>Favori</span>""",
        "Quel attribut masque un élément du rendu HTML ?",
        listOf("hidden", "aria-label", "title", "tabindex"), 0,
        "hidden masque l'élément dans le rendu normal du document."
    ),

    htmlLesson(
        "html-i-061", "Comprendre les régions ARIA",
        "Identifier les grandes zones d'une interface.",
        "Les régions ARIA comme banner, navigation, main, complementary et contentinfo décrivent des zones de page. Les éléments HTML sémantiques comme header, nav, main, aside et footer fournissent souvent ces rôles automatiquement.",
        """<header>En-tête</header>
<nav aria-label="Menu principal">Menu</nav>
<main>Contenu principal</main>
<aside>Informations complémentaires</aside>
<footer>Pied de page</footer>""",
        "Les éléments natifs donnent une structure compréhensible sans ajouter inutilement des rôles redondants.",
        "Construis une page avec navigation, contenu principal et informations complémentaires.",
        """<nav aria-label="Navigation principale">Menu</nav>
<main><h1>Accueil</h1><p>Contenu principal.</p></main>
<aside>Liens utiles</aside>""",
        "Quel élément représente le contenu complémentaire ?",
        listOf("aside", "main", "nav", "title"), 0,
        "aside représente un contenu complémentaire au contenu principal."
    ),

    htmlLesson(
        "html-i-062", "Créer des liens d'ancrage",
        "Naviguer vers une partie précise d'une page.",
        "Un lien d'ancrage utilise une URL avec un fragment, généralement # suivi de l'id de la cible. Il permet de naviguer vers une section précise du document.",
        """<a href="#contact">Aller au contact</a>
<section id="contact">
  <h2>Contact</h2>
  <p>Écrivez-nous.</p>
</section>""",
        "href=\"#contact\" cible l'élément dont id vaut contact.",
        "Crée un lien qui mène à une section portant l'id services.",
        """<a href="#services">Voir les services</a>
<section id="services">
<h2>Services</h2>
<p>Nos offres.</p>
</section>""",
        "Quel attribut doit correspondre au fragment d'un lien d'ancrage ?",
        listOf("id", "class", "name uniquement", "title"), 0,
        "Le fragment #services cible un élément dont l'id est services."
    ),

    htmlLesson(
        "html-i-063", "Créer une page HTML imprimable",
        "Préparer une structure adaptée à l'impression.",
        "HTML structure le contenu à imprimer. Une feuille CSS peut utiliser une règle @media print pour adapter les couleurs, masquer la navigation et éviter les éléments inutiles sur papier.",
        """<header>Mon rapport</header>
<nav class="ne-pas-imprimer">Navigation</nav>
<main>
  <h1>Rapport annuel</h1>
  <p>Contenu du rapport.</p>
</main>""",
        "La structure HTML sépare le contenu de la navigation. CSS peut masquer .ne-pas-imprimer lors de l'impression.",
        "Crée une page de rapport avec une navigation identifiée par une classe destinée à être masquée à l'impression.",
        """<nav class="ne-pas-imprimer">Menu</nav>
<main><h1>Rapport</h1><p>Contenu à imprimer.</p></main>""",
        "Quelle technologie gère principalement la mise en page spécifique à l'impression ?",
        listOf("CSS avec @media print", "HTML seul", "SQL", "JSON"), 0,
        "CSS avec @media print adapte la présentation pour l'impression."
    ),

    htmlLesson(
        "html-i-064", "Construire une page multilingue",
        "Structurer un document avec plusieurs langues.",
        "L'attribut lang permet de déclarer la langue principale du document et celle de passages particuliers. Les moteurs et technologies d'assistance peuvent ainsi interpréter correctement le contenu.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Site multilingue</title>
</head>
<body>
  <h1>Bienvenue</h1>
  <p lang="en">Welcome to our website.</p>
  <p lang="fr">Bienvenue sur notre site.</p>
</body>
</html>""",
        "html lang=fr définit la langue principale. Le paragraphe anglais possède son propre lang=en.",
        "Crée une page principalement en français contenant un message en anglais et un message en chinois.",
        """<!DOCTYPE html>
<html lang="fr">
<head><meta charset="UTF-8"><title>Langues</title></head>
<body>
<h1>Bienvenue</h1>
<p lang="en">Welcome!</p>
<p lang="zh">欢迎！</p>
</body>
</html>""",
        "Quel attribut déclare la langue d'un passage ?",
        listOf("lang", "dir", "charset", "hreflang"), 0,
        "lang indique la langue du texte d'un élément."
    ),

    htmlLesson(
        "html-i-065", "Projet final : mini-site HTML intermédiaire",
        "Assembler les compétences intermédiaires dans un mini-site.",
        "Un mini-site professionnel doit avoir une structure sémantique, des liens utiles, des images décrites, des tableaux structurés et des formulaires accessibles. Les médias doivent avoir des solutions de remplacement et les ressources doivent être correctement déclarées.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Centre de formation</title>
<meta name="description" content="Découvrez nos formations web.">
</head>
<body>
<header><h1>Centre de formation</h1></header>
<nav aria-label="Navigation principale">
<a href="#cours">Cours</a>
<a href="#contact">Contact</a>
</nav>
<main>
<section id="cours">
<h2>Nos cours</h2>
<article>
<h3>HTML intermédiaire</h3>
<p>Apprenez à structurer des pages accessibles.</p>
<figure>
<img src="html.jpg" alt="Exemple de code HTML">
<figcaption>Apprentissage du HTML.</figcaption>
</figure>
</article>
</section>
<section id="contact">
<h2>Inscription</h2>
<form action="/inscription" method="post">
<label for="email">E-mail</label>
<input id="email" name="email" type="email" required>
<button type="submit">Envoyer</button>
</form>
</section>
</main>
<footer>© Centre de formation</footer>
</body>
</html>""",
        "Le projet utilise les métadonnées, la navigation, main, section, article, figure, figcaption et un formulaire accessible. Le serveur doit traiter et valider les données envoyées.",
        "Réalise un mini-site de formation avec un en-tête, un menu, deux cours, une image avec description, un tableau des horaires et un formulaire d'inscription avec e-mail obligatoire.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Formations web</title>
<meta name="description" content="Nos cours de programmation.">
</head>
<body>
<header><h1>Formations web</h1></header>
<nav aria-label="Navigation principale">
<a href="#cours">Cours</a>
<a href="#horaires">Horaires</a>
<a href="#inscription">Inscription</a>
</nav>
<main>
<section id="cours">
<h2>Nos cours</h2>
<article><h3>HTML</h3><p>Structure des pages.</p></article>
<article><h3>CSS</h3><p>Style des pages.</p></article>
<figure>
<img src="formation.jpg" alt="Étudiant apprenant le développement web">
<figcaption>Apprendre le développement web.</figcaption>
</figure>
</section>
<section id="horaires">
<h2>Horaires</h2>
<table>
<thead><tr><th scope="col">Cours</th><th scope="col">Heure</th></tr></thead>
<tbody>
<tr><th scope="row">HTML</th><td>09:00</td></tr>
<tr><th scope="row">CSS</th><td>11:00</td></tr>
</tbody>
</table>
</section>
<section id="inscription">
<h2>Inscription</h2>
<form action="/inscription" method="post">
<label for="email">E-mail</label>
<input id="email" name="email" type="email" required>
<button type="submit">S'inscrire</button>
</form>
</section>
</main>
<footer>© 2026 Formations web</footer>
</body>
</html>""",
        "Quel élément contient le contenu principal unique du mini-site ?",
        listOf("main", "nav", "footer", "head"), 0,
        "main identifie le contenu principal de la page."
    )
)
