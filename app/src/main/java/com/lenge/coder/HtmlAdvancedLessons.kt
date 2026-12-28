package com.lenge.coder

private fun htmlAdvancedLesson(
    id: String,
    title: String,
    objective: String,
    explanation: String,
    code: String,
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
        exampleCode = code,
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

fun htmlAdvancedLessons(): List<LearningLesson> = listOf(

htmlAdvancedLesson("html-a-001","Architecture d'une page HTML complexe","Organiser une page en zones cohérentes.","Une page complexe doit séparer l'en-tête, la navigation, le contenu principal et le pied de page. Les éléments sémantiques facilitent la maintenance et l'accessibilité.","""<body>
<header><h1>Mon portail</h1></header>
<nav aria-label="Navigation principale"><a href="/">Accueil</a></nav>
<main><section><h2>Actualités</h2><article>Une nouvelle.</article></section></main>
<footer>© 2026</footer>
</body>""","header présente le site, nav regroupe les liens, main contient le contenu central, section organise un thème et article représente un contenu autonome.","Construis une page avec header, nav, main, deux sections et footer.","Réunis les zones dans body : header avec le titre, nav avec les liens, main avec deux sections et footer avec les informations légales.","Quel élément contient le contenu principal unique de la page ?",listOf("main","footer","aside"),0,"main désigne le contenu principal de la page."),

htmlAdvancedLesson("html-a-002","Sections et titres hiérarchiques","Construire une hiérarchie de titres logique.","Les titres h1 à h6 décrivent la structure du contenu. Choisis leur niveau selon la hiérarchie, pas selon leur apparence visuelle.","""<main>
<h1>Guide du développeur</h1>
<section><h2>HTML</h2><h3>Formulaires</h3></section>
<section><h2>CSS</h2></section>
</main>""","h1 représente le sujet principal, h2 les grandes parties et h3 une sous-partie de HTML.","Crée un titre principal, deux sections et une sous-section dans la première.","Utilise h1 pour Guide, h2 pour HTML et CSS, puis h3 pour Formulaires sous HTML.","Pourquoi choisir les niveaux de titres selon la structure ?",listOf("Pour exprimer la hiérarchie du contenu","Pour changer la couleur","Pour ajouter une animation"),0,"Les titres structurent le document pour les lecteurs et les technologies d'assistance."),

htmlAdvancedLesson("html-a-003","Éléments sémantiques et composants","Choisir des éléments adaptés au sens du contenu.","La sémantique décrit la fonction d'un contenu. Un bouton déclenche une action, un lien navigue, et une liste représente des éléments apparentés.","""<article>
<h2>Inscription</h2>
<p>Rejoignez notre communauté.</p>
<a href="/inscription">Créer un compte</a>
</article>""","article forme un bloc autonome. Le lien conduit vers une autre ressource.","Crée une carte d'actualité avec titre, paragraphe et lien.","Utilise article, h2, p et a avec une destination réelle.","Quel élément convient à une navigation vers une autre page ?",listOf("a","button sans action","span"),0,"Un lien a sert à naviguer vers une ressource."),

htmlAdvancedLesson("html-a-004","Attributs data-*","Associer des données personnalisées aux éléments.","Les attributs data-* stockent de petites informations liées à un élément. JavaScript peut les lire via dataset. Ils ne remplacent pas une base de données.","""<button data-product-id="42" data-category="livres">Voir</button>
<script>
const b = document.querySelector("button");
console.log(b.dataset.productId);
</script>""","data-product-id devient dataset.productId en JavaScript, selon la conversion camelCase.","Ajoute data-price à un élément et affiche sa valeur avec dataset.","Écris data-price=\"19.99\", sélectionne l'élément puis lis element.dataset.price.","Comment lit-on data-product-id avec dataset ?",listOf("dataset.productId","dataset.data-product-id","getData.productId"),0,"Les tirets sont convertis en camelCase dans dataset."),

htmlAdvancedLesson("html-a-005","Attributs globaux et dir","Gérer les propriétés communes des éléments.","id, class, title, lang, dir, hidden et tabindex sont des attributs globaux. Utilise lang et dir pour préciser la langue et le sens du texte.","""<html lang="fr">
<body>
<p dir="ltr">Texte français</p>
<p lang="ar" dir="rtl">مرحبا</p>
</body>
</html>""","Le premier paragraphe est gauche-droite. Le second indique une langue et une direction droite-gauche.","Ajoute un paragraphe arabe avec lang et dir corrects.","Utilise p lang=\"ar\" dir=\"rtl\" pour le contenu arabe.","Quel attribut définit le sens d'écriture ?",listOf("dir","title","class"),0,"dir indique la direction du texte."),

htmlAdvancedLesson("html-a-006","Chargement différé des images","Améliorer le chargement des pages longues.","loading=\"lazy\" demande au navigateur de différer le chargement d'une image située hors de la zone visible. Ne l'applique généralement pas à l'image principale visible immédiatement.","""<img src="galerie/photo.jpg" alt="Montagne au lever du soleil" loading="lazy" width="800" height="500">""","Le navigateur peut attendre que l'image approche de la fenêtre avant de la télécharger. width et height limitent les déplacements de mise en page.","Ajoute trois images de galerie avec chargement différé et textes alternatifs.","Chaque image reçoit src, alt, width, height et loading=\"lazy\".","Quel attribut active le chargement différé ?",listOf("loading=\"lazy\"","defer-image","async=\"lazy\""),0,"loading=\"lazy\" est la valeur prévue pour le chargement différé des images."),

htmlAdvancedLesson("html-a-007","Images responsives avec srcset","Proposer plusieurs tailles d'une même image.","srcset permet au navigateur de choisir une image selon la largeur ou la densité de l'écran. sizes décrit la largeur prévue de l'image dans la mise en page.","""<img src="photo-800.jpg"
srcset="photo-400.jpg 400w, photo-800.jpg 800w, photo-1200.jpg 1200w"
sizes="(max-width: 600px) 100vw, 800px"
alt="Paysage">""","Les descripteurs 400w, 800w et 1200w indiquent les largeurs intrinsèques des fichiers.","Prépare une image avec trois variantes adaptées aux écrans.","Déclare les trois fichiers dans srcset et indique dans sizes que l'image occupe toute la largeur sous 600 pixels.","À quoi sert srcset ?",listOf("À proposer plusieurs sources d'image","À créer une vidéo","À modifier le texte alternatif"),0,"srcset permet au navigateur de sélectionner une variante adaptée."),

htmlAdvancedLesson("html-a-008","Élément picture et formats modernes","Servir des formats ou cadrages alternatifs.","picture permet de proposer plusieurs sources avec source et media ou type. L'élément img reste nécessaire comme solution de repli.","""<picture>
<source srcset="image.avif" type="image/avif">
<source srcset="image.webp" type="image/webp">
<img src="image.jpg" alt="Architecture moderne">
</picture>""","Le navigateur choisit le premier format compatible, sinon utilise l'image jpg.","Ajoute une source WebP et une image de repli JPEG.","Place source type=\"image/webp\" avant img avec src jpg et alt descriptif.","Quel élément sert de repli dans picture ?",listOf("img","source","figure"),0,"img fournit l'image de repli et son texte alternatif."),

htmlAdvancedLesson("html-a-009","Accessibilité des images complexes","Décrire une image informative avec précision.","Une image informative doit avoir un texte alternatif utile. Pour un graphique complexe, ajoute une description détaillée dans le contenu adjacent ou une page liée.","""<figure>
<img src="ventes.png" alt="Graphique des ventes : progression de janvier à juin">
<figcaption>Les ventes augmentent chaque mois.</figcaption>
</figure>""","alt donne une synthèse utile. figcaption fournit une légende visible.","Crée une figure contenant un graphique et une légende qui explique sa tendance.","Utilise figure, img avec alt synthétique et figcaption avec la conclusion détaillée.","Une image purement décorative doit généralement avoir quel alt ?",listOf("alt vide","un long paragraphe","aucun attribut alt"),0,"alt=\"\" permet aux lecteurs d'écran d'ignorer une image décorative."),

htmlAdvancedLesson("html-a-010","Audio avec plusieurs sources","Intégrer un fichier audio avec solution de repli.","L'élément audio peut contenir plusieurs source. Le navigateur choisit un format compatible. Ajoute des commandes natives et un texte de repli.","""<audio controls>
<source src="cours.ogg" type="audio/ogg">
<source src="cours.mp3" type="audio/mpeg">
Votre navigateur ne prend pas en charge audio.
</audio>""","controls affiche les commandes. Les sources sont essayées selon leur compatibilité.","Intègre un podcast avec deux formats et des commandes.","Utilise audio controls, deux source avec types MIME, puis un message de repli.","Quel attribut affiche les commandes audio natives ?",listOf("controls","autoplay","muted"),0,"controls affiche les commandes de lecture."),

htmlAdvancedLesson("html-a-011","Vidéo et sous-titres","Rendre une vidéo accessible.","video accepte plusieurs sources. track ajoute des pistes de sous-titres ou descriptions. Les sous-titres améliorent l'accès au contenu audio.","""<video controls width="640" poster="couverture.jpg">
<source src="formation.mp4" type="video/mp4">
<track src="fr.vtt" kind="subtitles" srclang="fr" label="Français" default>
</video>""","poster affiche une couverture. track relie un fichier WebVTT de sous-titres français.","Ajoute une piste de sous-titres anglais à la vidéo.","Ajoute track avec kind=\"subtitles\", srclang=\"en\", label=\"English\" et un fichier .vtt valide.","Quel format de fichier est utilisé pour les pistes de sous-titres WebVTT ?",listOf(".vtt",".mp3",".css"),0,"Les pistes de texte temporisées utilisent généralement WebVTT."),

htmlAdvancedLesson("html-a-012","Intégration iframe sécurisée","Intégrer une ressource externe avec prudence.","iframe incorpore une autre page. Limite les permissions avec sandbox et n'autorise que les capacités indispensables. Donne un titre explicite.","""<iframe src="https://example.com"
title="Documentation externe"
sandbox="allow-scripts"
loading="lazy"></iframe>""","title décrit le contenu intégré. sandbox restreint les capacités du document incorporé.","Intègre une page externe avec un titre et sandbox sans permission superflue.","Ajoute un iframe avec src, title, sandbox et loading=\"lazy\". N'ajoute aucune permission si elle n'est pas nécessaire.","Quel attribut restreint les capacités d'un iframe ?",listOf("sandbox","alt","poster"),0,"sandbox applique des restrictions au document intégré."),

htmlAdvancedLesson("html-a-013","Liens externes et sécurité","Réduire les risques liés aux nouveaux onglets.","Lorsqu'un lien ouvre un nouvel onglet avec target=\"_blank\", indique rel=\"noopener\". Ajoute noreferrer si tu souhaites aussi limiter l'envoi de l'en-tête référent.","""<a href="https://example.com"
target="_blank" rel="noopener noreferrer">Site externe</a>""","target demande un nouvel onglet. rel définit les relations et protections associées.","Crée un lien externe qui s'ouvre dans un nouvel onglet de façon sécurisée.","Utilise target=\"_blank\" et rel=\"noopener noreferrer\".","Quel attribut précise la relation de sécurité du lien ?",listOf("rel","name","download"),0,"rel noopener empêche l'accès à window.opener."),

htmlAdvancedLesson("html-a-014","Navigation par ancres","Créer une navigation interne robuste.","Une ancre relie un lien à un élément portant un id. Les identifiants doivent être uniques dans le document.","""<nav aria-label="Sommaire">
<a href="#contact">Contact</a>
</nav>
<section id="contact"><h2>Contact</h2></section>""","Le fragment #contact cible l'élément dont id vaut contact.","Crée un sommaire qui pointe vers trois sections distinctes.","Définis trois id uniques et trois liens href correspondants.","Quel attribut reçoit la cible d'une ancre ?",listOf("id","class","src"),0,"Le fragment d'URL cible un id unique."),

htmlAdvancedLesson("html-a-015","Métadonnées Open Graph","Préparer l'aperçu de partage social.","Les métadonnées Open Graph décrivent une page lors de son partage sur certaines plateformes. Elles se placent dans head et ne remplacent pas le titre et la description standards.","""<head>
<title>Mon cours HTML</title>
<meta property="og:title" content="Apprendre HTML">
<meta property="og:description" content="Un cours pratique.">
<meta property="og:image" content="https://example.com/apercu.jpg">
<meta property="og:type" content="website">
</head>""","og:title, og:description et og:image définissent les informations de l'aperçu.","Ajoute les métadonnées Open Graph à une page de cours.","Place les balises meta dans head avec titre, description, image absolue et type website.","Où place-t-on les métadonnées Open Graph ?",listOf("Dans head","Dans footer","Dans un bouton"),0,"Les métadonnées de partage appartiennent à head."),

htmlAdvancedLesson("html-a-016","Données structurées JSON-LD","Décrire une ressource pour les moteurs et services.","JSON-LD permet d'ajouter des données structurées dans un script de type application/ld+json. Les propriétés doivent respecter le vocabulaire choisi.","""<script type="application/ld+json">
{
  "@context": "https://schema.org",
  "@type": "Course",
  "name": "HTML avancé",
  "description": "Formation pratique"
}
</script>""","Le script contient un objet JSON. Course indique le type de ressource décrite.","Ajoute un cours avec son nom et sa description en JSON-LD.","Utilise @context schema.org, @type Course, name et description dans un script dédié.","Quel type de script est utilisé pour JSON-LD ?",listOf("application/ld+json","text/css","application/sql"),0,"Le type MIME application/ld+json identifie les données JSON-LD."),

htmlAdvancedLesson("html-a-017","Formulaires structurés avec fieldset","Regrouper les champs d'un formulaire.","fieldset regroupe des contrôles liés et legend donne un nom au groupe. Cela rend les formulaires longs plus compréhensibles.","""<form>
<fieldset>
<legend>Coordonnées</legend>
<label for="email">E-mail</label>
<input id="email" type="email" name="email">
</fieldset>
</form>""","legend est le titre du groupe. label associe un texte au champ par son id.","Crée deux groupes : identité et coordonnées.","Chaque fieldset contient une legend et les contrôles correspondants avec labels explicites.","Quel élément nomme un fieldset ?",listOf("legend","caption","summary"),0,"legend fournit la légende du groupe de champs."),

htmlAdvancedLesson("html-a-018","Validation native des formulaires","Utiliser les contraintes HTML intégrées.","required, type, min, max, minlength, maxlength et pattern permettent au navigateur de vérifier des valeurs avant l'envoi. Le serveur doit toujours revérifier les données.","""<form>
<label for="age">Âge</label>
<input id="age" name="age" type="number" min="18" max="99" required>
<button type="submit">Envoyer</button>
</form>""","Le navigateur refuse les valeurs absentes ou hors limites, mais la validation côté serveur reste indispensable.","Crée un champ de code postal obligatoire de cinq chiffres.","Utilise type text, required, minlength=\"5\", maxlength=\"5\" et pattern=\"[0-9]{5}\".","La validation HTML remplace-t-elle la validation serveur ?",listOf("Non","Oui toujours","Seulement sur mobile"),0,"Les données envoyées peuvent être modifiées ; le serveur doit les contrôler."),

htmlAdvancedLesson("html-a-019","Attribut pattern et expressions régulières","Définir un format de saisie.","pattern applique une expression régulière à la valeur d'un champ. Le message d'erreur doit être expliqué à l'utilisateur avec des instructions visibles.","""<label for="code">Code étudiant</label>
<input id="code" name="code" pattern="[A-Z]{2}[0-9]{4}" required>
<p>Format attendu : deux lettres majuscules suivies de quatre chiffres.</p>""","[A-Z]{2} attend deux lettres majuscules et [0-9]{4} quatre chiffres.","Crée un champ pour un identifiant de trois lettres puis trois chiffres.","Utilise pattern=\"[A-Z]{3}[0-9]{3}\" et un texte d'aide clair.","Que signifie {4} dans cette expression régulière ?",listOf("Répéter quatre fois","Quatre alternatives","Quatre caractères quelconques"),0,"Le quantificateur {4} impose exactement quatre répétitions."),

htmlAdvancedLesson("html-a-020","Autocomplete et saisie utilisateur","Faciliter la saisie sans sacrifier la confidentialité.","autocomplete indique le type d'information attendu. Utilise les valeurs normalisées comme name, email, street-address et postal-code.","""<label for="email">Adresse e-mail</label>
<input id="email" name="email" type="email" autocomplete="email">
<label for="postal">Code postal</label>
<input id="postal" name="postal" autocomplete="postal-code">""","Le navigateur peut proposer les informations enregistrées correspondant à ces catégories.","Ajoute les champs prénom, nom et téléphone avec autocomplete adapté.","Utilise given-name, family-name et tel dans les trois champs.","Quelle valeur autocomplete correspond à une adresse e-mail ?",listOf("email","mailbox","address-email"),0,"email est la valeur normalisée pour une adresse électronique."),

htmlAdvancedLesson("html-a-021","Formulaires multi-étapes","Structurer un long formulaire en étapes.","HTML fournit fieldset, legend et des boutons pour structurer les étapes. Le changement d'étape nécessite une logique JavaScript et la conservation des valeurs.","""<form>
<fieldset>
<legend>Étape 1 : identité</legend>
<label for="nom">Nom</label>
<input id="nom" name="nom" required>
</fieldset>
<button type="button">Continuer</button>
</form>""","Le bouton type button n'envoie pas le formulaire. JavaScript pourra afficher l'étape suivante.","Prépare une première étape contenant le nom et l'e-mail.","Groupe les champs dans fieldset avec legend et ajoute un bouton type button. Ajoute ensuite une logique JS pour changer d'étape.","Quel type de bouton évite l'envoi automatique du formulaire ?",listOf("button","submit","reset"),0,"type button n'envoie pas le formulaire."),

htmlAdvancedLesson("html-a-022","Association de champs hors formulaire","Associer un contrôle avec l'attribut form.","L'attribut form peut relier un contrôle à un formulaire situé ailleurs dans le document. Sa valeur doit correspondre à l'id du formulaire.","""<form id="commande">
<button type="submit">Commander</button>
</form>
<input form="commande" name="reference" value="CMD-10">""","L'input appartient au formulaire commande même s'il est placé hors de ses balises.","Crée un formulaire et un champ externe qui lui appartient.","Donne id=\"profil\" au formulaire et form=\"profil\" au champ externe.","Quel attribut relie un contrôle à un formulaire par son id ?",listOf("form","for","fieldset"),0,"L'attribut form associe le contrôle à un formulaire identifié."),

htmlAdvancedLesson("html-a-023","Boutons et types de soumission","Éviter les soumissions involontaires.","Dans un formulaire, un button sans type peut se comporter comme un bouton de soumission. Précise toujours submit, button ou reset selon l'action.","""<form>
<button type="submit">Enregistrer</button>
<button type="button">Aperçu</button>
<button type="reset">Effacer</button>
</form>""","submit envoie, button déclenche une action personnalisée et reset réinitialise les champs.","Ajoute un bouton pour prévisualiser sans envoyer le formulaire.","Utilise type=\"button\" pour Aperçu et réserve submit à Enregistrer.","Quel type sert à une action JavaScript sans soumission ?",listOf("button","submit","reset"),0,"button ne déclenche pas la soumission par défaut."),

htmlAdvancedLesson("html-a-024","Élément output","Présenter le résultat d'un calcul de formulaire.","output représente le résultat d'un calcul. L'attribut for peut référencer les champs ayant servi au calcul.","""<form oninput="total.value = Number(prix.value) * Number(qte.value)">
<input id="prix" name="prix" type="number" value="10">
<input id="qte" name="qte" type="number" value="2">
<output name="total" for="prix qte">20</output>
</form>""","L'événement oninput recalcule le produit et met à jour output. Dans une application réelle, préfère une logique JavaScript séparée.","Crée un calcul de quantité multipliée par prix et affiche le total.","Déclare deux inputs numériques et un output nommé total ; relie-les avec une fonction JavaScript.","Quel élément affiche le résultat d'un calcul ?",listOf("output","result","meter"),0,"output est destiné à afficher le résultat d'un calcul."),

htmlAdvancedLesson("html-a-025","Datalist et suggestions","Proposer des valeurs sans imposer une liste fermée.","datalist fournit des suggestions à un input via l'attribut list. L'utilisateur peut généralement saisir une valeur différente des suggestions.","""<label for="ville">Ville</label>
<input id="ville" name="ville" list="villes">
<datalist id="villes">
<option value="Lusaka">
<option value="Kitwe">
<option value="Ndola">
</datalist>""","list référence l'id de datalist. Les options définissent les suggestions.","Ajoute une liste de suggestions de langages de programmation.","Associe input list=\"langages\" à datalist id=\"langages\" et ajoute Python, Java et Kotlin.","datalist impose-t-il exclusivement les choix proposés ?",listOf("Non","Oui","Seulement trois choix"),0,"datalist suggère des valeurs sans bloquer les autres saisies."),

htmlAdvancedLesson("html-a-026","Dialog natif","Créer une fenêtre de dialogue HTML.","dialog représente une boîte de dialogue. showModal() l'ouvre en mode modal via JavaScript. Ajoute un titre et un moyen clair de la fermer.","""<dialog id="confirmation">
<h2>Confirmer</h2>
<p>Voulez-vous continuer ?</p>
<button type="button" onclick="document.querySelector('#confirmation').close()">Fermer</button>
</dialog>
<button type="button" onclick="document.querySelector('#confirmation').showModal()">Ouvrir</button>""","showModal ouvre la fenêtre au-dessus du reste de la page. close la ferme.","Crée une boîte de dialogue de confirmation avec deux actions.","Utilise dialog avec un titre, un texte et des boutons qui appellent showModal et close.","Quelle méthode ouvre un dialog modal ?",listOf("showModal()","openDialog()","displayModal()"),0,"showModal() ouvre le dialog en mode modal."),

htmlAdvancedLesson("html-a-027","Template HTML","Définir un fragment réutilisable.","template contient du HTML qui n'est pas affiché immédiatement. JavaScript peut cloner son contenu pour créer des éléments répétitifs.","""<template id="carte">
<article class="carte"><h2></h2><p></p></article>
</template>
<div id="liste"></div>
<script>
const t = document.querySelector("#carte");
const clone = t.content.cloneNode(true);
clone.querySelector("h2").textContent = "Cours HTML";
clone.querySelector("p").textContent = "Niveau avancé";
document.querySelector("#liste").append(clone);
</script>""","content contient le fragment. cloneNode(true) copie ses descendants et append ajoute le clone à la page.","Crée un template de carte et clone-le pour afficher un cours.","Définis template avec h2 et p, clone son content, renseigne textContent et ajoute le fragment à un conteneur.","Comment accède-t-on au contenu d'un template ?",listOf("template.content","template.innerHTMLOnly","template.childrenHTML"),0,"La propriété content donne le DocumentFragment du template."),

htmlAdvancedLesson("html-a-028","Custom Elements","Créer un élément HTML personnalisé.","Les Custom Elements permettent de définir des balises propres à une application. Le nom doit contenir un tiret et la classe doit étendre HTMLElement.","""class CarteCours extends HTMLElement {
connectedCallback() {
this.innerHTML = "<strong>Cours disponible</strong>";
}
}
customElements.define("carte-cours", CarteCours);""","connectedCallback est appelé lorsque l'élément est connecté au document. Le nom carte-cours contient un tiret.","Crée un élément mon-message qui affiche un message de bienvenue.","Déclare une classe qui étend HTMLElement, ajoute connectedCallback puis appelle customElements.define.","Quel nom est valide pour un Custom Element ?",listOf("mon-message","message","MonMessage"),0,"Un nom personnalisé doit contenir un tiret."),

htmlAdvancedLesson("html-a-029","Shadow DOM","Isoler le DOM et les styles d'un composant.","Shadow DOM crée un arbre DOM encapsulé attaché à un élément. Les styles internes ne s'appliquent pas normalement au document extérieur.","""class BoiteInfo extends HTMLElement {
constructor() {
super();
const root = this.attachShadow({mode: "open"});
root.innerHTML = "<style>p{color:blue}</style><p>Information</p>";
}
}
customElements.define("boite-info", BoiteInfo);""","attachShadow crée la racine. Le mode open permet d'y accéder via shadowRoot.","Crée un composant avec un Shadow DOM et un paragraphe stylé.","Dans le constructeur, appelle attachShadow({mode:\"open\"}) puis ajoute style et contenu dans root.","Quelle méthode crée une racine Shadow DOM ?",listOf("attachShadow()","createShadow()","shadowRoot()"),0,"attachShadow() attache une racine Shadow DOM à l'élément."),

htmlAdvancedLesson("html-a-030","Slots dans les Web Components","Insérer du contenu fourni par l'utilisateur d'un composant.","slot définit un emplacement dans le Shadow DOM. Un élément fourni par l'appelant peut être projeté dans cet emplacement.","""class PanneauInfo extends HTMLElement {
constructor() {
super();
const root = this.attachShadow({mode:"open"});
root.innerHTML = "<section><slot name='titre'></slot><slot></slot></section>";
}
}
customElements.define("panneau-info", PanneauInfo);""","Le slot nommé titre reçoit un élément slot=\"titre\". Le slot sans nom reçoit le contenu par défaut.","Ajoute un slot nommé icone et un slot par défaut à un composant.","Déclare deux éléments slot dans le Shadow DOM puis fournis un enfant avec slot=\"icone\".","Quel attribut cible un slot nommé ?",listOf("slot","name sur l'enfant","id"),0,"L'attribut slot de l'enfant indique le slot nommé à utiliser."),

htmlAdvancedLesson("html-a-031","ARIA landmarks","Rendre les grandes zones de navigation compréhensibles.","Les rôles ARIA peuvent préciser la fonction de zones quand les éléments natifs ne suffisent pas. Préfère les éléments sémantiques natifs avant d'ajouter des rôles redondants.","""<header>...</header>
<nav aria-label="Navigation principale">...</nav>
<main>...</main>
<aside aria-label="Ressources complémentaires">...</aside>
<footer>...</footer>""","Les éléments natifs fournissent déjà des repères. aria-label distingue les zones répétées.","Crée deux zones nav et donne-leur des noms accessibles différents.","Utilise deux nav avec aria-label=\"Navigation principale\" et aria-label=\"Navigation du compte\".","Que faut-il privilégier lorsqu'un élément HTML natif exprime déjà le rôle ?",listOf("L'élément natif","Un rôle ARIA redondant","Un div sans nom"),0,"Les éléments natifs offrent souvent une sémantique plus robuste."),

htmlAdvancedLesson("html-a-032","ARIA labels et descriptions","Donner un nom accessible aux contrôles.","aria-label fournit un nom accessible lorsque le texte visible ne suffit pas. aria-describedby associe une description existante par son id.","""<label for="recherche">Rechercher</label>
<input id="recherche" aria-describedby="aide">
<p id="aide">Saisissez au moins trois caractères.</p>""","Le label nomme le champ. aria-describedby relie l'aide au champ.","Ajoute une description à un champ de mot de passe.","Crée un paragraphe d'aide avec id unique et référence-le via aria-describedby.","Quel attribut relie un contrôle à un texte explicatif ?",listOf("aria-describedby","aria-hidden","aria-live"),0,"aria-describedby référence un ou plusieurs éléments descriptifs."),

htmlAdvancedLesson("html-a-033","États ARIA dynamiques","Informer les technologies d'assistance des changements.","Les attributs comme aria-expanded, aria-pressed et aria-selected décrivent l'état actuel d'un composant. Ils doivent être mis à jour lorsque l'état change.","""<button aria-expanded="false" aria-controls="menu">Menu</button>
<ul id="menu" hidden><li><a href="/">Accueil</a></li></ul>""","aria-expanded indique si le panneau contrôlé est ouvert. JavaScript doit mettre à jour cet attribut et hidden ensemble.","Prépare un bouton accordéon avec aria-expanded et aria-controls.","Associe le bouton à un panneau par id. À l'ouverture, passe aria-expanded à true et retire hidden.","Que décrit aria-expanded ?",listOf("L'état ouvert ou fermé d'un contrôle","La langue du document","La taille du texte"),0,"aria-expanded communique l'état développé ou réduit."),

htmlAdvancedLesson("html-a-034","Régions aria-live","Annoncer les messages mis à jour.","aria-live indique qu'une région peut être annoncée lorsque son contenu change. Utilise polite pour une annonce non urgente et assertive avec prudence.","""<p id="etat" aria-live="polite" aria-atomic="true"></p>
<script>
document.querySelector("#etat").textContent = "Enregistrement terminé";
</script>""","Le texte ajouté à la région peut être annoncé sans déplacer le focus. aria-atomic demande l'annonce du bloc complet.","Crée une région pour annoncer le résultat d'un envoi de formulaire.","Ajoute un conteneur aria-live=\"polite\" et actualise son texte après la validation.","Quelle valeur convient généralement aux annonces non urgentes ?",listOf("polite","assertive","off obligatoire"),0,"polite annonce le changement sans interrompre inutilement l'utilisateur."),

htmlAdvancedLesson("html-a-035","Navigation clavier et tabindex","Rendre les interactions accessibles au clavier.","Les éléments interactifs natifs sont déjà accessibles au clavier. tabindex=\"0\" ajoute un élément au parcours naturel ; évite les valeurs positives qui perturbent l'ordre.","""<button type="button">Action</button>
<div tabindex="0">Zone consultable au clavier</div>""","Le bouton possède déjà un comportement clavier. tabindex zéro rend la zone focusable sans imposer un ordre artificiel.","Rends une zone informative focusable sans modifier l'ordre général.","Ajoute tabindex=\"0\" à la zone et conserve les boutons et liens natifs pour les actions.","Quelle valeur ajoute un élément au parcours clavier naturel ?",listOf("0","5","-2"),0,"tabindex zéro suit l'ordre naturel du document."),

htmlAdvancedLesson("html-a-036","Focus visible et ordre logique","Faciliter la navigation sans souris.","Les utilisateurs clavier doivent pouvoir voir l'élément qui possède le focus. Ne supprime pas outline sans fournir un indicateur équivalent.","""<a href="#contenu">Aller au contenu</a>
<style>
a:focus-visible, button:focus-visible {
outline: 3px solid #1769ff;
outline-offset: 3px;
}
</style>""","focus-visible applique un style lorsque le navigateur détecte une navigation nécessitant un indicateur visible.","Ajoute un style de focus visible aux liens et boutons.","Utilise :focus-visible avec un contour contrasté et un décalage visible.","Pourquoi ne faut-il pas supprimer outline sans remplacement ?",listOf("Pour conserver un repère visuel du focus","Pour accélérer les images","Pour activer JavaScript"),0,"Le contour permet de savoir où se trouve le focus clavier."),

htmlAdvancedLesson("html-a-037","Tableaux accessibles","Structurer les données tabulaires.","Un tableau de données utilise caption, th et scope pour relier les en-têtes aux cellules. N'utilise pas les tableaux pour construire la mise en page.","""<table>
<caption>Résultats des étudiants</caption>
<thead><tr><th scope="col">Nom</th><th scope="col">Note</th></tr></thead>
<tbody><tr><th scope="row">Amina</th><td>17</td></tr></tbody>
</table>""","caption nomme le tableau, scope col marque un en-tête de colonne et scope row un en-tête de ligne.","Crée un tableau de trois étudiants avec nom et résultat.","Ajoute caption, thead, tbody, th scope=\"col\" pour les colonnes et th scope=\"row\" pour chaque étudiant.","Quel attribut précise qu'un th est l'en-tête d'une colonne ?",listOf("scope=\"col\"","colspan","headers-only"),0,"scope col identifie un en-tête de colonne."),

htmlAdvancedLesson("html-a-038","Tableaux complexes et headers","Associer les cellules à plusieurs en-têtes.","Pour des tableaux complexes, headers permet de relier une cellule à plusieurs th par leurs id. Cette association doit rester compréhensible.","""<table>
<tr><th id="nom">Nom</th><th id="t1">Trimestre 1</th><th id="t2">Trimestre 2</th></tr>
<tr><th id="eleve">Amina</th><td headers="eleve t1">15</td><td headers="eleve t2">18</td></tr>
</table>""","Chaque cellule de résultat référence l'en-tête de ligne et l'en-tête de colonne.","Ajoute une cellule qui référence l'élève et le troisième trimestre.","Donne un id unique à chaque th et référence les deux ids pertinents dans headers.","Que contient l'attribut headers ?",listOf("Les id des cellules d'en-tête associées","Le titre du document","Le style du tableau"),0,"headers référence les id des en-têtes associés à une cellule."),

htmlAdvancedLesson("html-a-039","Fusion de cellules et groupes","Organiser des tableaux avec colspan et rowspan.","colspan fusionne horizontalement et rowspan verticalement. Vérifie que les lignes restent cohérentes après fusion.","""<table>
<tr><th colspan="2">Résultats</th></tr>
<tr><td>HTML</td><td>18</td></tr>
</table>""","La première cellule d'en-tête occupe deux colonnes.","Crée un tableau avec un titre sur trois colonnes et deux lignes de données.","Utilise colspan=\"3\" pour l'en-tête et trois cellules dans chaque ligne de données.","Quel attribut fusionne des colonnes ?",listOf("colspan","rowspan","scope"),0,"colspan définit le nombre de colonnes occupées."),

htmlAdvancedLesson("html-a-040","Tableaux avec colgroup","Décrire des groupes de colonnes.","colgroup et col identifient des groupes de colonnes. Ils peuvent servir à appliquer des propriétés de présentation à une colonne ou à un groupe.","""<table>
<colgroup><col class="nom"><col span="2" class="notes"></colgroup>
<thead><tr><th>Nom</th><th>HTML</th><th>CSS</th></tr></thead>
<tbody><tr><td>Amina</td><td>18</td><td>16</td></tr></tbody>
</table>""","Le premier col vise la colonne Nom ; le second col couvre deux colonnes grâce à span.","Prépare un tableau avec une colonne de nom et trois colonnes de notes.","Place colgroup avant thead et utilise col span=\"3\" pour les notes.","Quel élément définit un groupe de colonnes ?",listOf("colgroup","thead","tbody"),0,"colgroup regroupe des colonnes d'un tableau."),

htmlAdvancedLesson("html-a-041","Listes imbriquées et navigation","Organiser des menus hiérarchiques.","Les listes imbriquées représentent une hiérarchie de navigation. Place la liste enfant à l'intérieur de son li parent.","""<ul>
<li>Cours
<ul><li>HTML</li><li>CSS</li></ul>
</li>
<li>Exercices</li>
</ul>""","La sous-liste appartient à l'élément Cours et ses deux éléments sont des sous-catégories.","Crée un menu avec Cours et deux sous-rubriques, puis Exercices.","Imbrique la deuxième ul dans le li Cours et ferme correctement les éléments.","Où place-t-on une sous-liste dans une liste valide ?",listOf("Dans un li parent","Après body","Dans head"),0,"Une liste enfant appartient à un élément li parent."),

htmlAdvancedLesson("html-a-042","Contenu multilingue","Déclarer correctement la langue des passages.","L'attribut lang peut être défini sur html et redéfini sur un passage. Cela aide la prononciation des lecteurs d'écran et le traitement linguistique.","""<html lang="fr">
<p>Bienvenue sur notre site.</p>
<p lang="en">Welcome to our website.</p>
</html>""","Le document est en français, tandis que le second paragraphe est déclaré en anglais.","Crée une page française avec une citation en anglais et un passage en chinois.","Définis lang=\"fr\" sur html, lang=\"en\" sur la citation et lang=\"zh\" sur le passage chinois.","Pourquoi déclarer lang sur un passage ?",listOf("Pour identifier sa langue aux outils","Pour le cacher","Pour changer son id"),0,"La langue permet aux outils d'adapter la prononciation et le traitement."),

htmlAdvancedLesson("html-a-043","Impression avec media print","Préparer une page adaptée au papier.","Les règles CSS @media print permettent d'adapter l'impression. HTML doit garder une structure claire et éviter les contenus essentiels uniquement interactifs.","""<article>
<h1>Rapport mensuel</h1>
<p>Résumé des résultats.</p>
<button class="action">Partager</button>
</article>
<style>
@media print { .action { display:none; } }
</style>""","Le bouton de partage est masqué sur papier, mais le rapport reste imprimable.","Ajoute un bouton de navigation qui ne doit pas apparaître à l'impression.","Donne une classe au bouton et masque-la dans @media print avec CSS.","Où écrit-on une règle adaptée à l'impression ?",listOf("@media print","@media sound","dans title"),0,"@media print cible les styles utilisés pour l'impression."),

htmlAdvancedLesson("html-a-044","Métadonnées viewport","Adapter l'affichage aux écrans mobiles.","La balise viewport permet au navigateur mobile d'utiliser la largeur de l'écran comme largeur de mise en page. Elle doit être placée dans head.","""<meta name="viewport" content="width=device-width, initial-scale=1">""","width=device-width adapte la largeur à l'appareil et initial-scale définit le zoom initial.","Ajoute la métadonnée viewport à une page HTML complète.","Place la balise meta viewport dans head avec width=device-width et initial-scale=1.","Quelle valeur adapte la largeur à l'écran ?",listOf("width=device-width","width=1024","height=auto"),0,"device-width correspond à la largeur de l'écran."),

htmlAdvancedLesson("html-a-045","Favicon et icônes de site","Déclarer les icônes d'une page.","link rel icon indique une icône de site. Le type et la taille peuvent être précisés si nécessaire.","""<link rel="icon" href="/favicon.png" type="image/png">
<link rel="apple-touch-icon" href="/apple-touch-icon.png">""","La première balise déclare le favicon standard. La seconde fournit une icône adaptée à certains appareils Apple.","Ajoute un favicon PNG et une icône de raccourci mobile.","Ajoute les deux liens dans head avec des chemins de fichiers corrects.","Quelle valeur rel déclare le favicon standard ?",listOf("icon","stylesheet","preload-only"),0,"rel icon indique l'icône du site."),

htmlAdvancedLesson("html-a-046","Préchargement des ressources","Aider le navigateur à charger une ressource importante.","rel preload demande de charger tôt une ressource nécessaire à la page. Utilise as pour préciser sa destination et évite les préchargements inutiles.","""<link rel="preload" href="/fonts/site.woff2" as="font" type="font/woff2" crossorigin>""","as font identifie une police. crossorigin est souvent requis pour le chargement des polices.","Précharge une image hero importante.","Utilise link rel=\"preload\", href vers l'image et as=\"image\".","Quel attribut précise le type de ressource à précharger ?",listOf("as","alt","scope"),0,"as indique la destination de la ressource préchargée."),

htmlAdvancedLesson("html-a-047","Préconnexion aux domaines externes","Réduire le délai de connexion à une origine nécessaire.","rel preconnect permet d'établir à l'avance une connexion avec une origine externe. Ne l'utilise que pour les domaines réellement nécessaires.","""<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>""","Le navigateur peut préparer la connexion réseau avant de demander les ressources.","Ajoute une préconnexion au domaine qui héberge les polices du site.","Déclare le domaine exact utilisé et ajoute crossorigin si nécessaire.","Quel est l'objectif de preconnect ?",listOf("Préparer une connexion à une origine","Télécharger toutes les pages","Créer un formulaire"),0,"preconnect prépare la connexion réseau à une origine externe."),

htmlAdvancedLesson("html-a-048","Ressources CSS et JavaScript","Charger les ressources au bon moment.","link rel stylesheet charge une feuille CSS. defer sur un script externe classique diffère son exécution jusqu'après l'analyse HTML et conserve l'ordre des scripts defer.","""<link rel="stylesheet" href="/css/site.css">
<script src="/js/app.js" defer></script>""","La feuille CSS est liée depuis head. Le script defer peut être placé dans head sans bloquer l'analyse du document.","Lie une feuille CSS et un script externe avec defer.","Utilise link rel=\"stylesheet\" et script src=\"/js/app.js\" defer.","Que fait defer sur un script classique externe ?",listOf("Diffère son exécution jusqu'à l'analyse terminée","Supprime le script","Le transforme en CSS"),0,"defer retarde l'exécution jusqu'à la fin de l'analyse HTML."),

htmlAdvancedLesson("html-a-049","Sécurité des ressources tierces","Vérifier l'intégrité d'une ressource distante.","Pour certains scripts ou styles chargés depuis un CDN, Subresource Integrity permet de vérifier un hash. Le hash doit correspondre exactement au fichier servi.","""<script src="https://cdn.example.com/lib.js"
integrity="sha384-REMPLACER_PAR_LE_HASH_REEL"
crossorigin="anonymous"></script>""","La valeur d'exemple doit être remplacée par le hash réel fourni pour cette version précise du fichier.","Explique comment sécuriser une feuille CSS distante avec SRI.","Ajoute integrity avec le hash SHA-384 exact et crossorigin=\"anonymous\". Ne conserve pas le texte fictif en production.","À quoi sert integrity ?",listOf("À vérifier l'intégrité du fichier distant","À styliser un bouton","À définir la langue"),0,"Le navigateur compare le contenu téléchargé au hash attendu."),

htmlAdvancedLesson("html-a-050","Politique de sécurité du contenu","Réduire les risques d'injection de contenu.","Content Security Policy limite les sources autorisées pour les scripts, styles et autres ressources. La configuration robuste se fait idéalement avec un en-tête HTTP serveur.","""<!-- Exemple indicatif de politique HTTP :
Content-Security-Policy: default-src 'self'; img-src 'self' https:;
-->""","Cette politique autorise par défaut les ressources locales et les images HTTPS. Les besoins réels du site doivent être analysés avant application.","Propose une politique qui limite les ressources par défaut à la même origine.","Configure l'en-tête Content-Security-Policy: default-src 'self' et ajoute uniquement les sources nécessaires.","Où est-il préférable de définir CSP en production ?",listOf("Dans un en-tête HTTP","Dans un paragraphe","Dans alt"),0,"L'en-tête HTTP permet une configuration CSP robuste."),

htmlAdvancedLesson("html-a-051","Protection contre les injections HTML","Afficher des données sans les interpréter comme du HTML.","Les données utilisateur ne doivent pas être insérées directement comme HTML non fiable. Utilise textContent pour afficher du texte et valide les données côté serveur.","""const zone = document.querySelector("#message");
const saisie = "<img src=x onerror=alert(1)>";
zone.textContent = saisie;""","textContent affiche les caractères comme du texte au lieu d'interpréter la chaîne comme du balisage HTML.","Crée une zone qui affiche exactement le texte saisi par un utilisateur.","Sélectionne la zone et affecte la saisie à textContent, pas à innerHTML.","Quelle propriété est préférable pour afficher du texte non fiable ?",listOf("textContent","innerHTML","outerHTML"),0,"textContent ne traite pas la saisie comme du balisage HTML."),

htmlAdvancedLesson("html-a-052","Structure d'un document robuste","Assembler les éléments essentiels d'une page professionnelle.","Un document robuste déclare le doctype, la langue, l'encodage, le viewport, un titre et une structure sémantique. Les ressources sont reliées proprement.","""<!doctype html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Portail de formation</title>
<link rel="stylesheet" href="site.css">
</head>
<body>
<header><h1>Formation</h1></header>
<main><p>Bienvenue.</p></main>
</body>
</html>""","Le doctype active le mode standard. head contient les métadonnées. body contient le contenu visible.","Écris une page complète avec métadonnées, header, main et footer.","Respecte l'ordre doctype, html, head et body, puis ajoute les zones sémantiques demandées.","Quelle déclaration doit apparaître au début d'un document HTML moderne ?",listOf("<!doctype html>","<html5>","<head html>"),0,"Le doctype HTML5 est <!doctype html>."),

htmlAdvancedLesson("html-a-053","Déboguer une structure HTML","Repérer les erreurs de balisage.","Un navigateur peut corriger certaines erreurs automatiquement, mais le résultat peut différer de l'intention. Vérifie les balises imbriquées, les ids uniques et les attributs valides avec un validateur.","""<!-- Structure incorrecte -->
<p>Bonjour <div>Mon bloc</div></p>
<!-- Structure corrigée -->
<p>Bonjour</p><div>Mon bloc</div>""","p ne peut pas contenir un div. Ferme le paragraphe avant de commencer le bloc.","Corrige une page contenant un div imbriqué dans un paragraphe.","Sépare p et div en éléments frères et vérifie la structure avec un validateur HTML.","Pourquoi valider le HTML ?",listOf("Pour détecter des erreurs de structure et de conformité","Pour augmenter la taille des images","Pour exécuter SQL"),0,"La validation aide à détecter les erreurs et les constructions non conformes."),

htmlAdvancedLesson("html-a-054","DOM et structure HTML","Comprendre comment le navigateur représente la page.","Le navigateur analyse HTML et construit un arbre DOM. Les scripts peuvent sélectionner et modifier les nœuds de cet arbre.","""<main id="contenu">
<h1>Bienvenue</h1>
<p class="intro">Apprendre le DOM.</p>
</main>
<script>
const titre = document.querySelector("#contenu h1");
titre.textContent = "Bienvenue au cours";
</script>""","querySelector trouve le premier élément correspondant au sélecteur CSS. textContent modifie son texte.","Sélectionne le paragraphe intro et remplace son texte.","Utilise document.querySelector(\".intro\") puis affecte une nouvelle valeur à textContent.","Que représente le DOM ?",listOf("L'arbre d'objets du document","Une feuille de style","Une base SQL"),0,"Le DOM représente le document sous forme d'arbre de nœuds."),

htmlAdvancedLesson("html-a-055","Chargement du script et DOMContentLoaded","Exécuter le code après l'analyse du document.","DOMContentLoaded est déclenché lorsque le document HTML a été analysé et que le DOM initial est construit. Les images et autres ressources peuvent encore charger.","""document.addEventListener("DOMContentLoaded", () => {
const titre = document.querySelector("h1");
console.log(titre.textContent);
});""","L'écouteur attend la construction du DOM avant de sélectionner h1.","Ajoute un écouteur qui modifie un paragraphe après DOMContentLoaded.","Enregistre un événement DOMContentLoaded puis sélectionne le paragraphe et modifie son texte.","DOMContentLoaded attend-il le téléchargement de toutes les images ?",listOf("Non","Oui toujours","Seulement les images PNG"),0,"L'événement concerne l'analyse HTML et la construction du DOM, pas toutes les ressources."),

htmlAdvancedLesson("html-a-056","Événements et attributs HTML","Séparer le comportement de la structure.","Les gestionnaires d'événements peuvent être attachés depuis JavaScript avec addEventListener. Cela évite de mélanger le comportement et le balisage.","""<button id="saluer" type="button">Saluer</button>
<script>
document.querySelector("#saluer").addEventListener("click", () => {
alert("Bonjour !");
});
</script>""","Le bouton reste sémantique. JavaScript ajoute un écouteur click après sa sélection.","Ajoute un événement click à un bouton de validation.","Sélectionne le bouton par id et ajoute addEventListener(\"click\", fonction).","Quelle méthode ajoute un écouteur d'événement ?",listOf("addEventListener()","addClick()","onHTML()"),0,"addEventListener permet d'enregistrer un gestionnaire d'événement."),

htmlAdvancedLesson("html-a-057","Progression et meter","Choisir le bon indicateur de valeur.","progress représente l'avancement d'une tâche. meter représente une valeur dans une plage connue. Ces éléments ne sont pas interchangeables.","""<label for="chargement">Téléchargement</label>
<progress id="chargement" value="65" max="100">65%</progress>
<label for="niveau">Niveau de batterie</label>
<meter id="niveau" min="0" max="100" value="80">80%</meter>""","progress exprime une progression. meter exprime une mesure dans un intervalle.","Crée un indicateur de progression de 30 sur 100 et une mesure de score de 8 sur 10.","Utilise progress value=\"30\" max=\"100\" et meter min=\"0\" max=\"10\" value=\"8\".","Quel élément convient à l'avancement d'une tâche ?",listOf("progress","meter uniquement","output"),0,"progress exprime l'avancement d'une tâche."),

htmlAdvancedLesson("html-a-058","Details et summary","Créer une zone dépliable native.","details crée un panneau repliable et summary fournit son titre visible. L'attribut open l'affiche initialement ouvert.","""<details>
<summary>Voir la correction</summary>
<p>La réponse correcte est 42.</p>
</details>""","L'utilisateur peut ouvrir et fermer le contenu sans code JavaScript supplémentaire.","Crée une FAQ avec trois questions dépliables.","Utilise trois éléments details contenant chacun un summary et une réponse.","Quel élément fournit le titre cliquable d'un details ?",listOf("summary","caption","legend"),0,"summary représente l'intitulé visible du panneau."),

htmlAdvancedLesson("html-a-059","Noscript et solution de repli","Prévoir un message lorsque JavaScript est désactivé.","noscript permet d'afficher un contenu de remplacement lorsque les scripts sont désactivés ou non pris en charge dans le contexte du document.","""<script src="app.js" defer></script>
<noscript>
<p>Activez JavaScript pour utiliser toutes les fonctions interactives.</p>
</noscript>""","Le navigateur affiche le message noscript si les scripts ne sont pas disponibles.","Ajoute un message de repli pour une application de cours interactive.","Place noscript dans body et décris clairement les fonctions indisponibles sans JavaScript.","Quand le contenu noscript est-il affiché ?",listOf("Lorsque les scripts sont désactivés ou indisponibles","À chaque chargement","Uniquement en impression"),0,"noscript fournit un contenu de remplacement lorsque les scripts ne sont pas exécutés."),

htmlAdvancedLesson("html-a-060","Téléchargement de fichiers","Créer un lien de téléchargement.","L'attribut download demande au navigateur de télécharger la ressource plutôt que de naviguer vers elle. Son comportement dépend aussi de l'origine et des règles du navigateur.","""<a href="/documents/guide.pdf" download="guide-html.pdf">Télécharger le guide</a>""","Le nom suggéré est guide-html.pdf. Le serveur doit fournir un fichier accessible.","Crée un lien qui propose le téléchargement d'un document PDF.","Utilise href vers le fichier et download avec un nom de fichier explicite.","Quel attribut suggère le téléchargement d'une ressource ?",listOf("download","target","rel"),0,"download indique que la ressource doit être téléchargée si le navigateur l'autorise."),

htmlAdvancedLesson("html-a-061","Projet : portail de formation","Assembler les éléments avancés dans une page complète.","Un portail de formation combine navigation, cartes de cours, formulaires accessibles, médias et métadonnées. Chaque partie doit avoir une responsabilité claire.","""<header><h1>LENGE CODER</h1></header>
<nav aria-label="Navigation principale"><a href="#cours">Cours</a></nav>
<main id="cours">
<section><h2>Nos cours</h2>
<article><h3>HTML avancé</h3><p>Apprenez à construire des pages robustes.</p></article>
</section>
</main>
<footer>© LENGE TECHNOLOGIES</footer>""","La page utilise une structure sémantique et un lien d'ancre vers la zone principale.","Ajoute une deuxième carte de cours et un formulaire de contact accessible.","Ajoute un article avec h3 et p, puis un form avec label, input email required et bouton submit.","Quel élément contient le contenu principal du portail ?",listOf("main","nav","footer"),0,"main contient le contenu central de la page."),

htmlAdvancedLesson("html-a-062","Projet : formulaire d'inscription complet","Créer un formulaire structuré et validable.","Un formulaire professionnel associe chaque champ à un label, regroupe les informations, indique les contraintes et propose des messages d'aide compréhensibles.","""<form action="/inscription" method="post">
<fieldset>
<legend>Créer un compte</legend>
<label for="nom">Nom</label>
<input id="nom" name="nom" required>
<label for="email">E-mail</label>
<input id="email" name="email" type="email" required autocomplete="email">
<button type="submit">S'inscrire</button>
</fieldset>
</form>""","fieldset et legend regroupent le formulaire. Les labels sont associés par for et id.","Ajoute un mot de passe avec une longueur minimale de 10 caractères et un texte d'aide.","Ajoute input type password, minlength=\"10\", required, un id unique et un paragraphe d'aide référencé avec aria-describedby.","Quel élément regroupe les champs de ce formulaire ?",listOf("fieldset","article","aside"),0,"fieldset regroupe des contrôles de formulaire apparentés."),

htmlAdvancedLesson("html-a-063","Projet : galerie multimédia accessible","Construire une galerie responsive et accessible.","Une galerie doit proposer des textes alternatifs utiles, des dimensions d'image, des sources responsives et des contrôles multimédias accessibles.","""<figure>
<picture>
<source srcset="photo.webp" type="image/webp">
<img src="photo.jpg" alt="Vue du campus au coucher du soleil" width="800" height="500" loading="lazy">
</picture>
<figcaption>Notre campus en soirée.</figcaption>
</figure>""","picture propose un format alternatif. img fournit le repli, les dimensions et le texte alternatif. figure regroupe l'image et sa légende.","Ajoute deux images de galerie et une vidéo avec contrôles et sous-titres.","Crée deux figures avec img alt, width, height, loading lazy et figcaption. Ajoute video controls et track kind subtitles.","Quel élément associe une image à une légende ?",listOf("figure","picture seul","source"),0,"figure représente un contenu autonome avec sa légende éventuelle."),

htmlAdvancedLesson("html-a-064","Projet : page d'accessibilité et de sécurité","Auditer une page avant publication.","Un audit vérifie la structure, les labels, le clavier, les textes alternatifs, les liens externes, les scripts et les données non fiables. Les attributs HTML ne remplacent pas les contrôles serveur.","""<main>
<h1>Espace membre</h1>
<label for="nom">Nom</label>
<input id="nom" name="nom" autocomplete="name">
<a href="https://example.com" target="_blank" rel="noopener noreferrer">Aide externe</a>
<p id="etat" aria-live="polite"></p>
</main>""","Le champ a un label, le lien externe utilise rel et la région d'état peut annoncer un changement.","Fais une checklist d'audit sur une page existante et corrige au moins cinq problèmes.","Vérifie les titres, labels, alt, focus visible, rel des liens externes, affichage des erreurs et validation côté serveur.","Quel contrôle est indispensable même si le formulaire utilise required ?",listOf("La validation côté serveur","La couleur du bouton","Le nombre de sections"),0,"Les contraintes du navigateur peuvent être contournées ; le serveur doit vérifier les données."),

htmlAdvancedLesson("html-a-065","Projet final : site professionnel complet","Mettre en pratique les compétences HTML avancées.","Le projet final consiste à créer un site professionnel avec une structure sémantique, une navigation accessible, des formulaires, des médias, des métadonnées et des composants réutilisables. Valide le HTML et teste le clavier et les lecteurs d'écran.","""<!doctype html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Mon site professionnel</title>
<meta name="description" content="Présentation de mes services">
</head>
<body>
<header><h1>Mon entreprise</h1></header>
<nav aria-label="Navigation principale"><a href="#services">Services</a><a href="#contact">Contact</a></nav>
<main>
<section id="services"><h2>Services</h2><article><h3>Développement web</h3><p>Sites modernes et accessibles.</p></article></section>
<section id="contact"><h2>Contact</h2><form><label for="email">E-mail</label><input id="email" type="email" required><button type="submit">Envoyer</button></form></section>
</main>
<footer>© Mon entreprise</footer>
</body>
</html>""","Le projet réunit métadonnées, titres hiérarchiques, navigation par ancres, zones sémantiques et formulaire accessible. Ajoute CSS et JavaScript séparément pour compléter le site.","Réalise un site de présentation de trois services avec une galerie, un formulaire validé, des métadonnées de partage et une navigation clavier complète.","Crée les sections services, galerie et contact. Ajoute alt descriptifs, labels associés, contraintes de formulaire, Open Graph, focus visible en CSS, puis valide le document et teste les interactions au clavier.","Quel est le meilleur moyen de vérifier la conformité de la structure HTML ?",listOf("Utiliser un validateur HTML et effectuer des tests d'accessibilité","Changer uniquement les couleurs","Ajouter des div partout"),0,"Un validateur détecte des erreurs de conformité ; des tests clavier et d'accessibilité complètent le contrôle.")
)
