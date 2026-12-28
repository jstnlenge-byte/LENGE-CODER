package com.lenge.coder

fun htmlBeginnerLessonsPart4(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-b-076",
        "Les tableaux avec thead, tbody et tfoot",
        "Organiser un tableau en trois parties.",
        "thead contient les en-têtes, tbody les lignes principales et tfoot les informations de pied de tableau. Ces éléments rendent les tableaux plus faciles à comprendre et à organiser.",
        """<table border="1">
    <thead>
        <tr><th>Langage</th><th>Niveau</th></tr>
    </thead>
    <tbody>
        <tr><td>HTML</td><td>Débutant</td></tr>
        <tr><td>Python</td><td>Intermédiaire</td></tr>
    </tbody>
    <tfoot>
        <tr><td colspan="2">Fin du tableau</td></tr>
    </tfoot>
</table>""",
        "Le tableau est séparé en en-tête, contenu et pied. L'attribut border est utilisé ici uniquement pour rendre l'exemple visible rapidement ; en pratique, on préfère CSS.",
        "Crée un tableau avec un thead contenant Produit et Prix, un tbody avec un produit et un tfoot.",
        """<table>
    <thead>
        <tr><th>Produit</th><th>Prix</th></tr>
    </thead>
    <tbody>
        <tr><td>Clavier</td><td>20 $</td></tr>
    </tbody>
    <tfoot>
        <tr><td colspan="2">Fin</td></tr>
    </tfoot>
</table>""",
        "Quel élément contient les lignes principales d'un tableau ?",
        listOf("tbody", "thead", "tfoot"),
        0,
        "tbody contient le corps principal du tableau."
    ),

    htmlLesson(
        "html-b-077",
        "Fusionner des cellules avec colspan",
        "Faire occuper plusieurs colonnes à une cellule.",
        "colspan est un attribut de td ou th. Il indique combien de colonnes une cellule doit occuper.",
        """<table>
    <tr>
        <th colspan="2">Informations</th>
    </tr>
    <tr>
        <td>Justin</td>
        <td>HTML</td>
    </tr>
</table>""",
        "La cellule Informations occupe deux colonnes.",
        "Crée une cellule de titre qui occupe trois colonnes.",
        """<table>
    <tr>
        <th colspan="3">Résultats</th>
    </tr>
</table>""",
        "Quel attribut fusionne horizontalement des colonnes ?",
        listOf("colspan", "rowspan", "scope"),
        0,
        "colspan définit le nombre de colonnes occupées par une cellule."
    ),

    htmlLesson(
        "html-b-078",
        "Fusionner des cellules avec rowspan",
        "Faire occuper plusieurs lignes à une cellule.",
        "rowspan indique combien de lignes une cellule td ou th doit occuper.",
        """<table>
    <tr>
        <th rowspan="2">Nom</th>
        <td>Justin</td>
    </tr>
    <tr>
        <td>Lenge</td>
    </tr>
</table>""",
        "La cellule Nom occupe deux lignes du tableau.",
        "Crée une cellule qui occupe trois lignes.",
        """<table>
    <tr><th rowspan="3">Cours</th><td>HTML</td></tr>
    <tr><td>CSS</td></tr>
    <tr><td>JavaScript</td></tr>
</table>""",
        "Quel attribut fusionne verticalement des lignes ?",
        listOf("rowspan", "colspan", "headers"),
        0,
        "rowspan définit le nombre de lignes occupées."
    ),

    htmlLesson(
        "html-b-079",
        "L'attribut scope dans les tableaux",
        "Indiquer à quelles cellules s'applique un en-tête.",
        "scope précise si un élément th représente un en-tête de ligne ou de colonne. Les valeurs courantes sont col, row, colgroup et rowgroup.",
        """<table>
    <tr>
        <th scope="col">Nom</th>
        <th scope="col">Note</th>
    </tr>
    <tr>
        <th scope="row">Justin</th>
        <td>18</td>
    </tr>
</table>""",
        "Les deux premiers th sont des en-têtes de colonnes et le dernier est un en-tête de ligne.",
        "Crée un en-tête de colonne intitulé Langage avec scope col.",
        """<th scope="col">Langage</th>""",
        "Quelle valeur de scope désigne un en-tête de colonne ?",
        listOf("col", "row", "footer"),
        0,
        "scope=\"col\" indique un en-tête de colonne."
    ),

    htmlLesson(
        "html-b-080",
        "L'attribut headers",
        "Associer une cellule à des en-têtes précis.",
        "L'attribut headers d'une cellule td peut contenir les identifiants des éléments th qui décrivent cette cellule. Il est utile dans les tableaux complexes.",
        """<table>
    <tr>
        <th id="nom">Nom</th>
        <th id="note">Note</th>
    </tr>
    <tr>
        <td headers="nom">Justin</td>
        <td headers="note">18</td>
    </tr>
</table>""",
        "Chaque cellule référence l'identifiant de son en-tête.",
        "Crée un th avec id prix et une cellule associée avec headers prix.",
        """<th id="prix">Prix</th>
<td headers="prix">25 $</td>""",
        "Quel attribut associe une cellule aux identifiants des en-têtes ?",
        listOf("headers", "scope", "for"),
        0,
        "headers référence les identifiants des en-têtes associés."
    ),

    htmlLesson(
        "html-b-081",
        "L'élément colgroup",
        "Regrouper des colonnes dans un tableau.",
        "colgroup permet de définir un groupe de colonnes. Les éléments col peuvent décrire les colonnes et recevoir des attributs utiles pour leur présentation.",
        """<table>
    <colgroup>
        <col>
        <col>
    </colgroup>
    <tr><th>Nom</th><th>Note</th></tr>
    <tr><td>Justin</td><td>18</td></tr>
</table>""",
        "colgroup regroupe les deux colonnes déclarées par col.",
        "Crée un tableau avec un groupe de deux colonnes.",
        """<table>
    <colgroup>
        <col>
        <col>
    </colgroup>
    <tr><td>HTML</td><td>Débutant</td></tr>
</table>""",
        "Quel élément regroupe des colonnes ?",
        listOf("colgroup", "tbody", "caption"),
        0,
        "colgroup regroupe des colonnes dans un tableau."
    ),

    htmlLesson(
        "html-b-082",
        "La légende d'un tableau avec caption",
        "Donner un titre descriptif à un tableau.",
        "caption définit la légende ou le titre d'un tableau. Il est placé directement après la balise ouvrante table.",
        """<table>
    <caption>Résultats des étudiants</caption>
    <tr><th>Nom</th><th>Note</th></tr>
    <tr><td>Justin</td><td>18</td></tr>
</table>""",
        "La légende explique le sujet du tableau.",
        "Ajoute une légende Liste des langages à un tableau.",
        """<table>
    <caption>Liste des langages</caption>
    <tr><td>Python</td></tr>
</table>""",
        "Quel élément définit le titre d'un tableau ?",
        listOf("caption", "legend", "summary"),
        0,
        "caption définit la légende d'un tableau."
    ),

    htmlLesson(
        "html-b-083",
        "L'attribut alt des images",
        "Décrire une image pour les lecteurs d'écran.",
        "L'attribut alt fournit un texte alternatif à une image. Il est particulièrement important lorsque l'image transmet une information. Pour une image purement décorative, alt peut être vide.",
        """<img src="ordinateur.jpg" alt="Ordinateur portable sur un bureau">""",
        "Le texte alternatif décrit le contenu utile de l'image.",
        "Ajoute un texte alternatif descriptif à une image nommée logo.png.",
        """<img src="logo.png" alt="Logo de LENGE CODER">""",
        "Quel attribut fournit une description textuelle d'une image ?",
        listOf("alt", "title", "href"),
        0,
        "alt fournit une alternative textuelle à l'image."
    ),

    htmlLesson(
        "html-b-084",
        "Les rôles ARIA",
        "Améliorer la compréhension de certains composants.",
        "ARIA ajoute des informations sémantiques ou d'état aux interfaces lorsque la sémantique HTML native ne suffit pas. Il ne faut pas remplacer inutilement les éléments HTML natifs par des rôles ARIA.",
        """<div role="status">
    Enregistrement terminé.
</div>""",
        "role status indique aux technologies d'assistance qu'il s'agit d'une information de statut.",
        "Crée une zone de statut contenant Message envoyé.",
        """<div role="status">Message envoyé</div>""",
        "À quoi sert principalement ARIA ?",
        listOf("Améliorer l'accessibilité", "Créer des animations CSS", "Exécuter Python"),
        0,
        "ARIA fournit des informations utiles aux technologies d'assistance."
    ),

    htmlLesson(
        "html-b-085",
        "L'attribut aria-label",
        "Donner un nom accessible à un élément.",
        "aria-label fournit un nom accessible à un élément lorsque son nom ne peut pas être fourni clairement par son contenu visible ou par une autre méthode native.",
        """<button aria-label="Fermer la fenêtre">X</button>""",
        "Le bouton affiche X, mais son nom accessible est Fermer la fenêtre.",
        "Crée un bouton avec le texte X et un aria-label Fermer le menu.",
        """<button aria-label="Fermer le menu">X</button>""",
        "Quel attribut fournit un nom accessible ?",
        listOf("aria-label", "placeholder", "autocomplete"),
        0,
        "aria-label fournit un nom accessible à un élément."
    ),

    htmlLesson(
        "html-b-086",
        "L'attribut aria-hidden",
        "Masquer un contenu aux technologies d'assistance.",
        "aria-hidden=\"true\" retire un élément et ses descendants de l'arbre d'accessibilité. Il ne masque pas visuellement l'élément et ne doit pas être appliqué à un contenu interactif nécessaire.",
        """<span aria-hidden="true">★</span>
<span>Favori</span>""",
        "L'étoile décorative est ignorée par les technologies d'assistance tandis que le mot Favori reste disponible.",
        "Ajoute aria-hidden true à une icône décorative.",
        """<span aria-hidden="true">✓</span>""",
        "aria-hidden true masque un élément à quoi ?",
        listOf("Aux technologies d'assistance", "À tous les navigateurs", "Au serveur web"),
        0,
        "aria-hidden=\"true\" retire le contenu de l'arbre d'accessibilité."
    ),

    htmlLesson(
        "html-b-087",
        "L'attribut aria-expanded",
        "Indiquer si un panneau est ouvert ou fermé.",
        "aria-expanded indique l'état développé ou réduit d'un composant interactif. Sa valeur doit être mise à jour lorsque l'état change.",
        """<button aria-expanded="false">
    Afficher le menu
</button>""",
        "false indique que le menu est actuellement réduit. Après ouverture, l'état doit devenir true.",
        "Crée un bouton qui indique que le menu est ouvert.",
        """<button aria-expanded="true">Masquer le menu</button>""",
        "Quelle valeur indique un composant développé ?",
        listOf("true", "false", "hidden"),
        0,
        "aria-expanded=\"true\" indique que le composant est développé."
    ),

    htmlLesson(
        "html-b-088",
        "Associer correctement un label à un champ",
        "Améliorer l'accessibilité des formulaires.",
        "Un label associé à un champ utilise for avec la même valeur que l'id du champ. Cliquer sur le label active alors le champ correspondant.",
        """<label for="email">Adresse email</label>
<input type="email" id="email" name="email">""",
        "for=\"email\" correspond à id=\"email\".",
        "Crée un label associé à un champ dont l'id est telephone.",
        """<label for="telephone">Téléphone</label>
<input type="tel" id="telephone" name="telephone">""",
        "Quel attribut relie label et input ?",
        listOf("for et id", "src et alt", "href et target"),
        0,
        "for du label doit correspondre à id du champ."
    ),

    htmlLesson(
        "html-b-089",
        "L'attribut autocomplete dans les formulaires",
        "Faciliter la saisie des informations personnelles.",
        "Les valeurs normalisées d'autocomplete aident le navigateur à comprendre les champs : name, given-name, family-name, email, tel et street-address, par exemple.",
        """<form>
    <input name="given-name" autocomplete="given-name">
    <input name="family-name" autocomplete="family-name">
    <input name="email" type="email" autocomplete="email">
</form>""",
        "Chaque champ indique le type d'information qu'il contient.",
        "Crée un champ téléphone avec autocomplete tel.",
        """<input type="tel" name="telephone" autocomplete="tel">""",
        "Quelle valeur autocomplete correspond à un numéro de téléphone ?",
        listOf("tel", "email", "username"),
        0,
        "tel est la valeur prévue pour un numéro de téléphone."
    ),

    htmlLesson(
        "html-b-090",
        "La validation native des formulaires",
        "Utiliser les contrôles de validation du navigateur.",
        "HTML propose plusieurs mécanismes de validation : type email, required, minlength, maxlength, min, max et pattern. Cette validation améliore l'expérience, mais ne remplace jamais la validation côté serveur.",
        """<form>
    <input type="email" required>
    <input type="number" min="1" max="10">
    <button type="submit">Envoyer</button>
</form>""",
        "Le navigateur contrôle le format email et la plage numérique avant l'envoi. Le serveur doit aussi vérifier les données.",
        "Crée un formulaire avec un email obligatoire et un âge compris entre 18 et 99.",
        """<form>
    <input type="email" required>
    <input type="number" min="18" max="99">
    <button type="submit">Valider</button>
</form>""",
        "La validation HTML remplace-t-elle la validation serveur ?",
        listOf("Non", "Oui toujours", "Seulement sur mobile"),
        0,
        "La validation côté serveur reste nécessaire car les contrôles du navigateur peuvent être contournés."
    ),

    htmlLesson(
        "html-b-091",
        "L'attribut novalidate",
        "Désactiver la validation native d'un formulaire.",
        "novalidate est un attribut booléen placé sur form. Il empêche le navigateur d'effectuer sa validation interactive native lors de la soumission.",
        """<form novalidate>
    <input type="email" required>
    <button type="submit">Envoyer</button>
</form>""",
        "Le navigateur ne bloque pas l'envoi avec sa validation interactive native. Le développeur doit gérer la validation autrement.",
        "Crée un formulaire avec novalidate et un champ email.",
        """<form novalidate>
    <input type="email">
    <button type="submit">Envoyer</button>
</form>""",
        "Où place-t-on novalidate ?",
        listOf("Sur form", "Sur img", "Sur title"),
        0,
        "novalidate est un attribut de l'élément form."
    ),

    htmlLesson(
        "html-b-092",
        "L'attribut form sur les contrôles",
        "Associer un champ à un formulaire par son identifiant.",
        "L'attribut form d'un contrôle permet de l'associer à un formulaire identifié par son id, même si le contrôle est situé ailleurs dans le document.",
        """<form id="inscription">
    <input type="email" name="email">
</form>

<button type="submit" form="inscription">
    Envoyer
</button>""",
        "Le bouton est associé au formulaire inscription même s'il est placé en dehors de celui-ci.",
        "Crée un formulaire avec id commande et un bouton externe associé.",
        """<form id="commande">
    <input name="produit">
</form>
<button type="submit" form="commande">Valider</button>""",
        "Quelle valeur doit recevoir l'attribut form ?",
        listOf("L'id du formulaire", "Le nom du fichier CSS", "L'adresse email"),
        0,
        "form référence l'id du formulaire auquel le contrôle est associé."
    ),

    htmlLesson(
        "html-b-093",
        "Les boutons de formulaire",
        "Comprendre les différents types de boutons.",
        "Un bouton peut avoir plusieurs types. submit soumet le formulaire, reset réinitialise les contrôles et button ne déclenche aucune action de formulaire par défaut.",
        """<form>
    <input type="text" name="nom">
    <button type="submit">Envoyer</button>
    <button type="reset">Effacer</button>
    <button type="button">Action</button>
</form>""",
        "Chaque bouton possède un comportement différent selon son type.",
        "Crée un bouton qui réinitialise les champs d'un formulaire.",
        """<form>
    <input type="text">
    <button type="reset">Réinitialiser</button>
</form>""",
        "Quel type de bouton réinitialise un formulaire ?",
        listOf("reset", "submit", "button"),
        0,
        "reset réinitialise les contrôles du formulaire."
    ),

    htmlLesson(
        "html-b-094",
        "L'élément output",
        "Représenter le résultat d'un calcul.",
        "output représente le résultat d'un calcul ou d'une action utilisateur. Il peut être associé à des champs avec l'attribut for.",
        """<form oninput="resultat.value = Number(a.value) + Number(b.value)">
    <input type="number" id="a" value="2">
    <input type="number" id="b" value="3">
    <output name="resultat" for="a b">5</output>
</form>""",
        "L'événement oninput met à jour output lorsque l'utilisateur modifie les valeurs. Cet exemple utilise JavaScript intégré pour illustrer le rôle de output.",
        "Crée un élément output qui affiche initialement 10.",
        """<output name="total">10</output>""",
        "Quel élément représente un résultat de calcul ?",
        listOf("output", "progress", "meter"),
        0,
        "output représente le résultat d'un calcul ou d'une action."
    ),

    htmlLesson(
        "html-b-095",
        "L'élément template",
        "Définir du contenu HTML qui n'est pas affiché immédiatement.",
        "template contient un fragment HTML qui n'est pas rendu directement dans la page. JavaScript peut ensuite cloner son contenu et l'insérer dans le document.",
        """<template id="carte">
    <article>
        <h2>Nouvelle carte</h2>
        <p>Contenu de la carte.</p>
    </article>
</template>""",
        "Le navigateur conserve le contenu du template sans l'afficher immédiatement.",
        "Crée un template contenant un paragraphe Bienvenue.",
        """<template id="message">
    <p>Bienvenue dans LENGE CODER.</p>
</template>""",
        "Le contenu de template est-il affiché directement par défaut ?",
        listOf("Non", "Oui toujours", "Seulement dans le titre"),
        0,
        "Le contenu de template n'est pas rendu directement."
    ),

    htmlLesson(
        "html-b-096",
        "L'élément dialog",
        "Créer une boîte de dialogue native.",
        "dialog représente une boîte de dialogue. L'attribut open l'affiche directement ; JavaScript peut utiliser showModal() et close() pour gérer son ouverture et sa fermeture.",
        """<dialog open>
    <h2>Bienvenue</h2>
    <p>Bienvenue dans LENGE CODER.</p>
</dialog>""",
        "L'attribut open rend la boîte de dialogue visible. Pour une vraie interaction, JavaScript peut contrôler dialog.",
        "Crée une boîte de dialogue ouverte avec le titre Confirmation.",
        """<dialog open>
    <h2>Confirmation</h2>
    <p>Continuer ?</p>
</dialog>""",
        "Quel élément HTML crée une boîte de dialogue ?",
        listOf("dialog", "details", "aside"),
        0,
        "dialog est l'élément HTML dédié aux boîtes de dialogue."
    ),

    htmlLesson(
        "html-b-097",
        "L'élément noscript",
        "Prévoir un contenu lorsque JavaScript est désactivé.",
        "noscript permet de fournir un contenu alternatif lorsque les scripts ne sont pas disponibles ou désactivés dans le navigateur.",
        """<noscript>
    <p>Activez JavaScript pour utiliser toutes les fonctionnalités.</p>
</noscript>""",
        "Le message apparaît lorsque JavaScript est désactivé ou indisponible.",
        "Crée un message indiquant que JavaScript est nécessaire.",
        """<noscript>
    JavaScript est nécessaire pour cette fonctionnalité.
</noscript>""",
        "Dans quelle situation noscript affiche-t-il son contenu ?",
        listOf("Lorsque les scripts sont désactivés ou indisponibles", "À chaque clic", "Lorsque CSS est activé"),
        0,
        "noscript fournit un contenu alternatif lorsque les scripts ne sont pas disponibles."
    ),

    htmlLesson(
        "html-b-098",
        "Les attributs data-*",
        "Stocker des informations personnalisées dans le HTML.",
        "Les attributs data-* permettent d'associer des données personnalisées à un élément HTML. JavaScript peut les lire à travers la propriété dataset.",
        """<button data-cours="HTML" data-niveau="debutant">
    Ouvrir le cours
</button>""",
        "Les données sont stockées dans les attributs data-cours et data-niveau.",
        "Crée un élément avec data-prix égal à 20.",
        """<div data-prix="20">Produit</div>""",
        "Quel préfixe utilisent les attributs de données personnalisées ?",
        listOf("data-", "custom-", "info-"),
        0,
        "Les attributs de données personnalisées commencent par data-."
    ),

    htmlLesson(
        "html-b-099",
        "Les attributs id et class",
        "Identifier un élément et regrouper plusieurs éléments.",
        "id donne un identifiant unique à un élément dans le document. class permet de donner une ou plusieurs classes à plusieurs éléments. CSS et JavaScript peuvent les utiliser.",
        """<h1 id="titre-principal" class="bleu important">
    LENGE CODER
</h1>

<p class="important">Apprendre chaque jour.</p>""",
        "Le titre possède un id unique et deux classes. Le paragraphe partage la classe important.",
        "Crée deux paragraphes qui partagent la classe introduction.",
        """<p class="introduction">Bienvenue.</p>
<p class="introduction">Apprenons HTML.</p>""",
        "Quel attribut peut être partagé par plusieurs éléments ?",
        listOf("class", "id unique", "src"),
        0,
        "class permet de regrouper plusieurs éléments sous les mêmes règles."
    ),

    htmlLesson(
        "html-b-100",
        "Projet final HTML débutant",
        "Construire une page web complète et accessible.",
        "Ce projet rassemble la structure HTML, les métadonnées, la navigation, les sections sémantiques, les images accessibles, les tableaux, les formulaires et le pied de page. Une bonne page HTML doit être structurée, lisible et adaptée aux différents utilisateurs.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Découvrez les formations LENGE CODER.">
    <title>LENGE CODER - Formations</title>
</head>
<body>
    <header>
        <h1>LENGE CODER</h1>
        <p>LEARN • CODE • BUILD</p>
    </header>

    <nav aria-label="Navigation principale">
        <a href="#formations">Formations</a>
        <a href="#inscription">Inscription</a>
    </nav>

    <main>
        <section id="formations">
            <h2>Nos formations</h2>
            <figure>
                <img src="logo.png"
                     alt="Logo LENGE CODER"
                     width="200"
                     height="200">
                <figcaption>Notre plateforme de programmation</figcaption>
            </figure>

            <table>
                <caption>Langages disponibles</caption>
                <thead>
                    <tr>
                        <th scope="col">Langage</th>
                        <th scope="col">Niveau</th>
                    </tr>
                </thead>
                <tbody>
                    <tr><td>HTML</td><td>Débutant</td></tr>
                    <tr><td>Python</td><td>Débutant</td></tr>
                </tbody>
            </table>
        </section>

        <section id="inscription">
            <h2>Inscription</h2>
            <form>
                <label for="nom">Nom :</label>
                <input id="nom" name="nom" required>

                <label for="email">Email :</label>
                <input id="email" name="email"
                       type="email" required>

                <button type="submit">S'inscrire</button>
            </form>
        </section>
    </main>

    <footer>
        <p>&copy; 2026 LENGE TECHNOLOGIES</p>
    </footer>
</body>
</html>""",
        "Le projet combine une structure complète, une navigation accessible, une image décrite, un tableau avec des en-têtes et un formulaire avec labels. Le formulaire est une démonstration HTML : il faudra un traitement serveur ou JavaScript pour enregistrer réellement les inscriptions.",
        "Construis ta propre page de formation. Elle doit contenir un titre, une description, une navigation, deux sections, une image avec alt, un tableau accessible, un formulaire avec labels et un footer.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Mon site de formation.">
    <title>Mon site de formation</title>
</head>
<body>
    <header>
        <h1>Mon centre de formation</h1>
        <p>Apprendre et progresser.</p>
    </header>

    <nav aria-label="Navigation principale">
        <a href="#cours">Cours</a>
        <a href="#contact">Contact</a>
    </nav>

    <main>
        <section id="cours">
            <h2>Nos cours</h2>
            <img src="cours.jpg" alt="Étudiant devant un ordinateur">
            <table>
                <caption>Liste des cours</caption>
                <thead>
                    <tr><th scope="col">Cours</th></tr>
                </thead>
                <tbody>
                    <tr><td>HTML</td></tr>
                </tbody>
            </table>
        </section>

        <section id="contact">
            <h2>Contact</h2>
            <form>
                <label for="email">Email :</label>
                <input type="email" id="email" required>
                <button type="submit">Envoyer</button>
            </form>
        </section>
    </main>

    <footer>
        <p>&copy; 2026 Mon centre de formation</p>
    </footer>
</body>
</html>""",
        "Quel élément contient le contenu principal d'une page HTML ?",
        listOf("main", "header", "footer"),
        0,
        "main contient le contenu principal de la page."
    )

)
