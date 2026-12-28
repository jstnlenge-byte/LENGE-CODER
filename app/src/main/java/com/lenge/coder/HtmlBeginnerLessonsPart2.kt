package com.lenge.coder

fun htmlBeginnerLessonsPart2(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-b-026",
        "Attribut required",
        "Rendre un champ obligatoire dans un formulaire.",
        "L'attribut required empêche l'envoi d'un formulaire lorsque le champ concerné est vide. Il fonctionne avec plusieurs types de champs.",
        """<form>
    <label for="email">Email :</label>
    <input type="email" id="email" required>
    <button type="submit">Envoyer</button>
</form>""",
        "L'attribut required indique au navigateur que le champ email doit être rempli avant l'envoi.",
        "Crée un formulaire contenant un champ nom obligatoire.",
        """<form>
    <label for="nom">Nom :</label>
    <input type="text" id="nom" required>
    <button type="submit">Envoyer</button>
</form>""",
        "À quoi sert l'attribut required ?",
        listOf("À rendre un champ obligatoire", "À cacher un champ", "À changer sa couleur"),
        0,
        "required oblige l'utilisateur à remplir le champ avant l'envoi."
    ),

    htmlLesson(
        "html-b-027",
        "Attribut placeholder",
        "Afficher une indication dans un champ.",
        "placeholder affiche un texte indicatif dans un champ vide. Ce texte disparaît lorsque l'utilisateur commence à saisir.",
        """<input type="text" placeholder="Entrez votre prénom">""",
        "Le navigateur affiche Entrez votre prénom tant que le champ est vide.",
        "Crée un champ email avec une indication.",
        """<input type="email" placeholder="Votre adresse email">""",
        "Quel est le rôle de placeholder ?",
        listOf("Afficher une indication", "Valider un formulaire", "Créer un bouton"),
        0,
        "placeholder affiche une indication temporaire dans le champ."
    ),

    htmlLesson(
        "html-b-028",
        "Attribut value",
        "Définir une valeur initiale dans un champ.",
        "L'attribut value donne une valeur initiale à un élément de formulaire. L'utilisateur peut généralement la modifier.",
        """<input type="text" value="Justin">""",
        "Le champ contient déjà le texte Justin au chargement de la page.",
        "Crée un champ contenant initialement le mot LENGE.",
        """<input type="text" value="LENGE">""",
        "À quoi sert value dans un input ?",
        listOf("Définir une valeur", "Ajouter une image", "Créer un lien"),
        0,
        "value définit la valeur initiale du champ."
    ),

    htmlLesson(
        "html-b-029",
        "Attribut minlength et maxlength",
        "Limiter la longueur d'un texte saisi.",
        "minlength définit le nombre minimal de caractères et maxlength le nombre maximal. Ces attributs permettent de contrôler la longueur d'une saisie.",
        """<input type="text" minlength="3" maxlength="12">""",
        "Le texte doit contenir au moins 3 caractères et ne peut pas dépasser 12 caractères.",
        "Crée un champ mot de passe avec une longueur comprise entre 8 et 20 caractères.",
        """<input type="password" minlength="8" maxlength="20">""",
        "Quel attribut fixe le nombre maximal de caractères ?",
        listOf("maxlength", "minlength", "required"),
        0,
        "maxlength fixe le nombre maximal de caractères."
    ),

    htmlLesson(
        "html-b-030",
        "Attribut min et max",
        "Définir des limites numériques.",
        "Les attributs min et max définissent respectivement une valeur minimale et maximale pour les champs numériques ou certaines dates.",
        """<input type="number" min="1" max="100">""",
        "Le navigateur connaît les limites autorisées : de 1 à 100.",
        "Crée un champ pour saisir un âge entre 18 et 60 ans.",
        """<input type="number" min="18" max="60">""",
        "Quel attribut définit la limite supérieure ?",
        listOf("max", "min", "value"),
        0,
        "max définit la valeur maximale autorisée."
    ),

    htmlLesson(
        "html-b-031",
        "Attribut pattern",
        "Contrôler le format d'une saisie.",
        "pattern permet de définir une expression régulière que la valeur saisie doit respecter. Il est utile pour contrôler certains formats de texte.",
        """<form>
    <input type="text" pattern="[A-Za-z]{3,10}" required>
    <button type="submit">Valider</button>
</form>""",
        "L'expression demande entre 3 et 10 lettres sans chiffres ni espaces.",
        "Crée un champ qui accepte exactement 5 chiffres.",
        """<input type="text" pattern="[0-9]{5}" required>""",
        "Quel attribut permet d'imposer un format à la saisie ?",
        listOf("pattern", "placeholder", "title"),
        0,
        "pattern définit un format que la valeur doit respecter."
    ),

    htmlLesson(
        "html-b-032",
        "Attribut autocomplete",
        "Autoriser les suggestions automatiques du navigateur.",
        "autocomplete indique au navigateur s'il peut proposer ou remplir automatiquement certaines informations. Des valeurs comme name, email et street-address sont courantes.",
        """<input type="email" name="email" autocomplete="email">""",
        "Le navigateur peut proposer une adresse email déjà enregistrée.",
        "Crée un champ nom avec autocomplete adapté.",
        """<input type="text" name="name" autocomplete="name">""",
        "À quoi sert autocomplete ?",
        listOf("À faciliter le remplissage", "À supprimer le formulaire", "À ajouter une vidéo"),
        0,
        "autocomplete aide le navigateur à remplir les champs."
    ),

    htmlLesson(
        "html-b-033",
        "Attribut disabled",
        "Désactiver un champ de formulaire.",
        "disabled rend un champ inactif. L'utilisateur ne peut pas le modifier et sa valeur n'est normalement pas envoyée avec le formulaire.",
        """<input type="text" value="Indisponible" disabled>""",
        "Le champ est affiché mais l'utilisateur ne peut pas interagir avec lui.",
        "Crée un bouton désactivé.",
        """<button type="button" disabled>Indisponible</button>""",
        "Que fait disabled ?",
        listOf("Désactive un élément", "Le rend obligatoire", "Le transforme en lien"),
        0,
        "disabled empêche l'interaction avec l'élément."
    ),

    htmlLesson(
        "html-b-034",
        "Attribut readonly",
        "Afficher un champ que l'utilisateur ne peut pas modifier.",
        "readonly rend un champ de saisie non modifiable tout en permettant généralement sa sélection et l'envoi de sa valeur.",
        """<input type="text" value="LENGE CODER" readonly>""",
        "Le texte reste visible et sélectionnable, mais il ne peut pas être modifié.",
        "Crée un champ email en lecture seule.",
        """<input type="email" value="contact@example.com" readonly>""",
        "Quelle différence essentielle existe entre readonly et disabled ?",
        listOf("readonly conserve normalement l'envoi de la valeur", "Ils sont identiques", "readonly cache le champ"),
        0,
        "Un champ readonly reste généralement envoyé avec le formulaire, contrairement à un champ disabled."
    ),

    htmlLesson(
        "html-b-035",
        "Grouper les options avec optgroup",
        "Organiser les choix d'une liste déroulante.",
        "optgroup permet de regrouper plusieurs options dans un select sous une même catégorie. Son attribut label donne le nom du groupe.",
        """<select>
    <optgroup label="Programmation">
        <option>Python</option>
        <option>Java</option>
    </optgroup>
    <optgroup label="Web">
        <option>HTML</option>
        <option>CSS</option>
    </optgroup>
</select>""",
        "Les options sont organisées en deux catégories : Programmation et Web.",
        "Crée une liste avec un groupe Langages web contenant HTML et JavaScript.",
        """<select>
    <optgroup label="Langages web">
        <option>HTML</option>
        <option>JavaScript</option>
    </optgroup>
</select>""",
        "Quel élément regroupe les options d'un select ?",
        listOf("optgroup", "fieldset", "datalist"),
        0,
        "optgroup rassemble les options sous une catégorie."
    ),

    htmlLesson(
        "html-b-036",
        "Élément fieldset",
        "Regrouper des champs liés dans un formulaire.",
        "fieldset crée un cadre qui rassemble des champs ayant un rapport entre eux. Il améliore l'organisation et la compréhension du formulaire.",
        """<fieldset>
    <input type="text" placeholder="Nom">
    <input type="email" placeholder="Email">
</fieldset>""",
        "Les deux champs sont réunis dans un même groupe visuel.",
        "Crée un fieldset contenant un champ téléphone.",
        """<fieldset>
    <input type="tel" placeholder="Téléphone">
</fieldset>""",
        "À quoi sert fieldset ?",
        listOf("À regrouper des champs", "À créer une image", "À afficher une vidéo"),
        0,
        "fieldset regroupe des éléments liés d'un formulaire."
    ),

    htmlLesson(
        "html-b-037",
        "Élément legend",
        "Donner un titre à un groupe de champs.",
        "legend définit une légende pour un élément fieldset. Il explique le sujet des champs regroupés.",
        """<fieldset>
    <legend>Informations personnelles</legend>
    <input type="text" placeholder="Nom">
</fieldset>""",
        "La légende Informations personnelles décrit le groupe de champs.",
        "Ajoute une légende Informations de connexion à un fieldset contenant un champ email.",
        """<fieldset>
    <legend>Informations de connexion</legend>
    <input type="email" placeholder="Email">
</fieldset>""",
        "Quel élément donne un titre à fieldset ?",
        listOf("legend", "label", "caption"),
        0,
        "legend fournit la légende d'un fieldset."
    ),

    htmlLesson(
        "html-b-038",
        "Élément datalist",
        "Proposer des suggestions de saisie.",
        "datalist fournit une liste de suggestions à un champ input. L'attribut list de input doit correspondre à l'id du datalist.",
        """<input list="langages" name="langage">
<datalist id="langages">
    <option value="Python">
    <option value="Java">
    <option value="Kotlin">
</datalist>""",
        "Lorsque l'utilisateur saisit un langage, le navigateur peut lui proposer les valeurs disponibles.",
        "Crée une liste de suggestions contenant HTML et CSS.",
        """<input list="web" name="langage">
<datalist id="web">
    <option value="HTML">
    <option value="CSS">
</datalist>""",
        "Quel attribut relie input à datalist ?",
        listOf("list", "for", "href"),
        0,
        "L'attribut list de input référence l'id du datalist."
    ),

    htmlLesson(
        "html-b-039",
        "Élément progress",
        "Afficher l'avancement d'une tâche.",
        "progress représente la progression d'une tâche. L'attribut value indique la progression actuelle et max la valeur totale.",
        """<progress value="60" max="100"></progress>""",
        "La progression représente 60 sur 100, soit 60 %.",
        "Affiche une progression de 25 sur 100.",
        """<progress value="25" max="100"></progress>""",
        "Quel élément HTML affiche une progression ?",
        listOf("progress", "meter", "section"),
        0,
        "progress représente l'avancement d'une tâche."
    ),

    htmlLesson(
        "html-b-040",
        "Élément meter",
        "Afficher une mesure dans une plage connue.",
        "meter représente une mesure comprise dans une plage définie, par exemple un niveau de stockage ou une note. Il ne remplace pas progress pour une tâche en cours.",
        """<meter min="0" max="100" value="75">75%</meter>""",
        "La mesure affichée est de 75 sur une plage de 0 à 100.",
        "Affiche un niveau de batterie de 40 sur 100.",
        """<meter min="0" max="100" value="40">40%</meter>""",
        "Quelle différence entre meter et progress ?",
        listOf("meter affiche une mesure, progress un avancement", "Ils affichent toujours la même chose", "meter crée un formulaire"),
        0,
        "meter représente une mesure dans une plage, tandis que progress représente une progression."
    ),

    htmlLesson(
        "html-b-041",
        "Éléments details et summary",
        "Créer une zone de contenu repliable.",
        "details crée un panneau interactif que l'utilisateur peut ouvrir ou fermer. summary fournit son titre visible.",
        """<details>
    <summary>En savoir plus</summary>
    <p>Bienvenue dans LENGE CODER.</p>
</details>""",
        "L'utilisateur clique sur En savoir plus pour afficher ou masquer le paragraphe.",
        "Crée une zone repliable intitulée À propos de Python.",
        """<details>
    <summary>À propos de Python</summary>
    <p>Python est un langage de programmation.</p>
</details>""",
        "Quel élément contient le titre visible du panneau ?",
        listOf("summary", "details", "aside"),
        0,
        "summary définit le titre interactif de details."
    ),

    htmlLesson(
        "html-b-042",
        "Élément header",
        "Créer l'en-tête d'une page ou d'une section.",
        "header représente un contenu introductif. Il peut contenir un logo, un titre, une description ou une navigation.",
        """<header>
    <h1>LENGE CODER</h1>
    <p>Learn, Code, Build</p>
</header>""",
        "L'en-tête présente le nom et le slogan du site.",
        "Crée un header contenant le titre Mon Portfolio.",
        """<header>
    <h1>Mon Portfolio</h1>
</header>""",
        "Quel est le rôle de header ?",
        listOf("Présenter un en-tête", "Afficher uniquement un tableau", "Créer une base de données"),
        0,
        "header contient un contenu introductif ou un en-tête."
    ),

    htmlLesson(
        "html-b-043",
        "Élément nav",
        "Créer une zone de navigation.",
        "nav représente une section contenant des liens de navigation importants. Il permet aux utilisateurs de se déplacer dans le site.",
        """<nav>
    <a href="index.html">Accueil</a>
    <a href="cours.html">Cours</a>
    <a href="contact.html">Contact</a>
</nav>""",
        "Les trois liens permettent d'accéder aux principales pages du site.",
        "Crée une navigation contenant Accueil et À propos.",
        """<nav>
    <a href="index.html">Accueil</a>
    <a href="about.html">À propos</a>
</nav>""",
        "Quel élément représente une zone de navigation ?",
        listOf("nav", "main", "footer"),
        0,
        "nav regroupe les liens de navigation."
    ),

    htmlLesson(
        "html-b-044",
        "Élément main",
        "Identifier le contenu principal d'une page.",
        "main représente le contenu dominant et unique d'une page. Une page ne doit normalement contenir qu'un seul main visible.",
        """<main>
    <h1>Bienvenue</h1>
    <p>Voici le contenu principal.</p>
</main>""",
        "Le contenu essentiel de la page est placé dans main.",
        "Crée un main contenant un titre Nos formations.",
        """<main>
    <h1>Nos formations</h1>
</main>""",
        "Que représente main ?",
        listOf("Le contenu principal", "Le pied de page", "Un menu secondaire"),
        0,
        "main identifie le contenu principal de la page."
    ),

    htmlLesson(
        "html-b-045",
        "Éléments section et article",
        "Organiser le contenu avec des sections et des articles.",
        "section regroupe un contenu autour d'un thème. article représente un contenu autonome pouvant être compris indépendamment, comme un article ou une publication.",
        """<section>
    <h2>Actualités</h2>
    <article>
        <h3>Nouveau cours Python</h3>
        <p>Découvrez notre nouveau cours.</p>
    </article>
</section>""",
        "section regroupe le thème Actualités et article contient une publication autonome.",
        "Crée une section Formations avec un article HTML.",
        """<section>
    <h2>Formations</h2>
    <article>
        <h3>HTML</h3>
        <p>Apprenez les bases du HTML.</p>
    </article>
</section>""",
        "Quel élément convient à une publication autonome ?",
        listOf("article", "br", "input"),
        0,
        "article représente un contenu autonome."
    ),

    htmlLesson(
        "html-b-046",
        "Éléments aside et footer",
        "Créer un contenu complémentaire et un pied de page.",
        "aside contient un contenu complémentaire lié au contenu principal. footer représente le pied de page d'une page ou d'une section.",
        """<aside>
    <h2>Conseil</h2>
    <p>Pratiquez chaque jour.</p>
</aside>
<footer>
    <p>© 2026 LENGE CODER</p>
</footer>""",
        "aside affiche un conseil complémentaire et footer présente les informations de fin de page.",
        "Crée un footer affichant Copyright LENGE TECHNOLOGIES.",
        """<footer>
    <p>Copyright LENGE TECHNOLOGIES</p>
</footer>""",
        "Quel élément représente le pied de page ?",
        listOf("footer", "aside", "header"),
        0,
        "footer représente le pied de page."
    ),

    htmlLesson(
        "html-b-047",
        "Éléments figure et figcaption",
        "Associer une image à sa légende.",
        "figure représente un contenu autonome comme une image, un schéma ou un extrait de code. figcaption fournit sa légende.",
        """<figure>
    <img src="logo.png" alt="Logo LENGE CODER">
    <figcaption>Logo officiel de LENGE CODER</figcaption>
</figure>""",
        "L'image et sa légende sont regroupées dans figure.",
        "Crée une figure avec une image nommée ordinateur.jpg et une légende Mon ordinateur.",
        """<figure>
    <img src="ordinateur.jpg" alt="Ordinateur">
    <figcaption>Mon ordinateur</figcaption>
</figure>""",
        "Quel élément fournit la légende d'une figure ?",
        listOf("figcaption", "caption", "label"),
        0,
        "figcaption fournit la légende de figure."
    ),

    htmlLesson(
        "html-b-048",
        "Élément time",
        "Représenter une date ou une heure.",
        "time représente une date ou une heure. datetime permet de fournir une valeur lisible par les machines dans un format adapté.",
        """<time datetime="2026-12-27">27 décembre 2026</time>""",
        "Le texte visible est la date en français et datetime fournit sa représentation normalisée.",
        "Écris une date du 1er janvier 2027 avec datetime.",
        """<time datetime="2027-01-01">1er janvier 2027</time>""",
        "Quel attribut fournit la date normalisée ?",
        listOf("datetime", "date", "value"),
        0,
        "datetime fournit la valeur de date ou d'heure destinée aux machines."
    ),

    htmlLesson(
        "html-b-049",
        "Éléments code et pre",
        "Présenter du code informatique dans une page.",
        "code représente un fragment de code informatique. pre conserve les espaces et les retours à la ligne. Ils sont souvent utilisés ensemble.",
        """<pre><code>
print("Bonjour LENGE CODER")
</code></pre>""",
        "pre conserve la mise en forme du code et code indique qu'il s'agit de code informatique.",
        "Affiche une instruction Python print dans un bloc de code.",
        """<pre><code>print("Hello World")</code></pre>""",
        "Quel élément conserve les espaces et retours à la ligne ?",
        listOf("pre", "code", "strong"),
        0,
        "pre conserve les espaces et les retours à la ligne."
    ),

    htmlLesson(
        "html-b-050",
        "Éléments kbd et samp",
        "Présenter une touche clavier et une sortie de programme.",
        "kbd représente une saisie utilisateur au clavier. samp représente un exemple de sortie produite par un programme.",
        """<p>Appuyez sur <kbd>Ctrl</kbd> + <kbd>S</kbd>.</p>
<p>Résultat : <samp>Fichier enregistré</samp></p>""",
        "kbd identifie les touches à presser et samp identifie le message de sortie.",
        "Écris une phrase demandant d'appuyer sur Entrée et affiche une sortie OK.",
        """<p>Appuyez sur <kbd>Entrée</kbd>.</p>
<p><samp>OK</samp></p>""",
        "Quel élément représente une saisie clavier ?",
        listOf("kbd", "samp", "pre"),
        0,
        "kbd représente une entrée clavier et samp une sortie de programme."
    )

)
