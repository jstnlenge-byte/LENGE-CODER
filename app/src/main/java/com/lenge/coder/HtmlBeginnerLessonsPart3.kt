package com.lenge.coder

fun htmlBeginnerLessonsPart3(): List<LearningLesson> = listOf(

    htmlLesson(
        "html-b-051",
        "Les commentaires HTML",
        "Ajouter des notes dans le code source.",
        "Les commentaires HTML permettent d'ajouter des notes qui ne sont pas affichées dans la page. Ils commencent par <!-- et se terminent par -->.",
        """<!-- Ceci est un commentaire -->
<h1>Bienvenue</h1>""",
        "Le navigateur affiche le titre mais ne montre pas le commentaire.",
        "Ajoute un commentaire indiquant que la page présente LENGE CODER.",
        """<!-- Présentation de LENGE CODER -->
<h1>LENGE CODER</h1>""",
        "Comment commence un commentaire HTML ?",
        listOf("<!--", "//", "**"),
        0,
        "Un commentaire HTML commence par <!-- et se termine par -->."
    ),

    htmlLesson(
        "html-b-052",
        "Les entités HTML",
        "Afficher correctement les caractères réservés.",
        "Les entités HTML permettent d'afficher certains caractères spéciaux ou réservés. Par exemple, &lt; affiche le signe inférieur à et &gt; affiche le signe supérieur à.",
        """<p>5 &lt; 10</p>
<p>10 &gt; 5</p>""",
        "Le navigateur affiche les signes < et > au lieu de les interpréter comme du code HTML.",
        "Affiche le texte 5 est inférieur à 8 en utilisant &lt;.",
        """<p>5 &lt; 8</p>""",
        "Quelle entité affiche le caractère < ?",
        listOf("&lt;", "&gt;", "&amp;"),
        0,
        "&lt; représente le signe inférieur à."
    ),

    htmlLesson(
        "html-b-053",
        "Afficher une esperluette",
        "Utiliser correctement le caractère &.",
        "Le caractère & sert à commencer une entité HTML. Pour afficher une esperluette dans le texte, on utilise &amp;.",
        """<p>LENGE &amp; TECHNOLOGIES</p>""",
        "Le navigateur affiche LENGE & TECHNOLOGIES.",
        "Affiche le texte HTML & CSS avec une entité HTML.",
        """<p>HTML &amp; CSS</p>""",
        "Quelle entité affiche & ?",
        listOf("&amp;", "&lt;", "&nbsp;"),
        0,
        "&amp; permet d'afficher une esperluette."
    ),

    htmlLesson(
        "html-b-054",
        "Les espaces insécables",
        "Garder certains mots ensemble.",
        "L'entité &nbsp; représente un espace insécable. Elle empêche normalement le navigateur de couper une ligne à cet endroit.",
        """<p>LENGE&nbsp;CODER</p>""",
        "L'espace entre les deux mots est insécable.",
        "Affiche Justin Lenge avec un espace insécable.",
        """<p>Justin&nbsp;Lenge</p>""",
        "Quelle entité représente un espace insécable ?",
        listOf("&nbsp;", "&amp;", "&copy;"),
        0,
        "&nbsp; représente un espace insécable."
    ),

    htmlLesson(
        "html-b-055",
        "Les symboles de copyright et de marque",
        "Afficher des symboles spéciaux.",
        "HTML propose des entités pour afficher des symboles comme le copyright &copy;, la marque déposée &reg; et la marque commerciale &trade;.",
        """<p>&copy; 2026 LENGE TECHNOLOGIES</p>
<p>Produit LENGE&trade;</p>""",
        "Le navigateur transforme les entités en symboles correspondants.",
        "Affiche un copyright avec le nom LENGE CODER.",
        """<p>&copy; 2026 LENGE CODER</p>""",
        "Quelle entité représente le copyright ?",
        listOf("&copy;", "&trade;", "&nbsp;"),
        0,
        "&copy; représente le symbole de copyright."
    ),

    htmlLesson(
        "html-b-056",
        "L'attribut lang",
        "Déclarer la langue du document.",
        "L'attribut lang indique la langue principale du contenu. Il est généralement placé sur l'élément html. Il aide les lecteurs d'écran et les moteurs de recherche.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Page française</title>
</head>
<body>
    <h1>Bonjour</h1>
</body>
</html>""",
        "lang=\"fr\" indique que le contenu principal est en français.",
        "Crée une déclaration HTML indiquant que la langue est anglaise.",
        """<html lang="en">
</html>""",
        "Où place-t-on généralement lang pour définir la langue principale ?",
        listOf("Sur html", "Sur img uniquement", "Sur footer uniquement"),
        0,
        "lang est généralement défini sur l'élément html."
    ),

    htmlLesson(
        "html-b-057",
        "L'attribut dir",
        "Définir le sens de lecture du texte.",
        "dir définit la direction du texte. ltr signifie de gauche à droite, rtl de droite à gauche et auto laisse le navigateur déterminer la direction.",
        """<p dir="ltr">Hello World</p>
<p dir="rtl">مرحبا</p>""",
        "Le premier paragraphe utilise une direction gauche-droite et le second droite-gauche.",
        "Crée un paragraphe avec une direction de droite à gauche.",
        """<p dir="rtl">مرحبا</p>""",
        "Que signifie rtl ?",
        listOf("Right to Left", "Read Text Line", "Right Text Link"),
        0,
        "rtl signifie Right to Left, donc de droite à gauche."
    ),

    htmlLesson(
        "html-b-058",
        "Les métadonnées charset",
        "Déclarer l'encodage des caractères.",
        "La balise meta charset indique l'encodage utilisé par le document. UTF-8 permet de représenter correctement la plupart des caractères et alphabets utilisés sur Internet.",
        """<head>
    <meta charset="UTF-8">
</head>""",
        "Cette déclaration aide le navigateur à afficher correctement les accents et caractères spéciaux.",
        "Ajoute UTF-8 dans le head d'une page.",
        """<head>
    <meta charset="UTF-8">
</head>""",
        "Quel encodage est couramment recommandé pour les pages HTML ?",
        listOf("UTF-8", "ASCII uniquement", "Binaire"),
        0,
        "UTF-8 est l'encodage couramment recommandé pour HTML."
    ),

    htmlLesson(
        "html-b-059",
        "La meta description",
        "Décrire une page pour les moteurs de recherche.",
        "La meta description fournit un résumé de la page. Les moteurs de recherche peuvent l'utiliser comme extrait dans leurs résultats, sans garantir de l'afficher exactement.",
        """<head>
    <meta name="description" content="Apprenez HTML avec LENGE CODER.">
</head>""",
        "Le contenu de l'attribut content décrit brièvement la page.",
        "Ajoute une description pour un site de formation informatique.",
        """<meta name="description" content="Formations pratiques en informatique et programmation.">""",
        "Quel attribut contient le résumé de la page ?",
        listOf("content", "href", "src"),
        0,
        "content contient le texte de la description."
    ),

    htmlLesson(
        "html-b-060",
        "La meta viewport",
        "Adapter une page aux écrans mobiles.",
        "La meta viewport indique au navigateur comment adapter la largeur de la page à l'écran de l'appareil. Elle est essentielle pour une mise en page mobile correcte.",
        """<meta name="viewport" content="width=device-width, initial-scale=1.0">""",
        "width=device-width adapte la largeur à celle de l'écran et initial-scale définit le zoom initial.",
        "Ajoute la meta viewport dans le head d'une page.",
        """<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>""",
        "Que signifie width=device-width ?",
        listOf("Utiliser la largeur de l'écran", "Fixer la largeur à 1000 pixels", "Masquer le contenu"),
        0,
        "width=device-width adapte la largeur du document à celle de l'appareil."
    ),

    htmlLesson(
        "html-b-061",
        "Le favicon",
        "Ajouter une icône à l'onglet du navigateur.",
        "Un favicon est une petite icône associée à un site web. L'élément link placé dans head permet de déclarer son emplacement.",
        """<head>
    <link rel="icon" href="favicon.png" type="image/png">
</head>""",
        "Le navigateur utilise favicon.png comme icône du site lorsqu'il prend en charge ce format.",
        "Ajoute un favicon nommé logo.ico.",
        """<link rel="icon" href="logo.ico" type="image/x-icon">""",
        "Quel élément déclare le favicon ?",
        listOf("link", "img", "picture"),
        0,
        "link déclare la ressource favicon dans head."
    ),

    htmlLesson(
        "html-b-062",
        "L'attribut download",
        "Proposer le téléchargement d'un fichier.",
        "L'attribut download sur un lien demande au navigateur de télécharger la ressource liée plutôt que de simplement la naviguer. Le résultat dépend aussi du navigateur et du serveur.",
        """<a href="document.pdf" download>
    Télécharger le document
</a>""",
        "Le lien pointe vers document.pdf et demande son téléchargement.",
        "Crée un lien de téléchargement pour guide.pdf.",
        """<a href="guide.pdf" download>Télécharger le guide</a>""",
        "Quel attribut demande le téléchargement d'un fichier ?",
        listOf("download", "target", "alt"),
        0,
        "download demande au navigateur de télécharger la ressource."
    ),

    htmlLesson(
        "html-b-063",
        "Créer une ancre dans une page",
        "Naviguer directement vers une section.",
        "Un lien peut pointer vers un élément de la même page grâce à son identifiant. L'adresse du lien commence alors par # suivi de l'id.",
        """<a href="#contact">Aller au contact</a>

<h2 id="contact">Contact</h2>""",
        "Lorsque l'utilisateur clique sur le lien, le navigateur se déplace vers l'élément contact.",
        "Crée un lien vers une section ayant l'id services.",
        """<a href="#services">Nos services</a>
<h2 id="services">Services</h2>""",
        "Quel caractère précède l'id dans une ancre ?",
        listOf("#", "@", "&"),
        0,
        "Le caractère # précède l'id dans l'adresse d'une ancre."
    ),

    htmlLesson(
        "html-b-064",
        "Créer un lien vers un email",
        "Ouvrir un logiciel de messagerie.",
        "Le protocole mailto: permet de créer un lien qui demande au système d'ouvrir une application de messagerie avec une nouvelle adresse de destinataire.",
        """<a href="mailto:contact@example.com">
    Envoyer un email
</a>""",
        "Le lien demande l'ouverture du logiciel de messagerie configuré.",
        "Crée un lien email vers info@example.com.",
        """<a href="mailto:info@example.com">Nous écrire</a>""",
        "Quel protocole permet de créer un lien email ?",
        listOf("mailto:", "https:", "ftp:"),
        0,
        "mailto: est utilisé pour créer un lien vers une adresse email."
    ),

    htmlLesson(
        "html-b-065",
        "Créer un lien téléphonique",
        "Permettre d'appeler depuis un appareil compatible.",
        "Le protocole tel: permet de créer un lien téléphonique. Sur un téléphone compatible, le navigateur peut proposer d'appeler le numéro.",
        """<a href="tel:+260970000000">
    Appeler
</a>""",
        "Le lien demande à l'appareil de traiter le numéro comme un numéro de téléphone.",
        "Crée un lien pour appeler le numéro +260971234567.",
        """<a href="tel:+260971234567">Appeler maintenant</a>""",
        "Quel protocole sert aux liens téléphoniques ?",
        listOf("tel:", "mailto:", "file:"),
        0,
        "tel: sert à créer un lien vers un numéro de téléphone."
    ),

    htmlLesson(
        "html-b-066",
        "L'attribut srcset",
        "Proposer plusieurs tailles d'une image.",
        "srcset permet de fournir plusieurs variantes d'une image avec des indications de largeur ou de densité. Le navigateur choisit une ressource selon le contexte.",
        """<img
    src="photo-800.jpg"
    srcset="photo-400.jpg 400w, photo-800.jpg 800w"
    sizes="(max-width: 600px) 100vw, 800px"
    alt="Paysage">""",
        "Le navigateur peut choisir entre les images de 400 et 800 pixels selon les conditions et sizes.",
        "Crée une image proposant small.jpg en 400w et large.jpg en 1000w.",
        """<img src="large.jpg"
     srcset="small.jpg 400w, large.jpg 1000w"
     sizes="100vw"
     alt="Exemple">""",
        "Quel attribut propose plusieurs fichiers image ?",
        listOf("srcset", "alt", "title"),
        0,
        "srcset fournit plusieurs variantes d'une image."
    ),

    htmlLesson(
        "html-b-067",
        "L'élément picture",
        "Choisir une image selon les conditions d'affichage.",
        "picture permet de proposer plusieurs sources d'image. Les éléments source peuvent définir des conditions, et img fournit l'image de remplacement.",
        """<picture>
    <source media="(max-width: 600px)" srcset="mobile.jpg">
    <img src="desktop.jpg" alt="Présentation">
</picture>""",
        "Sur un écran correspondant à la condition, le navigateur peut utiliser mobile.jpg. Sinon, il utilise l'image de img.",
        "Propose une image mobile.png pour les écrans de 500 pixels maximum et une image de remplacement pc.png.",
        """<picture>
    <source media="(max-width: 500px)" srcset="mobile.png">
    <img src="pc.png" alt="Illustration">
</picture>""",
        "Quel élément fournit l'image de remplacement dans picture ?",
        listOf("img", "source", "figure"),
        0,
        "img fournit l'image de remplacement de picture."
    ),

    htmlLesson(
        "html-b-068",
        "Chargement différé des images",
        "Économiser des ressources au chargement.",
        "loading=\"lazy\" demande au navigateur de différer le chargement d'une image jusqu'à ce qu'elle approche de la zone visible. Il est particulièrement utile pour les images situées plus bas dans la page.",
        """<img src="photo.jpg" alt="Photo" loading="lazy">""",
        "Le navigateur peut attendre que l'image approche de l'écran avant de la charger.",
        "Ajoute loading lazy à une image nommée galerie.jpg.",
        """<img src="galerie.jpg" alt="Galerie" loading="lazy">""",
        "Quelle valeur active le chargement différé ?",
        listOf("lazy", "fast", "hidden"),
        0,
        "loading=\"lazy\" demande un chargement différé."
    ),

    htmlLesson(
        "html-b-069",
        "Contrôler les dimensions d'une image",
        "Définir la largeur et la hauteur d'une image.",
        "Les attributs width et height permettent de déclarer les dimensions intrinsèques d'une image en pixels. Ils aident aussi le navigateur à réserver l'espace avant son chargement.",
        """<img src="logo.png"
     alt="Logo"
     width="300"
     height="150">""",
        "L'image déclare une largeur de 300 pixels et une hauteur de 150 pixels.",
        "Crée une image de 200 pixels de largeur et 100 pixels de hauteur.",
        """<img src="photo.png" alt="Photo" width="200" height="100">""",
        "Quel attribut définit la hauteur ?",
        listOf("height", "width", "src"),
        0,
        "height définit la hauteur intrinsèque de l'image."
    ),

    htmlLesson(
        "html-b-070",
        "La balise audio",
        "Intégrer un fichier audio dans une page.",
        "L'élément audio permet d'intégrer un son. L'attribut controls affiche les commandes de lecture, de pause et de volume.",
        """<audio controls>
    <source src="musique.mp3" type="audio/mpeg">
    Votre navigateur ne prend pas en charge cet audio.
</audio>""",
        "Le navigateur affiche un lecteur audio et charge le fichier musique.mp3.",
        "Intègre un fichier podcast.mp3 avec les commandes visibles.",
        """<audio controls>
    <source src="podcast.mp3" type="audio/mpeg">
</audio>""",
        "Quel attribut affiche les commandes du lecteur audio ?",
        listOf("controls", "autoplay", "width"),
        0,
        "controls affiche les commandes du lecteur."
    ),

    htmlLesson(
        "html-b-071",
        "La balise video",
        "Intégrer une vidéo dans une page web.",
        "L'élément video permet d'intégrer une vidéo. controls affiche les commandes et width peut définir la largeur du lecteur.",
        """<video controls width="500">
    <source src="cours.mp4" type="video/mp4">
    Votre navigateur ne prend pas en charge cette vidéo.
</video>""",
        "Le navigateur affiche un lecteur vidéo de largeur déclarée à 500 pixels.",
        "Intègre une vidéo introduction.mp4 avec les commandes visibles.",
        """<video controls width="400">
    <source src="introduction.mp4" type="video/mp4">
</video>""",
        "Quel élément HTML intègre une vidéo ?",
        listOf("video", "audio", "source"),
        0,
        "video est l'élément utilisé pour intégrer une vidéo."
    ),

    htmlLesson(
        "html-b-072",
        "Les sous-titres avec track",
        "Ajouter des sous-titres à une vidéo.",
        "L'élément track ajoute une piste de texte à un élément audio ou video. Il peut fournir des sous-titres au format WebVTT.",
        """<video controls>
    <source src="cours.mp4" type="video/mp4">
    <track src="fr.vtt"
           kind="subtitles"
           srclang="fr"
           label="Français"
           default>
</video>""",
        "La piste fr.vtt contient les sous-titres français. Le fichier doit être au format WebVTT.",
        "Ajoute une piste de sous-titres anglais nommée en.vtt.",
        """<track src="en.vtt"
       kind="subtitles"
       srclang="en"
       label="English">""",
        "Quel élément ajoute une piste de sous-titres ?",
        listOf("track", "caption", "source"),
        0,
        "track permet d'ajouter une piste de texte comme des sous-titres."
    ),

    htmlLesson(
        "html-b-073",
        "Intégrer une page avec iframe",
        "Afficher une autre page dans une zone intégrée.",
        "iframe permet d'intégrer une autre page HTML dans la page actuelle. Certains sites interdisent cet affichage à travers leurs règles de sécurité.",
        """<iframe
    src="https://example.com"
    width="600"
    height="300"
    title="Exemple de page">
</iframe>""",
        "Le navigateur affiche une zone intégrée qui tente de charger l'adresse indiquée.",
        "Crée une iframe de 400 par 250 pixels avec un titre descriptif.",
        """<iframe src="https://example.com"
        width="400"
        height="250"
        title="Site exemple"></iframe>""",
        "Quel élément intègre une autre page web ?",
        listOf("iframe", "frame", "embedtext"),
        0,
        "iframe permet d'intégrer une autre page web."
    ),

    htmlLesson(
        "html-b-074",
        "Sécuriser les liens avec target blank",
        "Ouvrir un lien dans un nouvel onglet avec une protection adaptée.",
        "target=\"_blank\" demande généralement l'ouverture du lien dans un nouvel onglet. rel=\"noopener\" empêche la nouvelle page d'accéder à window.opener. On peut aussi utiliser noreferrer selon le besoin.",
        """<a href="https://example.com"
   target="_blank"
   rel="noopener noreferrer">
   Visiter le site
</a>""",
        "Le lien demande un nouvel onglet et ajoute des protections adaptées.",
        "Crée un lien vers example.com qui s'ouvre dans un nouvel onglet avec noopener.",
        """<a href="https://example.com"
   target="_blank"
   rel="noopener">
   Ouvrir
</a>""",
        "Quel attribut indique l'ouverture dans un nouvel onglet ?",
        listOf("target=\"_blank\"", "download", "alt"),
        0,
        "target=\"_blank\" demande l'ouverture dans un nouvel onglet."
    ),

    htmlLesson(
        "html-b-075",
        "Projet pratique : page de présentation",
        "Assembler les éléments HTML appris dans une page complète.",
        "Une page structurée combine les métadonnées, un en-tête, une navigation, un contenu principal, des sections, des médias et un pied de page. Chaque élément doit être choisi selon son rôle.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Présentation de LENGE CODER">
    <title>LENGE CODER</title>
</head>
<body>
    <header>
        <h1>LENGE CODER</h1>
        <p>LEARN • CODE • BUILD</p>
    </header>

    <nav>
        <a href="#cours">Cours</a>
        <a href="#contact">Contact</a>
    </nav>

    <main>
        <section id="cours">
            <h2>Nos cours</h2>
            <p>Apprenez la programmation.</p>
        </section>

        <section id="contact">
            <h2>Contact</h2>
            <a href="mailto:contact@example.com">Nous écrire</a>
        </section>
    </main>

    <footer>
        <p>&copy; 2026 LENGE TECHNOLOGIES</p>
    </footer>
</body>
</html>""",
        "Le document déclare le français, configure l'affichage mobile, ajoute une description, puis organise le contenu avec header, nav, main, section et footer.",
        "Crée une page de présentation pour ton portfolio. Elle doit contenir un titre, une navigation, une section À propos, une image avec texte alternatif et un pied de page.",
        """<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mon Portfolio</title>
</head>
<body>
    <header>
        <h1>Mon Portfolio</h1>
    </header>

    <nav>
        <a href="#apropos">À propos</a>
    </nav>

    <main>
        <section id="apropos">
            <h2>À propos</h2>
            <img src="profil.jpg" alt="Photo de présentation">
            <p>Bienvenue dans mon portfolio.</p>
        </section>
    </main>

    <footer>
        <p>Copyright 2026</p>
    </footer>
</body>
</html>""",
        "Quel élément représente le contenu principal d'une page ?",
        listOf("main", "footer", "aside"),
        0,
        "main identifie le contenu principal de la page."
    )

)
