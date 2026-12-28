package com.lenge.coder

private fun cssAdvancedLesson(
    id: String,
    title: String,
    titleEn: String,
    objective: String,
    objectiveEn: String,
    explanation: String,
    explanationEn: String,
    code: String,
    walkthrough: String,
    walkthroughEn: String,
    exercise: String,
    exerciseEn: String,
    correction: String,
    correctionEn: String,
    question: String,
    answers: List<String>,
    correct: Int,
    quizExplanation: String,
    questionEn: String,
    answersEn: List<String>,
    quizExplanationEn: String
): LearningLesson {
    return LearningLesson(
        id = id,
        title = title,
        titleEn = titleEn,
        objective = objective,
        objectiveEn = objectiveEn,
        explanation = explanation,
        explanationEn = explanationEn,
        exampleCode = code,
        codeWalkthrough = walkthrough,
        codeWalkthroughEn = walkthroughEn,
        exercise = exercise,
        exerciseEn = exerciseEn,
        correction = correction,
        correctionEn = correctionEn,
        quiz = listOf(
            QuizQuestion(
                question = question,
                answers = answers,
                correctAnswerIndex = correct,
                explanation = quizExplanation,
                questionEn = questionEn,
                answersEn = answersEn,
                explanationEn = quizExplanationEn
            )
        )
    )
}

fun cssAdvancedLessonsPart1(): List<LearningLesson> = listOf(

cssAdvancedLesson(
"css-a-001","Architecture CSS à grande échelle","CSS architecture at scale",
"Organiser une feuille de style pour une application complexe.",
"Organize stylesheets for a complex application.",
"Une architecture CSS solide sépare les fondations, les composants, les mises en page et les utilitaires. Cette séparation réduit les conflits et facilite la maintenance.",
"A strong CSS architecture separates foundations, components, layouts, and utilities. This reduces conflicts and improves maintainability.",
"""
/* foundations */
:root { --brand: #1769ff; }

/* components */
.button { background: var(--brand); }

/* utilities */
.text-center { text-align: center; }
""",
"Les variables définissent les fondations. Le composant button consomme la couleur. La classe utilitaire reste indépendante.",
"Variables define the foundations. The button component consumes the color. The utility class remains independent.",
"Propose une structure CSS séparant tokens, composants et utilitaires.",
"Design a CSS structure separating tokens, components, and utilities.",
"Crée trois fichiers : tokens.css, components.css et utilities.css, puis importe-les dans cet ordre.",
"Create three files: tokens.css, components.css, and utilities.css, then import them in that order.",
"Déclare les variables dans tokens.css, les règles de composants dans components.css et les classes réutilisables dans utilities.css.",
"Declare variables in tokens.css, component rules in components.css, and reusable classes in utilities.css.",
"Quel est l'objectif principal d'une architecture CSS ?",
listOf("Augmenter le nombre de sélecteurs","Réduire les conflits et faciliter la maintenance","Supprimer les classes","Remplacer HTML"),
1,"Une architecture claire limite les effets de bord et facilite les évolutions.",
"What is the main purpose of CSS architecture?",
listOf("Increase the number of selectors","Reduce conflicts and improve maintenance","Remove classes","Replace HTML"),
1,"A clear architecture limits side effects and makes changes easier."
),

cssAdvancedLesson(
"css-a-002","Méthodologie BEM","BEM methodology",
"Créer des noms de classes prévisibles avec BEM.",
"Create predictable class names with BEM.",
"BEM signifie Block Element Modifier. Un bloc représente un composant autonome, un élément une partie de ce bloc et un modificateur une variante.",
"BEM stands for Block Element Modifier. A block is an independent component, an element is part of that block, and a modifier represents a variation.",
"""
.card { padding: 1rem; }
.card__title { font-weight: 700; }
.card--featured { border: 2px solid blue; }
""",
"card est le bloc, __title est un élément et --featured est un modificateur.",
"card is the block, __title is an element, and --featured is a modifier.",
"Crée un composant menu avec un élément item et une variante active.",
"Create a menu component with an item element and an active variation.",
"""
.menu {}
.menu__item {}
.menu__item--active {}
""",
"Les trois classes suivent la convention BEM et rendent la relation entre les éléments explicite.",
"The three classes follow BEM conventions and make the relationships explicit.",
"Quel symbole BEM introduit généralement un modificateur ?",
listOf("__","--","##","::"),
1,"Le double tiret introduit un modificateur BEM.",
"Which symbol usually introduces a BEM modifier?",
listOf("__","--","##","::"),
1,"The double hyphen introduces a BEM modifier."
),

cssAdvancedLesson(
"css-a-003","Cascade Layers","Cascade layers",
"Contrôler les priorités CSS avec @layer.",
"Control CSS priority with @layer.",
"Les cascade layers permettent de définir des couches de priorité. Dans des couches déclarées, l'ordre des couches compte avant la spécificité habituelle des sélecteurs.",
"Cascade layers define priority layers. Among normal declarations in layers, layer order is considered before ordinary selector specificity.",
"""
@layer reset, base, components, utilities;

@layer base {
  #title { color: navy; }
}

@layer utilities {
  .text-red { color: red; }
}
""",
"La couche utilities est déclarée après base. Pour les déclarations normales entre ces couches, utilities gagne.",
"The utilities layer is declared after base. For normal declarations between these layers, utilities wins.",
"Déclare une couche components après base et place un bouton dedans.",
"Declare a components layer after base and put a button rule inside it.",
"""
@layer base, components;

@layer components {
  .button { padding: 1rem; }
}
""",
"La déclaration de l'ordre des couches rend leur priorité prévisible.",
"Declaring the layer order makes priority predictable.",
"Quelle règle permet de créer une couche CSS ?",
listOf("@media","@layer","@supports","@scope"),
1,"@layer définit une couche de cascade.",
"Which rule creates a CSS cascade layer?",
listOf("@media","@layer","@supports","@scope"),
1,"@layer defines a cascade layer."
),

cssAdvancedLesson(
"css-a-004","Sélecteurs :is() et :where()","The :is() and :where() selectors",
"Réduire la répétition dans les sélecteurs complexes.",
"Reduce repetition in complex selectors.",
":is() regroupe plusieurs sélecteurs et prend la spécificité du sélecteur le plus spécifique de sa liste. :where() regroupe aussi, mais sa spécificité est toujours nulle.",
":is() groups selectors and takes the specificity of the most specific selector in its list. :where() also groups selectors, but always has zero specificity.",
"""
:is(header, footer) a {
  color: blue;
}

:where(article, section) h2 {
  margin-block: 1rem;
}
""",
":is() cible les liens dans header ou footer. :where() cible les titres dans article ou section sans ajouter de spécificité.",
":is() targets links inside header or footer. :where() targets headings inside article or section without adding specificity.",
"Utilise :where() pour appliquer une marge aux titres h2 et h3 d'un article.",
"Use :where() to apply a margin to h2 and h3 headings inside an article.",
"""
article :where(h2, h3) {
  margin-block: 1rem;
}
""",
":where() garde une spécificité nulle, ce qui facilite les surcharges.",
":where() keeps zero specificity, making overrides easier.",
"Quelle est la spécificité de :where() ?",
listOf("Très élevée","Égale à un ID","Toujours zéro","Dépend du nombre d'éléments"),
2,"La spécificité de :where() est toujours nulle.",
"What is the specificity of :where()?",
listOf("Very high","Equal to an ID","Always zero","Depends on element count"),
2,"The specificity of :where() is always zero."
),

cssAdvancedLesson(
"css-a-005","Sélecteur :has()","The :has() selector",
"Styliser un élément selon son contenu descendant.",
"Style an element based on its descendants.",
":has() est un sélecteur relationnel. Il permet de sélectionner un élément parent ou conteneur selon la présence d'un descendant correspondant.",
":has() is a relational selector. It lets you select a parent or container based on the presence of a matching descendant.",
"""
.card:has(img) {
  display: grid;
  grid-template-columns: 8rem 1fr;
}

form:has(input:invalid) {
  border: 1px solid crimson;
}
""",
"La première règle transforme les cartes contenant une image. La deuxième détecte un formulaire contenant un champ invalide.",
"The first rule changes cards containing an image. The second detects a form containing an invalid field.",
"Ajoute une bordure à une carte qui contient un élément avec la classe warning.",
"Add a border to a card containing an element with the warning class.",
"""
.card:has(.warning) {
  border: 2px solid orange;
}
""",
":has(.warning) sélectionne la carte si un descendant correspond à .warning.",
":has(.warning) selects the card if a descendant matches .warning.",
"Que permet principalement :has() ?",
listOf("Créer une animation","Sélectionner selon un descendant","Importer une police","Déclarer une variable"),
1,":has() permet une sélection relationnelle basée sur les descendants.",
"What does :has() mainly allow?",
listOf("Create an animation","Select based on a descendant","Import a font","Declare a variable"),
1,":has() enables relational selection based on descendants."
),

cssAdvancedLesson(
"css-a-006","Sélecteur :nth-child() avancé","Advanced :nth-child()",
"Créer des motifs de sélection avec des expressions.",
"Create selection patterns using expressions.",
":nth-child() accepte des expressions comme 2n, 2n+1 ou des nombres précis. Il peut aussi recevoir of suivi d'un sélecteur pour filtrer les éléments comptés.",
":nth-child() accepts expressions such as 2n, 2n+1, or exact numbers. It can also use of followed by a selector to filter counted elements.",
"""
li:nth-child(3n) {
  background: #eef4ff;
}

.item:nth-child(2 of .visible) {
  font-weight: bold;
}
""",
"3n cible chaque troisième élément. La syntaxe of .visible compte uniquement les éléments correspondants.",
"3n targets every third item. The of .visible syntax counts only matching elements.",
"Colorie chaque deuxième ligne d'un tableau.",
"Color every second row in a table.",
"""
tr:nth-child(even) {
  background: #f2f5fa;
}
""",
"even correspond aux positions paires. odd correspond aux positions impaires.",
"even matches even positions. odd matches odd positions.",
"Que signifie 3n dans :nth-child(3n) ?",
listOf("Chaque élément","Chaque troisième élément","Les trois premiers","Le dernier élément"),
1,"3n sélectionne les positions 3, 6, 9 et ainsi de suite.",
"What does 3n mean in :nth-child(3n)?",
listOf("Every element","Every third element","The first three","The last element"),
1,"3n selects positions 3, 6, 9, and so on."
),

cssAdvancedLesson(
"css-a-007","Portée avec @scope","Scoping with @scope",
"Limiter les styles à une partie précise du document.",
"Limit styles to a specific part of a document.",
"@scope limite la portée des sélecteurs à une racine donnée. Cela permet d'éviter que les styles d'un composant affectent accidentellement d'autres parties de la page.",
"@scope limits selector matching to a defined root. This helps prevent component styles from accidentally affecting other parts of a page.",
"""
@scope (.profile-card) {
  h2 { color: navy; }
  p { line-height: 1.6; }
}
""",
"Les règles h2 et p ne s'appliquent que dans la portée de .profile-card.",
"The h2 and p rules apply only inside the .profile-card scope.",
"Limite les styles des liens à un composant nommé .sidebar.",
"Limit link styles to a component named .sidebar.",
"""
@scope (.sidebar) {
  a { text-decoration: none; }
}
""",
"La racine .sidebar définit le périmètre des règles.",
"The .sidebar root defines the scope of the rules.",
"Quel est l'intérêt principal de @scope ?",
listOf("Compresser les images","Limiter la portée des styles","Créer des variables","Remplacer les media queries"),
1,"@scope aide à isoler les styles dans une zone du document.",
"What is the main benefit of @scope?",
listOf("Compress images","Limit style scope","Create variables","Replace media queries"),
1,"@scope helps isolate styles within a document region."
),

cssAdvancedLesson(
"css-a-008","Propriétés logiques CSS","CSS logical properties",
"Créer des interfaces adaptées aux directions d'écriture.",
"Build interfaces adapted to writing directions.",
"Les propriétés logiques comme margin-inline et padding-block suivent le sens d'écriture. Elles sont plus adaptées aux langues de droite à gauche que les propriétés physiques left et right.",
"Logical properties such as margin-inline and padding-block follow the writing direction. They are more suitable for right-to-left languages than physical left and right properties.",
"""
.card {
  padding-inline: 1.5rem;
  margin-block: 2rem;
  border-inline-start: 4px solid blue;
}
""",
"inline représente l'axe du texte. block représente l'axe perpendiculaire au texte.",
"inline represents the text axis. block represents the axis perpendicular to the text.",
"Remplace margin-left par une propriété logique pour un espacement au début de l'axe inline.",
"Replace margin-left with a logical property for spacing at the start of the inline axis.",
"""
.card {
  margin-inline-start: 1rem;
}
""",
"margin-inline-start respecte automatiquement la direction d'écriture.",
"margin-inline-start automatically respects the writing direction.",
"Quelle propriété logique remplace généralement margin-left au début de l'axe inline ?",
listOf("margin-top","margin-inline-start","padding-block","border-bottom"),
1,"margin-inline-start suit la direction d'écriture.",
"Which logical property generally replaces margin-left at the inline start?",
listOf("margin-top","margin-inline-start","padding-block","border-bottom"),
1,"margin-inline-start follows the writing direction."
),

cssAdvancedLesson(
"css-a-009","Systèmes de variables CSS","CSS custom property systems",
"Construire un système de design avec des tokens.",
"Build a design system with tokens.",
"Les propriétés personnalisées CSS stockent des valeurs réutilisables. Elles peuvent être redéfinies sur un composant ou un thème et lues avec var().",
"CSS custom properties store reusable values. They can be overridden on a component or theme and read with var().",
"""
:root {
  --space-unit: 0.5rem;
  --space-2: calc(var(--space-unit) * 2);
  --space-4: calc(var(--space-unit) * 4);
}

.panel { padding: var(--space-4); }
""",
"Une unité centrale alimente plusieurs espacements. Modifier --space-unit adapte tout le système.",
"A central unit feeds multiple spacing values. Changing --space-unit updates the whole system.",
"Crée un token --radius-card et utilise-le sur une carte.",
"Create a --radius-card token and use it on a card.",
"""
:root { --radius-card: 1rem; }
.card { border-radius: var(--radius-card); }
""",
"La valeur est définie une fois puis réutilisée dans les composants.",
"The value is defined once and reused across components.",
"Quelle fonction lit une propriété personnalisée ?",
listOf("calc()","var()","url()","attr()"),
1,"var() récupère la valeur d'une propriété personnalisée.",
"Which function reads a custom property?",
listOf("calc()","var()","url()","attr()"),
1,"var() retrieves the value of a custom property."
),

cssAdvancedLesson(
"css-a-010","Valeurs de repli des variables","Custom property fallbacks",
"Prévoir une valeur de remplacement robuste.",
"Provide a robust fallback value.",
"La fonction var() accepte une valeur de repli après une virgule. Elle est utilisée si la propriété personnalisée n'est pas définie ou est invalide dans ce contexte.",
"The var() function accepts a fallback after a comma. It is used when the custom property is undefined or invalid in that context.",
"""
.button {
  color: var(--button-text, white);
  background: var(--button-bg, #1769ff);
}
""",
"Si --button-bg manque, le bleu de remplacement est utilisé.",
"If --button-bg is missing, the fallback blue is used.",
"Ajoute une valeur de repli noire à la couleur du texte.",
"Add a black fallback value to the text color.",
"""
.title {
  color: var(--title-color, black);
}
""",
"La valeur black est utilisée lorsque --title-color n'est pas disponible.",
"The black value is used when --title-color is unavailable.",
"Quand la valeur de repli de var() est-elle utilisée ?",
listOf("À chaque fois","Quand la variable est absente ou invalide","Uniquement au survol","Pendant l'impression"),
1,"La valeur de repli couvre les variables absentes ou invalides.",
"When is a var() fallback used?",
listOf("Always","When the variable is missing or invalid","Only on hover","During printing"),
1,"The fallback covers missing or invalid custom properties."
),

cssAdvancedLesson(
"css-a-011","Fonction calc()","The calc() function",
"Combiner des unités dans une expression CSS.",
"Combine units in a CSS expression.",
"calc() effectue des calculs entre valeurs compatibles. Elle permet par exemple de soustraire une largeur fixe d'une largeur relative.",
"calc() performs calculations between compatible values. For example, it can subtract a fixed width from a relative width.",
"""
.sidebar {
  width: 18rem;
}

.main {
  width: calc(100% - 18rem);
}
""",
"La zone principale prend toute la largeur disponible moins celle de la barre latérale.",
"The main area takes the available width minus the sidebar width.",
"Crée une largeur égale à 100% moins 3rem.",
"Create a width equal to 100% minus 3rem.",
"""
.container {
  width: calc(100% - 3rem);
}
""",
"calc() permet de combiner le pourcentage et l'unité rem.",
"calc() allows the percentage and rem unit to be combined.",
"Quelle fonction réalise un calcul CSS ?",
listOf("var()","calc()","minmax()","repeat()"),
1,"calc() effectue des opérations mathématiques dans les valeurs CSS.",
"Which function performs CSS calculations?",
listOf("var()","calc()","minmax()","repeat()"),
1,"calc() performs mathematical operations in CSS values."
),

cssAdvancedLesson(
"css-a-012","Fonctions min(), max() et clamp()","min(), max(), and clamp() functions",
"Créer des dimensions adaptatives avec des limites.",
"Create responsive dimensions with constraints.",
"min() choisit la plus petite valeur, max() la plus grande et clamp() maintient une valeur entre un minimum et un maximum.",
"min() chooses the smallest value, max() the largest, and clamp() keeps a value between a minimum and maximum.",
"""
h1 {
  font-size: clamp(2rem, 5vw, 4rem);
}

.container {
  width: min(90%, 75rem);
}
""",
"Le titre grandit avec la fenêtre mais reste entre 2rem et 4rem. Le conteneur ne dépasse pas 75rem.",
"The heading grows with the viewport but stays between 2rem and 4rem. The container never exceeds 75rem.",
"Crée une taille de police fluide entre 1rem et 2rem.",
"Create a fluid font size between 1rem and 2rem.",
"""
p {
  font-size: clamp(1rem, 2vw, 2rem);
}
""",
"clamp() définit la limite basse, la valeur fluide et la limite haute.",
"clamp() defines the lower limit, fluid value, and upper limit.",
"Quel est l'ordre des arguments de clamp() ?",
listOf("Maximum, minimum, valeur","Minimum, valeur préférée, maximum","Valeur, maximum, minimum","Trois pourcentages obligatoires"),
1,"clamp() suit l'ordre minimum, valeur préférée, maximum.",
"What is the argument order of clamp()?",
listOf("Maximum, minimum, value","Minimum, preferred value, maximum","Value, maximum, minimum","Three required percentages"),
1,"clamp() follows minimum, preferred value, maximum."
),

cssAdvancedLesson(
"css-a-013","Unités container query","Container query units",
"Dimensionner un composant selon son conteneur.",
"Size a component relative to its container.",
"Les unités cqi et cqb dépendent des dimensions inline et block du conteneur de requête. Elles permettent de créer des composants réutilisables indépendamment de la fenêtre.",
"The cqi and cqb units depend on the inline and block dimensions of a query container. They allow reusable components independent of the viewport.",
"""
.wrapper {
  container-type: inline-size;
}

.card-title {
  font-size: clamp(1rem, 5cqi, 2rem);
}
""",
"Le titre adapte sa taille à la largeur du conteneur, pas directement à celle de l'écran.",
"The heading adapts to the container width, not directly to the screen width.",
"Fais varier le padding horizontal selon la largeur du conteneur.",
"Make horizontal padding vary according to container width.",
"""
.panel {
  padding-inline: 4cqi;
}
""",
"4cqi représente quatre pour cent de la dimension inline du conteneur.",
"4cqi represents four percent of the container's inline dimension.",
"Quelle unité dépend de la dimension inline du conteneur ?",
listOf("vw","cqi","vh","rem"),
1,"cqi est liée à la dimension inline du conteneur.",
"Which unit depends on the container's inline dimension?",
listOf("vw","cqi","vh","rem"),
1,"cqi is tied to the container's inline dimension."
),

cssAdvancedLesson(
"css-a-014","Container queries","Container queries",
"Adapter un composant à son espace disponible.",
"Adapt a component to its available space.",
"container-type crée un conteneur de requête. @container applique ensuite des règles selon sa taille, ce qui est utile pour les composants intégrés dans plusieurs mises en page.",
"container-type creates a query container. @container then applies rules based on its size, which is useful for components embedded in different layouts.",
"""
.card-wrapper {
  container-type: inline-size;
}

@container (min-width: 40rem) {
  .card {
    display: grid;
    grid-template-columns: 1fr 2fr;
  }
}
""",
"Quand le conteneur atteint 40rem, la carte passe en deux colonnes.",
"When the container reaches 40rem, the card switches to two columns.",
"Fais passer une carte en deux colonnes lorsque son conteneur dépasse 500px.",
"Make a card switch to two columns when its container exceeds 500px.",
"""
.card-shell { container-type: inline-size; }

@container (min-width: 500px) {
  .card { display: grid; grid-template-columns: 1fr 1fr; }
}
""",
"La requête observe le conteneur card-shell plutôt que la fenêtre.",
"The query observes the card-shell container rather than the viewport.",
"Quelle règle applique des styles selon la taille d'un conteneur ?",
listOf("@media","@container","@supports","@keyframes"),
1,"@container permet les container queries.",
"Which rule applies styles based on a container's size?",
listOf("@media","@container","@supports","@keyframes"),
1,"@container enables container queries."
),

cssAdvancedLesson(
"css-a-015","Container style queries","Container style queries",
"Appliquer des styles selon les propriétés du conteneur.",
"Apply styles based on container properties.",
"Les style queries permettent de tester certaines valeurs de style personnalisées du conteneur. Elles peuvent servir à adapter un composant selon un thème ou un état défini par un token.",
"Style queries can test certain custom property values on a container. They can adapt a component based on a theme or state defined by a token.",
"""
.card-shell {
  --theme: dark;
  container-type: normal;
}

@container style(--theme: dark) {
  .card { color: white; background: #172033; }
}
""",
"Le composant adopte un thème sombre lorsque le conteneur expose le token correspondant. Le support doit être vérifié dans les navigateurs ciblés.",
"The component adopts a dark theme when the container exposes the matching token. Support should be checked in target browsers.",
"Décris une règle de thème clair fondée sur un token --theme.",
"Describe a light-theme rule based on a --theme token.",
"""
@container style(--theme: light) {
  .card { color: #172033; background: white; }
}
""",
"La condition teste la valeur du token sur le conteneur.",
"The condition tests the token value on the container.",
"Que teste une style query ?",
listOf("La taille de l'écran","Une valeur de style du conteneur","La vitesse réseau","Le nombre de classes"),
1,"Une style query examine une condition de style du conteneur.",
"What does a style query test?",
listOf("Screen size","A container style value","Network speed","Number of classes"),
1,"A style query examines a container style condition."
),

cssAdvancedLesson(
"css-a-016","Grilles imbriquées","Nested CSS Grid layouts",
"Créer une architecture de grille à plusieurs niveaux.",
"Build a multi-level grid architecture.",
"Une grille peut contenir un autre élément qui devient lui-même un conteneur grid. Les grilles imbriquées permettent de composer des interfaces complexes.",
"A grid item can itself become another grid container. Nested grids allow complex interfaces to be composed.",
"""
.dashboard {
  display: grid;
  grid-template-columns: 16rem 1fr;
}

.main {
  display: grid;
  grid-template-rows: auto 1fr;
  gap: 1rem;
}
""",
"dashboard définit deux colonnes. main organise ensuite son propre contenu en lignes.",
"dashboard defines two columns. main then organizes its own content into rows.",
"Crée une grille principale avec une barre latérale et une grille interne de trois cartes.",
"Create a main grid with a sidebar and an inner grid of three cards.",
"""
.layout { display: grid; grid-template-columns: 15rem 1fr; }
.cards { display: grid; grid-template-columns: repeat(3, 1fr); gap: 1rem; }
""",
"Les deux conteneurs possèdent des responsabilités de mise en page distinctes.",
"The two containers have separate layout responsibilities.",
"Un élément grid peut-il devenir lui-même un conteneur grid ?",
listOf("Non","Oui","Uniquement avec JavaScript","Uniquement dans une table"),
1,"Un élément grid peut recevoir display: grid et créer une grille imbriquée.",
"Can a grid item itself become a grid container?",
listOf("No","Yes","Only with JavaScript","Only inside a table"),
1,"A grid item can use display: grid to create a nested grid."
),

cssAdvancedLesson(
"css-a-017","Sous-grilles avec subgrid","Subgrids with subgrid",
"Aligner les éléments internes sur la grille parente.",
"Align inner items with the parent grid.",
"subgrid permet à une grille imbriquée de reprendre les pistes de la grille parente sur un axe. Cela aide à aligner les titres, contenus et pieds de cartes entre plusieurs éléments.",
"subgrid lets a nested grid inherit tracks from its parent on an axis. It helps align headings, content, and card footers across multiple items.",
"""
.cards {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
}

.card {
  display: grid;
  grid-row: span 3;
  grid-template-rows: subgrid;
}
""",
"Chaque carte partage les lignes de la grille parente sur les lignes qu'elle occupe.",
"Each card shares the parent grid's row tracks across the rows it spans.",
"Explique comment utiliser subgrid pour aligner les titres de trois cartes.",
"Explain how to use subgrid to align the headings of three cards.",
"Définis une grille parente et fais hériter les lignes des cartes avec grid-template-rows: subgrid.",
"Define a parent grid and let cards inherit rows with grid-template-rows: subgrid.",
"subgrid évite de recalculer séparément des hauteurs pour chaque carte.",
"subgrid avoids calculating separate heights for each card.",
"Quelle déclaration active une sous-grille sur les lignes ?",
listOf("grid-template-rows: inherit","grid-template-rows: subgrid","display: subgrid","grid: nested"),
1,"grid-template-rows: subgrid reprend les pistes de lignes du parent.",
"Which declaration enables a row subgrid?",
listOf("grid-template-rows: inherit","grid-template-rows: subgrid","display: subgrid","grid: nested"),
1,"grid-template-rows: subgrid inherits the parent's row tracks."
),

cssAdvancedLesson(
"css-a-018","Grille avec minmax()","Grid with minmax()",
"Créer des pistes flexibles avec des bornes.",
"Create flexible tracks with minimum and maximum bounds.",
"minmax() définit une taille minimale et maximale pour une piste de grille. Associée à repeat() et auto-fit, elle permet des grilles adaptatives.",
"minmax() defines minimum and maximum sizes for a grid track. Combined with repeat() and auto-fit, it enables responsive grids.",
"""
.gallery {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(14rem, 1fr));
  gap: 1rem;
}
""",
"Chaque colonne mesure au moins 14rem et peut grandir pour occuper l'espace.",
"Each column is at least 14rem wide and can grow to fill available space.",
"Crée une grille de cartes avec une largeur minimale de 220px.",
"Create a card grid with a minimum width of 220px.",
"""
.cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 1rem;
}
""",
"auto-fit adapte le nombre de colonnes selon l'espace disponible.",
"auto-fit adjusts the number of columns based on available space.",
"Quel est le rôle de minmax() ?",
listOf("Définir une taille minimale et maximale","Créer une animation","Changer la police","Cacher un élément"),
0,"minmax() encadre la taille d'une piste.",
"What is the role of minmax()?",
listOf("Define minimum and maximum sizes","Create an animation","Change the font","Hide an element"),
0,"minmax() bounds a track's size."
),

cssAdvancedLesson(
"css-a-019","auto-fit et auto-fill","auto-fit and auto-fill",
"Comprendre les colonnes automatiques de Grid.",
"Understand automatic Grid columns.",
"auto-fill conserve autant de pistes que possible, même si elles restent vides. auto-fit réduit les pistes vides afin que les éléments présents puissent occuper davantage d'espace.",
"auto-fill keeps as many tracks as possible, even if they remain empty. auto-fit collapses empty tracks so present items can use more space.",
"""
.grid-fit {
  grid-template-columns: repeat(auto-fit, minmax(12rem, 1fr));
}

.grid-fill {
  grid-template-columns: repeat(auto-fill, minmax(12rem, 1fr));
}
""",
"Compare les deux grilles avec peu d'éléments et une grande largeur disponible.",
"Compare both grids with few items and plenty of available width.",
"Explique quel comportement tu souhaites pour une galerie de cartes peu remplie.",
"Explain which behavior you want for a gallery with few cards.",
"Utilise auto-fit si les cartes présentes doivent s'étendre pour remplir l'espace disponible.",
"Use auto-fit if the existing cards should expand to fill available space.",
"auto-fit réduit les pistes vides, contrairement au comportement conservé par auto-fill.",
"auto-fit collapses empty tracks, unlike the tracks retained by auto-fill.",
"Quelle valeur réduit les pistes vides ?",
listOf("auto-fill","auto-fit","fixed","inherit"),
1,"auto-fit réduit les pistes vides afin de distribuer l'espace.",
"Which value collapses empty tracks?",
listOf("auto-fill","auto-fit","fixed","inherit"),
1,"auto-fit collapses empty tracks to distribute space."
),

cssAdvancedLesson(
"css-a-020","Grid auto-placement","Grid auto-placement",
"Contrôler le placement automatique des éléments.",
"Control automatic item placement.",
"grid-auto-flow définit comment les éléments non positionnés sont placés. row remplit les lignes, column remplit les colonnes et dense peut combler certains espaces libres.",
"grid-auto-flow defines how unpositioned items are placed. row fills rows, column fills columns, and dense may fill some available gaps.",
"""
.grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  grid-auto-flow: row dense;
}
""",
"Les éléments sont placés par lignes. dense tente de combler les trous avec les éléments suivants.",
"Items are placed by rows. dense attempts to fill gaps with later items.",
"Crée une grille qui place automatiquement les éléments par colonnes.",
"Create a grid that automatically places items by columns.",
"""
.grid {
  display: grid;
  grid-auto-flow: column;
  grid-template-rows: repeat(3, 8rem);
}
""",
"column fait progresser le placement dans les colonnes.",
"column advances placement through columns.",
"Quelle propriété contrôle le flux automatique de Grid ?",
listOf("grid-auto-flow","grid-template","place-items","grid-area"),
0,"grid-auto-flow détermine la direction du placement automatique.",
"Which property controls Grid auto-placement flow?",
listOf("grid-auto-flow","grid-template","place-items","grid-area"),
0,"grid-auto-flow determines the automatic placement direction."
),

cssAdvancedLesson(
"css-a-021","Flexbox : flex-basis","Flexbox: flex-basis",
"Définir la taille de base d'un élément flexible.",
"Define the base size of a flex item.",
"flex-basis définit la taille initiale d'un élément sur l'axe principal avant la distribution de l'espace libre. Elle peut interagir avec flex-grow et flex-shrink.",
"flex-basis defines a flex item's initial size on the main axis before free space is distributed. It interacts with flex-grow and flex-shrink.",
"""
.item {
  flex-basis: 16rem;
  flex-grow: 1;
  flex-shrink: 1;
}
""",
"L'élément commence à 16rem, peut grandir et peut rétrécir si nécessaire.",
"The item starts at 16rem, can grow, and can shrink when needed.",
"Donne à chaque carte une base de 250px et autorise-la à grandir.",
"Give each card a 250px basis and allow it to grow.",
"""
.card {
  flex: 1 1 250px;
}
""",
"La forme raccourcie définit grow, shrink et basis dans cet ordre.",
"The shorthand sets grow, shrink, and basis in that order.",
"Quel est le rôle de flex-basis ?",
listOf("Définir la taille de base sur l'axe principal","Définir la couleur","Créer une grille","Changer l'ordre HTML"),
0,"flex-basis définit la taille initiale avant la distribution de l'espace.",
"What does flex-basis do?",
listOf("Set the base size on the main axis","Set the color","Create a grid","Change HTML order"),
0,"flex-basis sets the initial size before space distribution."
),

cssAdvancedLesson(
"css-a-022","Flexbox : grow et shrink","Flexbox: grow and shrink",
"Distribuer l'espace libre entre les éléments.",
"Distribute free space among items.",
"flex-grow définit la capacité à recevoir l'espace libre. flex-shrink définit la capacité à réduire la taille lorsque l'espace manque.",
"flex-grow defines the ability to receive free space. flex-shrink defines the ability to shrink when space is insufficient.",
"""
.sidebar { flex: 0 0 15rem; }
.content { flex: 1 1 auto; }
""",
"La barre latérale garde une base fixe. Le contenu prend l'espace restant et peut se réduire.",
"The sidebar keeps a fixed basis. The content takes remaining space and can shrink.",
"Crée un contenu qui grandit mais ne rétrécit pas.",
"Create content that grows but does not shrink.",
"""
.content {
  flex-grow: 1;
  flex-shrink: 0;
}
""",
"grow vaut 1 et shrink vaut 0.",
"grow is 1 and shrink is 0.",
"Quelle propriété permet à un élément de recevoir l'espace libre ?",
listOf("flex-grow","flex-shrink","flex-basis","align-self"),
0,"flex-grow distribue l'espace libre positif.",
"Which property allows an item to receive free space?",
listOf("flex-grow","flex-shrink","flex-basis","align-self"),
0,"flex-grow distributes positive free space."
),

cssAdvancedLesson(
"css-a-023","Alignement avancé Flexbox","Advanced Flexbox alignment",
"Maîtriser les axes principal et transversal.",
"Master main and cross axes.",
"Flexbox organise les éléments selon un axe principal et un axe transversal. justify-content agit sur l'axe principal, align-items sur l'axe transversal.",
"Flexbox arranges items along a main axis and a cross axis. justify-content acts on the main axis, while align-items acts on the cross axis.",
"""
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
}
""",
"Les éléments sont répartis sur l'axe principal et centrés transversalement.",
"Items are distributed along the main axis and centered on the cross axis.",
"Centre les éléments sur les deux axes dans un conteneur flex.",
"Center items on both axes in a flex container.",
"""
.container {
  display: flex;
  justify-content: center;
  align-items: center;
}
""",
"Les deux propriétés centrent selon leurs axes respectifs.",
"The two properties center items along their respective axes.",
"Quelle propriété agit sur l'axe transversal ?",
listOf("justify-content","align-items","flex-basis","order"),
1,"align-items contrôle l'alignement sur l'axe transversal.",
"Which property acts on the cross axis?",
listOf("justify-content","align-items","flex-basis","order"),
1,"align-items controls alignment on the cross axis."
),

cssAdvancedLesson(
"css-a-024","Flexbox : align-content","Flexbox: align-content",
"Aligner plusieurs lignes dans un conteneur flexible.",
"Align multiple lines in a flex container.",
"align-content distribue les lignes d'un conteneur flex multiligne lorsque de l'espace existe sur l'axe transversal. Il ne remplace pas align-items pour une seule ligne.",
"align-content distributes lines in a multi-line flex container when cross-axis space is available. It does not replace align-items for a single line.",
"""
.gallery {
  display: flex;
  flex-wrap: wrap;
  align-content: space-between;
  min-height: 30rem;
}
""",
"flex-wrap crée plusieurs lignes et align-content répartit ces lignes.",
"flex-wrap creates multiple lines and align-content distributes them.",
"Fais répartir plusieurs lignes au centre du conteneur.",
"Center multiple flex lines within the container.",
"""
.gallery {
  display: flex;
  flex-wrap: wrap;
  align-content: center;
}
""",
"align-content agit sur l'ensemble des lignes, pas seulement sur chaque élément.",
"align-content acts on the collection of lines, not just each item.",
"Quand align-content est-il particulièrement utile ?",
listOf("Avec une seule ligne","Avec plusieurs lignes flex","Sur un élément positionné","Dans un fichier JSON"),
1,"Il distribue les lignes d'un conteneur flex multiligne.",
"When is align-content especially useful?",
listOf("With one line","With multiple flex lines","On a positioned item","In a JSON file"),
1,"It distributes lines in a multi-line flex container."
),

cssAdvancedLesson(
"css-a-025","Ordre visuel et accessibilité","Visual order and accessibility",
"Éviter les incohérences entre ordre visuel et ordre de lecture.",
"Avoid mismatches between visual order and reading order.",
"La propriété order modifie l'ordre visuel des éléments flex ou grid, mais ne modifie pas automatiquement l'ordre du DOM. Les lecteurs d'écran et la navigation clavier peuvent suivre un autre ordre.",
"The order property changes the visual order of flex or grid items, but does not automatically change DOM order. Screen readers and keyboard navigation may follow a different order.",
"""
.navigation {
  display: flex;
}

.navigation__item--last {
  order: 3;
}
""",
"Le dernier élément visuel peut rester à une autre position dans le DOM. Il faut préserver un ordre logique dans le HTML.",
"The last visual item may remain elsewhere in the DOM. A logical HTML order must be preserved.",
"Explique comment réorganiser une navigation sans perturber l'ordre clavier.",
"Explain how to rearrange navigation without disrupting keyboard order.",
"Conserve l'ordre HTML logique et utilise order uniquement lorsque l'ordre visuel reste cohérent avec la lecture.",
"Keep logical HTML order and use order only when visual order remains consistent with reading.",
"Un ordre DOM cohérent améliore la navigation clavier et les technologies d'assistance.",
"A consistent DOM order improves keyboard navigation and assistive technology support.",
"order modifie-t-il l'ordre du DOM ?",
listOf("Oui","Non","Uniquement sur mobile","Uniquement avec JavaScript"),
1,"order change le placement visuel, pas l'ordre du DOM.",
"Does order change DOM order?",
listOf("Yes","No","Only on mobile","Only with JavaScript"),
1,"order changes visual placement, not DOM order."
),

cssAdvancedLesson(
"css-a-026","Position sticky avancée","Advanced sticky positioning",
"Créer des éléments collants dans un conteneur défilant.",
"Create sticky elements inside a scrolling container.",
"position: sticky conserve l'élément dans le flux et le rend collant après avoir atteint un seuil. Un ancêtre avec overflow peut modifier le conteneur de défilement de référence.",
"position: sticky keeps the element in flow and makes it stick after reaching a threshold. An ancestor with overflow can change its reference scrolling container.",
"""
.sidebar {
  position: sticky;
  top: 1rem;
  align-self: start;
}
""",
"top définit le seuil. align-self: start évite certains étirements dans une grille.",
"top defines the threshold. align-self: start avoids certain stretching behavior in a grid.",
"Rends un en-tête collant à 0px du haut.",
"Make a header sticky at 0px from the top.",
"""
.header {
  position: sticky;
  top: 0;
  z-index: 10;
}
""",
"z-index permet de contrôler son empilement au-dessus du contenu.",
"z-index controls its stacking above content.",
"Quelle propriété est nécessaire pour définir le seuil sticky vertical ?",
listOf("top","float","clear","display"),
0,"top définit la position à laquelle l'élément devient collant.",
"Which property sets the vertical sticky threshold?",
listOf("top","float","clear","display"),
0,"top defines where the element becomes sticky."
),

cssAdvancedLesson(
"css-a-027","Contexte d'empilement","Stacking contexts",
"Comprendre les couches de rendu et z-index.",
"Understand rendering layers and z-index.",
"Un contexte d'empilement isole les couches d'un sous-arbre. Il peut être créé par plusieurs propriétés, notamment transform, opacity inférieure à 1, isolation: isolate et certains positionnements.",
"A stacking context isolates the layers of a subtree. It can be created by several properties, including transform, opacity below 1, isolation: isolate, and certain positioning rules.",
"""
.modal {
  position: fixed;
  z-index: 100;
  isolation: isolate;
}

.modal__panel {
  position: relative;
  z-index: 1;
}
""",
"isolation: isolate crée un contexte d'empilement indépendant pour la modal.",
"isolation: isolate creates an independent stacking context for the modal.",
"Crée un contexte d'empilement indépendant pour un composant.",
"Create an independent stacking context for a component.",
"""
.component {
  isolation: isolate;
}
""",
"isolation: isolate évite certaines interactions inattendues entre couches.",
"isolation: isolate prevents some unexpected interactions between layers.",
"Quelle propriété crée explicitement un nouveau contexte d'empilement ?",
listOf("isolation: isolate","color: red","font-size: 1rem","text-align: center"),
0,"isolation: isolate crée un contexte d'empilement.",
"Which property explicitly creates a new stacking context?",
listOf("isolation: isolate","color: red","font-size: 1rem","text-align: center"),
0,"isolation: isolate creates a stacking context."
),

cssAdvancedLesson(
"css-a-028","Position fixed et transform","Fixed positioning and transform",
"Comprendre les références de positionnement.",
"Understand positioning reference boxes.",
"Un ancêtre transformé peut devenir le bloc contenant d'un descendant positionné en fixed. Cela peut surprendre lorsqu'une fenêtre modale est placée dans un conteneur transformé.",
"A transformed ancestor can become the containing block for a fixed-position descendant. This can be surprising when a modal is placed inside a transformed container.",
"""
.shell {
  transform: translateZ(0);
}

.panel {
  position: fixed;
  inset: 0;
}
""",
"Le panneau peut être fixé par rapport au conteneur transformé au lieu de la fenêtre.",
"The panel may be fixed relative to the transformed container instead of the viewport.",
"Explique pourquoi une modal fixed peut ne pas couvrir toute la fenêtre.",
"Explain why a fixed modal may not cover the entire viewport.",
"Vérifie les ancêtres transformés et place la modal à un niveau adapté du document.",
"Check transformed ancestors and place the modal at an appropriate document level.",
"Le contexte de positionnement dépend du bloc contenant créé par les ancêtres.",
"The positioning context depends on the containing block created by ancestors.",
"Quel style peut modifier le bloc contenant d'un descendant fixed ?",
listOf("transform","text-decoration","letter-spacing","cursor"),
0,"transform peut créer un bloc contenant pour un descendant fixed.",
"Which style can change the containing block of a fixed descendant?",
listOf("transform","text-decoration","letter-spacing","cursor"),
0,"transform can create a containing block for a fixed descendant."
),

cssAdvancedLesson(
"css-a-029","Pseudo-éléments avancés","Advanced pseudo-elements",
"Créer des décorations sans ajouter de balisage.",
"Create decorations without adding markup.",
"::before et ::after génèrent des boîtes dans le rendu d'un élément. La propriété content est nécessaire pour les créer. Ils ne remplacent pas un contenu essentiel accessible.",
"::before and ::after generate boxes in an element's rendering. The content property is required to create them. They should not replace essential accessible content.",
"""
.badge::before {
  content: "★";
  margin-inline-end: .4rem;
}

.link::after {
  content: " ↗";
}
""",
"Les symboles sont générés par CSS. Une information importante doit rester présente dans le HTML.",
"The symbols are generated by CSS. Important information must remain in the HTML.",
"Ajoute un petit indicateur décoratif avant un titre.",
"Add a small decorative indicator before a heading.",
"""
.title::before {
  content: "";
  display: inline-block;
  width: .5rem;
  height: .5rem;
  background: blue;
  border-radius: 50%;
  margin-inline-end: .5rem;
}
""",
"Le pseudo-élément vide devient un cercle décoratif grâce à ses dimensions et son fond.",
"The empty pseudo-element becomes a decorative circle through its dimensions and background.",
"Quelle propriété est nécessaire pour générer ::before ?",
listOf("content","display uniquement","position","z-index"),
0,"content définit le contenu généré du pseudo-élément.",
"Which property is required to generate ::before?",
listOf("content","display only","position","z-index"),
0,"content defines the generated content of the pseudo-element."
),

cssAdvancedLesson(
"css-a-030","Pseudo-élément ::marker","The ::marker pseudo-element",
"Personnaliser les marqueurs de listes.",
"Customize list markers.",
"::marker permet de styliser une partie du marqueur des éléments de liste. Les propriétés applicables sont limitées par rapport à un élément ordinaire.",
"::marker styles part of a list item's marker. The properties it supports are more limited than those of an ordinary element.",
"""
li::marker {
  color: royalblue;
  font-size: 1.3em;
}
""",
"Le marqueur conserve sa fonction de liste, mais sa couleur et sa taille changent.",
"The marker keeps its list function, but its color and size change.",
"Personnalise les marqueurs d'une liste ordonnée en bleu.",
"Customize ordered-list markers in blue.",
"""
ol li::marker {
  color: blue;
  font-weight: bold;
}
""",
"La règle cible les marqueurs des éléments d'une liste ordonnée.",
"The rule targets markers of ordered-list items.",
"Quel pseudo-élément cible le marqueur d'une liste ?",
listOf("::before","::marker","::after","::selection"),
1,"::marker cible le marqueur de liste.",
"Which pseudo-element targets a list marker?",
listOf("::before","::marker","::after","::selection"),
1,"::marker targets the list marker."
),

cssAdvancedLesson(
"css-a-031","Pseudo-élément ::selection","The ::selection pseudo-element",
"Personnaliser la sélection de texte.",
"Customize selected text.",
"::selection applique certains styles au texte sélectionné par l'utilisateur. Il faut conserver un contraste suffisant pour que le texte sélectionné reste lisible.",
"::selection applies certain styles to text selected by the user. Sufficient contrast must be maintained so selected text remains readable.",
"""
::selection {
  color: white;
  background: #1769ff;
}
""",
"Lorsque l'utilisateur sélectionne du texte, les couleurs indiquées sont utilisées.",
"When a user selects text, the specified colors are used.",
"Crée une sélection avec fond sombre et texte blanc.",
"Create a selection with a dark background and white text.",
"""
::selection {
  color: white;
  background: #172033;
}
""",
"Le contraste entre le texte et le fond doit rester élevé.",
"Contrast between text and background must remain high.",
"Que cible ::selection ?",
listOf("Les liens visités","Le texte sélectionné","Les images","Les champs invalides"),
1,"::selection cible la portion de texte sélectionnée.",
"What does ::selection target?",
listOf("Visited links","Selected text","Images","Invalid fields"),
1,"::selection targets the selected text."
),

cssAdvancedLesson(
"css-a-032","Pseudo-élément ::backdrop","The ::backdrop pseudo-element",
"Styliser l'arrière-plan d'une interface en couche supérieure.",
"Style the backdrop of a top-layer interface.",
"::backdrop permet de styliser la toile située derrière certains éléments de la top layer, comme une boîte dialog modale ouverte avec showModal().",
"::backdrop styles the canvas behind certain top-layer elements, such as a modal dialog opened with showModal().",
"""
dialog::backdrop {
  background: rgb(10 20 40 / 65%);
  backdrop-filter: blur(4px);
}
""",
"L'arrière-plan assombrit et floute la page derrière la boîte de dialogue.",
"The backdrop darkens and blurs the page behind the dialog.",
"Ajoute un voile noir translucide derrière une modal.",
"Add a translucent black overlay behind a modal.",
"""
dialog::backdrop {
  background: rgb(0 0 0 / 55%);
}
""",
"Le canal alpha contrôle la transparence du voile.",
"The alpha channel controls the overlay transparency.",
"Quel pseudo-élément cible l'arrière-plan d'un dialog modal ?",
listOf("::marker","::backdrop","::selection","::placeholder"),
1,"::backdrop cible la toile derrière un élément de la top layer.",
"Which pseudo-element targets the background behind a modal dialog?",
listOf("::marker","::backdrop","::selection","::placeholder"),
1,"::backdrop targets the canvas behind a top-layer element."
),

cssAdvancedLesson(
"css-a-033","Transitions avancées","Advanced transitions",
"Contrôler précisément les transitions d'état.",
"Precisely control state transitions.",
"Les transitions interpolent certaines propriétés entre deux états. Elles peuvent définir une durée, une fonction de timing, un délai et des propriétés ciblées.",
"Transitions interpolate certain properties between two states. They can define a duration, timing function, delay, and targeted properties.",
"""
.button {
  background: navy;
  transform: translateY(0);
  transition:
    background-color 180ms ease,
    transform 180ms ease;
}

.button:hover {
  background: blue;
  transform: translateY(-2px);
}
""",
"Chaque propriété possède une transition de 180 millisecondes avec une courbe ease.",
"Each property has a 180-millisecond transition with an ease timing curve.",
"Ajoute une transition de 250ms sur l'opacité d'une carte.",
"Add a 250ms transition to a card's opacity.",
"""
.card {
  opacity: .8;
  transition: opacity 250ms ease;
}
.card:hover { opacity: 1; }
""",
"La transition relie les deux valeurs d'opacité.",
"The transition interpolates between the two opacity values.",
"Quelle propriété définit la durée d'une transition ?",
listOf("transition-duration","animation-name","transform-origin","filter"),
0,"transition-duration définit la durée de la transition.",
"Which property sets a transition's duration?",
listOf("transition-duration","animation-name","transform-origin","filter"),
0,"transition-duration sets the transition duration."
),

cssAdvancedLesson(
"css-a-034","Animations avec keyframes","Animations with keyframes",
"Créer une animation en plusieurs étapes.",
"Create a multi-step animation.",
"@keyframes décrit les étapes d'une animation. animation-name et animation-duration associent ces étapes à un élément.",
"@keyframes describes the stages of an animation. animation-name and animation-duration associate those stages with an element.",
"""
@keyframes appear {
  from { opacity: 0; transform: translateY(1rem); }
  to { opacity: 1; transform: translateY(0); }
}

.panel {
  animation: appear 400ms ease both;
}
""",
"L'élément apparaît progressivement et remonte vers sa position finale.",
"The element gradually appears and moves up to its final position.",
"Crée une animation de rotation complète en deux secondes.",
"Create a full rotation animation lasting two seconds.",
"""
@keyframes rotate {
  to { transform: rotate(360deg); }
}
.spinner { animation: rotate 2s linear infinite; }
""",
"linear conserve une vitesse constante et infinite répète l'animation.",
"linear keeps a constant speed and infinite repeats the animation.",
"Quelle règle définit les étapes d'une animation ?",
listOf("@media","@keyframes","@font-face","@supports"),
1,"@keyframes définit les étapes d'une animation.",
"Which rule defines animation stages?",
listOf("@media","@keyframes","@font-face","@supports"),
1,"@keyframes defines animation stages."
),

cssAdvancedLesson(
"css-a-035","Animation composition","Animation composition",
"Contrôler comment plusieurs animations se combinent.",
"Control how multiple animations combine.",
"animation-composition définit comment les effets d'animation se composent. Les valeurs add et accumulate permettent des compositions différentes de replace, selon le support navigateur.",
"animation-composition defines how animation effects combine. The add and accumulate values provide alternatives to replace, depending on browser support.",
"""
@keyframes move {
  to { transform: translateX(2rem); }
}

.box {
  animation: move 1s infinite alternate;
  animation-composition: add;
}
""",
"La composition peut ajouter un effet au lieu de remplacer une valeur animée existante.",
"Composition can add an effect instead of replacing an existing animated value.",
"Recherche un cas où plusieurs animations modifient la même propriété et explique le choix de composition.",
"Find a case where multiple animations modify the same property and explain the composition choice.",
"Teste replace et add dans un navigateur compatible, puis compare les résultats.",
"Test replace and add in a compatible browser, then compare the results.",
"Le mode de composition détermine comment les effets d'animation interagissent.",
"The composition mode determines how animation effects interact.",
"Quelle propriété contrôle la composition des effets d'animation ?",
listOf("animation-composition","animation-delay","transition-property","transform-style"),
0,"animation-composition contrôle la combinaison des effets.",
"Which property controls animation effect composition?",
listOf("animation-composition","animation-delay","transition-property","transform-style"),
0,"animation-composition controls how effects combine."
),

cssAdvancedLesson(
"css-a-036","Animations respectueuses du mouvement","Motion-aware animations",
"Respecter les préférences de mouvement de l'utilisateur.",
"Respect user motion preferences.",
"prefers-reduced-motion détecte une préférence système pour réduire les animations. Une interface responsable limite les mouvements non essentiels.",
"prefers-reduced-motion detects a system preference to reduce motion. A responsible interface limits non-essential movement.",
"""
.card {
  transition: transform 200ms ease;
}

@media (prefers-reduced-motion: reduce) {
  .card {
    transition: none;
  }
}
""",
"Lorsque l'utilisateur demande moins de mouvement, la transition est désactivée.",
"When the user requests reduced motion, the transition is disabled.",
"Réduis les animations de ton interface lorsque prefers-reduced-motion vaut reduce.",
"Reduce your interface animations when prefers-reduced-motion is reduce.",
"""
@media (prefers-reduced-motion: reduce) {
  *,
  *::before,
  *::after {
    scroll-behavior: auto !important;
    animation-duration: .01ms !important;
    transition-duration: .01ms !important;
  }
}
""",
"La règle réduit fortement les animations. Il faut conserver les changements d'état compréhensibles.",
"The rule greatly reduces animations. State changes must remain understandable.",
"Quelle media feature détecte la préférence de mouvement réduit ?",
listOf("prefers-color-scheme","prefers-reduced-motion","hover","pointer"),
1,"prefers-reduced-motion détecte la préférence de mouvement réduit.",
"Which media feature detects reduced-motion preference?",
listOf("prefers-color-scheme","prefers-reduced-motion","hover","pointer"),
1,"prefers-reduced-motion detects reduced-motion preference."
),

cssAdvancedLesson(
"css-a-037","Transitions de propriétés discrètes","Transitions of discrete properties",
"Comprendre les transitions de propriétés non interpolables.",
"Understand transitions of non-interpolable properties.",
"Certaines propriétés changent de façon discrète au lieu d'être interpolées. allow-discrete dans transition-behavior permet, dans les navigateurs compatibles, de participer à certaines transitions discrètes.",
"Some properties change discretely rather than being interpolated. allow-discrete in transition-behavior lets certain discrete transitions participate in compatible browsers.",
"""
.panel {
  display: none;
  opacity: 0;
  transition:
    opacity 300ms,
    display 300ms allow-discrete;
}

.panel.open {
  display: block;
  opacity: 1;
}
""",
"Cette technique permet d'associer un changement discret de display à une transition d'opacité, avec les mécanismes modernes adaptés.",
"This technique allows a discrete display change to be combined with an opacity transition using modern mechanisms.",
"Étudie une ouverture progressive d'un panneau avec display et opacity.",
"Study a gradual panel opening using display and opacity.",
"Utilise transition-behavior: allow-discrete avec une transition de display et vérifie le support du navigateur.",
"Use transition-behavior: allow-discrete with a display transition and check browser support.",
"allow-discrete autorise certaines transitions de propriétés discrètes.",
"allow-discrete enables certain transitions of discrete properties.",
"Quelle valeur active les transitions discrètes dans ce contexte ?",
listOf("allow-discrete","ease-in","infinite","normal-flow"),
0,"allow-discrete est la valeur prévue pour ce comportement.",
"Which value enables discrete transitions in this context?",
listOf("allow-discrete","ease-in","infinite","normal-flow"),
0,"allow-discrete is the value used for this behavior."
),

cssAdvancedLesson(
"css-a-038","Animations pilotées par défilement","Scroll-driven animations",
"Synchroniser une animation avec le défilement.",
"Synchronize an animation with scrolling.",
"Les scroll-driven animations relient une animation à une progression de défilement ou à la visibilité d'un élément. Elles nécessitent une vérification du support navigateur.",
"Scroll-driven animations link an animation to scroll progress or an element's visibility. Browser support must be checked.",
"""
@keyframes reveal {
  from { opacity: 0; }
  to { opacity: 1; }
}

.article {
  animation: reveal linear both;
  animation-timeline: view();
}
""",
"view() relie la progression de l'animation à la visibilité de l'élément dans le conteneur de défilement.",
"view() links animation progress to the element's visibility in the scroll container.",
"Crée un effet d'apparition piloté par la visibilité d'une section.",
"Create an appearance effect driven by a section's visibility.",
"""
@keyframes fade-in {
  from { opacity: 0; transform: translateY(2rem); }
  to { opacity: 1; transform: translateY(0); }
}
section {
  animation: fade-in linear both;
  animation-timeline: view();
}
""",
"L'animation suit la progression de visibilité de la section.",
"The animation follows the section's visibility progress.",
"Quelle fonction lie une animation à la visibilité d'un élément ?",
listOf("scroll()","view()","calc()","var()"),
1,"view() crée une timeline liée à la visibilité.",
"Which function links an animation to element visibility?",
listOf("scroll()","view()","calc()","var()"),
1,"view() creates a visibility-based timeline."
),

cssAdvancedLesson(
"css-a-039","Scroll snap","Scroll snap",
"Créer un défilement avec points d'accrochage.",
"Create scrolling with snap points.",
"Scroll snap définit des positions où le défilement peut s'arrêter naturellement. Le conteneur utilise scroll-snap-type et les éléments utilisent scroll-snap-align.",
"Scroll snap defines positions where scrolling can naturally stop. The container uses scroll-snap-type and items use scroll-snap-align.",
"""
.carousel {
  overflow-x: auto;
  display: flex;
  scroll-snap-type: x mandatory;
}

.slide {
  flex: 0 0 100%;
  scroll-snap-align: start;
}
""",
"Le conteneur accroche horizontalement chaque diapositive à son début.",
"The container snaps each slide horizontally to its start.",
"Crée une galerie horizontale avec un point d'accrochage au centre.",
"Create a horizontal gallery with a center snap point.",
"""
.gallery {
  display: flex;
  overflow-x: auto;
  scroll-snap-type: x proximity;
}
.gallery > * {
  flex: 0 0 80%;
  scroll-snap-align: center;
}
""",
"proximity accroche lorsque le défilement passe suffisamment près d'un point.",
"proximity snaps when scrolling gets sufficiently close to a snap point.",
"Quelle propriété définit le type d'accrochage du conteneur ?",
listOf("scroll-snap-type","scroll-behavior","overflow-anchor","overscroll-behavior"),
0,"scroll-snap-type configure l'axe et le mode d'accrochage.",
"Which property defines the container's snap type?",
listOf("scroll-snap-type","scroll-behavior","overflow-anchor","overscroll-behavior"),
0,"scroll-snap-type configures the axis and snapping mode."
),

cssAdvancedLesson(
"css-a-040","Overscroll behavior","Overscroll behavior",
"Contrôler la propagation du défilement.",
"Control scroll chaining.",
"overscroll-behavior contrôle ce qui se passe lorsqu'une zone défilante atteint sa limite. contain peut empêcher la propagation du défilement vers un conteneur parent.",
"overscroll-behavior controls what happens when a scroll area reaches its boundary. contain can prevent scroll chaining to a parent container.",
"""
.dialog-content {
  overflow-y: auto;
  overscroll-behavior: contain;
}
""",
"Le défilement de la boîte de dialogue ne se propage pas facilement à la page derrière elle.",
"Scrolling inside the dialog does not easily chain to the page behind it.",
"Empêche le scroll chaining vertical dans un panneau.",
"Prevent vertical scroll chaining in a panel.",
"""
.panel {
  overflow-y: auto;
  overscroll-behavior-y: contain;
}
""",
"La propriété cible précisément l'axe vertical.",
"The property targets the vertical axis specifically.",
"Quelle valeur aide à contenir le défilement dans un élément ?",
listOf("contain","inherit","visible","static"),
0,"contain limite la propagation du défilement.",
"Which value helps contain scrolling within an element?",
listOf("contain","inherit","visible","static"),
0,"contain limits scroll chaining."
),

cssAdvancedLesson(
"css-a-041","Filtres CSS","CSS filters",
"Appliquer des effets visuels aux éléments.",
"Apply visual effects to elements.",
"filter applique des effets graphiques comme blur, brightness, contrast ou grayscale. Les filtres peuvent avoir un coût de rendu selon leur surface et leur complexité.",
"filter applies graphical effects such as blur, brightness, contrast, or grayscale. Filters can have rendering costs depending on their area and complexity.",
"""
.thumbnail {
  filter: grayscale(100%);
  transition: filter 200ms ease;
}
.thumbnail:hover {
  filter: grayscale(0);
}
""",
"L'image devient grise puis retrouve ses couleurs au survol.",
"The image becomes grayscale and returns to color on hover.",
"Réduis la luminosité d'une image à 70%.",
"Reduce an image's brightness to 70%.",
"""
img.dimmed {
  filter: brightness(70%);
}
""",
"brightness(70%) réduit la luminosité par rapport à la valeur normale.",
"brightness(70%) reduces brightness relative to normal.",
"Quelle propriété applique un flou CSS ?",
listOf("filter: blur()","opacity: blur()","transform: blur()","display: blur()"),
0,"filter avec blur() applique un flou.",
"Which property applies CSS blur?",
listOf("filter: blur()","opacity: blur()","transform: blur()","display: blur()"),
0,"filter with blur() applies blur."
),

cssAdvancedLesson(
"css-a-042","Backdrop filter","Backdrop filter",
"Appliquer un effet à ce qui se trouve derrière un élément.",
"Apply an effect to content behind an element.",
"backdrop-filter applique des effets à la zone située derrière un élément transparent ou translucide. Un fond semi-transparent permet de voir le résultat.",
"backdrop-filter applies effects to the area behind a transparent or translucent element. A semi-transparent background lets the effect show through.",
"""
.glass {
  background: rgb(255 255 255 / 65%);
  backdrop-filter: blur(12px);
  border: 1px solid rgb(255 255 255 / 30%);
}
""",
"Le contenu derrière la carte est flouté tandis que la carte reste lisible.",
"Content behind the card is blurred while the card remains readable.",
"Crée un panneau de verre avec un flou de 8px.",
"Create a glass panel with an 8px blur.",
"""
.glass-panel {
  background: rgb(255 255 255 / 60%);
  backdrop-filter: blur(8px);
}
""",
"Le fond translucide laisse apparaître l'effet appliqué à l'arrière-plan.",
"The translucent background reveals the effect applied to the backdrop.",
"Quelle propriété agit sur l'arrière-plan derrière l'élément ?",
listOf("filter","backdrop-filter","background-size","mix-blend-mode"),
1,"backdrop-filter agit sur les pixels derrière l'élément.",
"Which property affects the backdrop behind an element?",
listOf("filter","backdrop-filter","background-size","mix-blend-mode"),
1,"backdrop-filter affects pixels behind the element."
),

cssAdvancedLesson(
"css-a-043","Modes de fusion","Blend modes",
"Combiner visuellement des couches.",
"Visually combine layers.",
"mix-blend-mode définit comment le contenu d'un élément se mélange avec son arrière-plan. background-blend-mode concerne le mélange entre les couches d'arrière-plan d'un même élément.",
"mix-blend-mode defines how an element's content blends with its backdrop. background-blend-mode concerns blending between background layers on the same element.",
"""
.hero {
  background: #1769ff;
}

.hero img {
  mix-blend-mode: multiply;
}
""",
"L'image se mélange avec le fond selon le mode multiply.",
"The image blends with the background using the multiply mode.",
"Teste multiply et screen sur une image placée sur un fond coloré.",
"Test multiply and screen on an image placed over a colored background.",
"Applique mix-blend-mode: screen à l'image et compare le résultat.",
"Apply mix-blend-mode: screen to the image and compare the result.",
"Le mode de fusion détermine comment les couleurs se combinent.",
"The blend mode determines how colors combine.",
"Quelle propriété mélange un élément avec son arrière-plan ?",
listOf("mix-blend-mode","background-repeat","object-fit","isolation"),
0,"mix-blend-mode contrôle le mélange du contenu avec son arrière-plan.",
"Which property blends an element with its backdrop?",
listOf("mix-blend-mode","background-repeat","object-fit","isolation"),
0,"mix-blend-mode controls blending with the backdrop."
),

cssAdvancedLesson(
"css-a-044","Isolation des modes de fusion","Isolation for blend modes",
"Limiter les interactions de fusion entre composants.",
"Limit blending interactions between components.",
"isolation: isolate crée un contexte d'empilement qui limite les interactions de fusion avec les éléments extérieurs. C'est utile pour isoler un composant graphique.",
"isolation: isolate creates a stacking context that limits blending interactions with outside elements. It is useful for isolating a graphic component.",
"""
.card {
  isolation: isolate;
  background: white;
}

.card img {
  mix-blend-mode: multiply;
}
""",
"La fusion de l'image est contenue dans le contexte de la carte.",
"The image blending is contained within the card's context.",
"Empêche un effet mix-blend-mode de perturber les éléments voisins.",
"Prevent a mix-blend-mode effect from affecting neighboring elements.",
"Ajoute isolation: isolate au conteneur du composant puis vérifie le résultat.",
"Add isolation: isolate to the component container and verify the result.",
"Le contexte isolé réduit les interactions de fusion avec l'extérieur.",
"The isolated context reduces blending interactions with outside content.",
"Quelle déclaration isole un contexte d'empilement ?",
listOf("isolation: isolate","opacity: 1","overflow: visible","color: inherit"),
0,"isolation: isolate crée un contexte d'empilement isolé.",
"Which declaration isolates a stacking context?",
listOf("isolation: isolate","opacity: 1","overflow: visible","color: inherit"),
0,"isolation: isolate creates an isolated stacking context."
),

cssAdvancedLesson(
"css-a-045","Masques CSS","CSS masks",
"Masquer une partie d'un élément avec une image ou un dégradé.",
"Mask part of an element with an image or gradient.",
"mask-image définit une image de masque. Les zones transparentes ou de faible alpha peuvent cacher une partie du contenu selon le mode de masque.",
"mask-image defines a mask image. Transparent or low-alpha areas can hide part of the content depending on the mask mode.",
"""
.photo {
  mask-image: linear-gradient(to bottom, black 70%, transparent);
}
""",
"Le bas de l'image devient progressivement transparent.",
"The bottom of the image gradually becomes transparent.",
"Crée un fondu transparent au bord droit d'une image.",
"Create a transparent fade on the right edge of an image.",
"""
.photo {
  mask-image: linear-gradient(to right, black 70%, transparent);
}
""",
"Le dégradé contrôle la visibilité de l'image de gauche à droite.",
"The gradient controls image visibility from left to right.",
"Quelle propriété définit l'image de masque ?",
listOf("mask-image","background-image","clip-path","object-fit"),
0,"mask-image définit la source du masque.",
"Which property defines the mask image?",
listOf("mask-image","background-image","clip-path","object-fit"),
0,"mask-image defines the mask source."
),

cssAdvancedLesson(
"css-a-046","Découpe avec clip-path","Clipping with clip-path",
"Créer des formes de découpe géométriques.",
"Create geometric clipping shapes.",
"clip-path définit une région visible. Les fonctions polygon(), circle() et inset() permettent de construire des formes sans modifier l'image source.",
"clip-path defines a visible region. polygon(), circle(), and inset() create shapes without modifying the source image.",
"""
.avatar {
  clip-path: circle(48% at center);
}

.banner {
  clip-path: polygon(0 0, 100% 0, 85% 100%, 0 100%);
}
""",
"Le premier élément est circulaire. Le second possède une découpe oblique à droite.",
"The first element is circular. The second has an angled cut on the right.",
"Découpe une image en hexagone.",
"Clip an image into a hexagon.",
"""
.hexagon {
  clip-path: polygon(
    25% 0, 75% 0, 100% 50%,
    75% 100%, 25% 100%, 0 50%
  );
}
""",
"Les six sommets définissent les côtés de l'hexagone.",
"The six points define the sides of the hexagon.",
"Quelle fonction crée une forme personnalisée par points ?",
listOf("polygon()","blur()","repeat()","translate()"),
0,"polygon() construit une forme à partir de coordonnées.",
"Which function creates a custom shape from points?",
listOf("polygon()","blur()","repeat()","translate()"),
0,"polygon() builds a shape from coordinates."
),

cssAdvancedLesson(
"css-a-047","Propriétés object-fit et object-position","object-fit and object-position",
"Contrôler le cadrage d'une image dans son conteneur.",
"Control image cropping inside its container.",
"object-fit contrôle la manière dont une image ou une vidéo remplit sa boîte. object-position contrôle la position du contenu à l'intérieur de cette boîte.",
"object-fit controls how an image or video fills its box. object-position controls the content's position inside that box.",
"""
.cover {
  width: 100%;
  height: 18rem;
  object-fit: cover;
  object-position: center 30%;
}
""",
"cover remplit la boîte et peut couper l'image. object-position déplace le cadrage.",
"cover fills the box and may crop the image. object-position shifts the crop.",
"Affiche une image en entier sans la déformer.",
"Display an entire image without distortion.",
"""
img.contain {
  width: 100%;
  height: 16rem;
  object-fit: contain;
}
""",
"contain conserve toute l'image visible en laissant éventuellement de l'espace libre.",
"contain keeps the whole image visible, possibly leaving empty space.",
"Quelle valeur affiche toute l'image sans la couper ?",
listOf("cover","contain","fill","none"),
1,"contain fait tenir toute l'image dans la boîte.",
"Which value displays the entire image without cropping?",
listOf("cover","contain","fill","none"),
1,"contain fits the whole image inside the box."
),

cssAdvancedLesson(
"css-a-048","Typographie fluide","Fluid typography",
"Adapter les tailles de texte à l'espace disponible.",
"Adapt text sizes to available space.",
"La typographie fluide utilise des unités relatives et clamp() pour faire varier les tailles entre des bornes. Elle évite des changements brusques entre plusieurs media queries.",
"Fluid typography uses relative units and clamp() to vary sizes between bounds. It avoids abrupt changes between multiple media queries.",
"""
h1 {
  font-size: clamp(2rem, 1rem + 4vw, 4.5rem);
  line-height: 1.05;
}
""",
"La taille augmente avec la fenêtre tout en restant encadrée par 2rem et 4.5rem.",
"The size grows with the viewport while staying between 2rem and 4.5rem.",
"Crée une taille fluide pour un sous-titre entre 1.25rem et 2rem.",
"Create a fluid subtitle size between 1.25rem and 2rem.",
"""
.subtitle {
  font-size: clamp(1.25rem, 1rem + 2vw, 2rem);
}
""",
"clamp() garantit une taille lisible sur petits et grands écrans.",
"clamp() ensures readable sizing on small and large screens.",
"Quelle fonction permet de borner une taille fluide ?",
listOf("clamp()","rotate()","url()","translate()"),
0,"clamp() définit les limites basse et haute.",
"Which function bounds a fluid size?",
listOf("clamp()","rotate()","url()","translate()"),
0,"clamp() defines lower and upper limits."
),

cssAdvancedLesson(
"css-a-049","Font-face et polices locales","@font-face and local fonts",
"Déclarer une police personnalisée.",
"Declare a custom font.",
"@font-face permet de déclarer une police utilisée par la page. Il faut choisir les bons formats, poids et styles et prévoir une police de remplacement.",
"@font-face declares a font used by the page. Correct formats, weights, and styles should be selected, with a fallback font provided.",
"""
@font-face {
  font-family: "StudioSans";
  src: url("/fonts/studio.woff2") format("woff2");
  font-weight: 400;
  font-style: normal;
  font-display: swap;
}

body {
  font-family: "StudioSans", sans-serif;
}
""",
"Le navigateur charge la police WOFF2 et utilise swap pour afficher rapidement un texte de remplacement.",
"The browser loads the WOFF2 font and uses swap to show fallback text quickly.",
"Déclare une police locale bold en WOFF2.",
"Declare a local bold WOFF2 font.",
"""
@font-face {
  font-family: "StudioSans";
  src: url("/fonts/studio-bold.woff2") format("woff2");
  font-weight: 700;
  font-style: normal;
  font-display: swap;
}
""",
"Le poids 700 permet au navigateur de sélectionner cette ressource pour les textes gras.",
"Weight 700 allows the browser to select this resource for bold text.",
"Quelle règle déclare une police personnalisée ?",
listOf("@font-face","@keyframes","@container","@import-font"),
0,"@font-face déclare une ressource de police.",
"Which rule declares a custom font?",
listOf("@font-face","@keyframes","@container","@import-font"),
0,"@font-face declares a font resource."
),

cssAdvancedLesson(
"css-a-050","Performance et rendu CSS","CSS rendering performance",
"Optimiser les styles pour limiter le travail du navigateur.",
"Optimize styles to reduce browser work.",
"Les animations de transform et opacity sont souvent moins coûteuses que les changements de dimensions ou de position qui déclenchent des recalculs de mise en page. Il faut mesurer avant d'optimiser.",
"Animations of transform and opacity are often cheaper than changing dimensions or position, which can trigger layout work. Measure before optimizing.",
"""
.card {
  transition: transform 180ms ease, opacity 180ms ease;
}

.card:hover {
  transform: translateY(-4px);
  opacity: .95;
}
""",
"Le mouvement utilise transform au lieu de modifier la marge ou la largeur. Les performances réelles dépendent du navigateur et de la page.",
"The movement uses transform instead of changing margin or width. Actual performance depends on the browser and page.",
"Remplace une animation de margin-top par une animation de transform.",
"Replace a margin-top animation with a transform animation.",
"""
.card {
  transition: transform 200ms ease;
}
.card:hover {
  transform: translateY(-6px);
}
""",
"transform déplace visuellement l'élément sans demander la même mise à jour de layout qu'une modification de marge.",
"transform visually moves the element without requiring the same layout update as changing margin.",
"Quelles propriétés sont souvent adaptées aux animations performantes ?",
listOf("width et height","transform et opacity","margin et padding","top et left"),
1,"transform et opacity sont souvent de bons choix, mais il faut mesurer.",
"Which properties are often suitable for performant animations?",
listOf("width and height","transform and opacity","margin and padding","top and left"),
1,"transform and opacity are often good choices, but measure performance."
),


private fun cssAdvancedCompact(
    id: String,
    title: String,
    titleEn: String,
    explanation: String,
    explanationEn: String,
    code: String,
    exercise: String,
    exerciseEn: String,
    question: String,
    questionEn: String,
    answer: String,
    answerEn: String
): LearningLesson {
    val wrong = listOf("Une balise HTML", "Une instruction JavaScript", "Un commentaire")
    val wrongEn = listOf("An HTML element", "A JavaScript instruction", "A comment")

    return cssAdvancedLesson(
        id, title, titleEn,
        "Comprendre et appliquer : $title.",
        "Understand and apply: $titleEn.",
        explanation, explanationEn, code,
        "Le code montre comment utiliser cette technique dans une feuille CSS. Identifie la propriété principale et observe son effet.",
        "The code demonstrates how to use this technique in a CSS stylesheet. Identify the main property and observe its effect.",
        exercise, exerciseEn,
        "Applique la technique, vérifie le rendu dans le navigateur et ajuste les valeurs selon le résultat attendu.",
        "Apply the technique, check the result in the browser, and adjust values to achieve the expected result.",
        question,
        listOf(answer, wrong[0], wrong[1], wrong[2]),
        0,
        "La bonne réponse est : $answer. Elle correspond au principe présenté dans cette leçon.",
        questionEn,
        listOf(answerEn, wrongEn[0], wrongEn[1], wrongEn[2]),
        0,
        "Correct answer: $answerEn. It matches the principle explained in this lesson."
    )
}

fun cssAdvancedLessonsPart2(): List<LearningLesson> = listOf(
    cssAdvancedCompact("css-a-051","Variables CSS avancées","Advanced CSS variables","Les propriétés personnalisées permettent de centraliser les valeurs d'un thème et de les réutiliser dans plusieurs composants.","Custom properties centralize theme values and allow reuse across components.",":root { --brand: #1769ff; --space: 1rem; }\n.card { color: var(--brand); padding: var(--space); }","Crée une variable pour la couleur principale et utilise-la dans deux composants.","Create a primary color variable and use it in two components.","Quelle fonction lit une variable CSS ?","Which function reads a CSS variable?","var()","var()"),
    cssAdvancedCompact("css-a-052","Thèmes avec data attributes","Themes with data attributes","Un attribut sur un conteneur peut activer un thème sans modifier les classes de chaque élément.","An attribute on a container can activate a theme without changing every element's classes.",":root { --surface: white; --text: #172033; }\n[data-theme=dark] { --surface: #172033; --text: white; }\nbody { background: var(--surface); color: var(--text); }","Ajoute un thème clair et un thème sombre contrôlés par data-theme.","Add light and dark themes controlled by data-theme.","Quel sélecteur cible le thème sombre ?","Which selector targets the dark theme?","[data-theme=dark]","[data-theme=dark]"),
    cssAdvancedCompact("css-a-053","Variables locales aux composants","Component-scoped variables","Une variable définie sur un composant est disponible sur cet élément et ses descendants via l'héritage.","A variable defined on a component is available to that element and its descendants through inheritance.",".card { --card-gap: 1.25rem; }\n.card__body { padding: var(--card-gap); }","Définis un espacement local à une carte et réutilise-le dans son contenu.","Define spacing locally on a card and reuse it in its content.","Comment une variable CSS se transmet-elle aux descendants ?","How does a CSS variable reach descendants?","Par héritage","Through inheritance"),
    cssAdvancedCompact("css-a-054","Fallback imbriqué","Nested fallbacks","Les valeurs de secours imbriquées permettent de prévoir plusieurs niveaux de repli lorsqu'une variable manque.","Nested fallback values provide multiple fallback levels when a variable is missing.",".title { color: var(--title-color, var(--brand, navy)); }","Prévois une couleur de secours puis une seconde si la première variable est absente.","Provide a fallback color and a second fallback if the first variable is missing.","Où place-t-on la valeur de secours de var() ?","Where is the fallback value placed in var()?","Après la virgule","After the comma"),
    cssAdvancedCompact("css-a-055","Typage des propriétés personnalisées","Typed custom properties","@property permet de déclarer le type, la valeur initiale et l'héritage d'une propriété personnalisée.","@property declares the type, initial value, and inheritance behavior of a custom property.", "@property --progress { syntax: '<number>'; inherits: false; initial-value: 0; }\n.bar { transform: scaleX(var(--progress)); }","Déclare une propriété personnalisée numérique pour une progression.","Declare a numeric custom property for progress.","Quelle règle déclare le type d'une variable personnalisée ?","Which rule declares a custom property's type?","@property","@property"),
    cssAdvancedCompact("css-a-056","Calculs avec unités mixtes","Calculations with mixed units","calc() combine des unités compatibles pour créer des dimensions flexibles, par exemple une largeur moins une marge fixe.","calc() combines compatible units to create flexible dimensions, such as a width minus a fixed margin.",".main { width: calc(100% - 18rem); }","Crée une zone qui occupe toute la largeur moins une barre latérale de 18rem.","Create an area that fills the width minus an 18rem sidebar.","Quelle fonction réalise des calculs CSS ?","Which function performs CSS calculations?","calc()","calc()"),
    cssAdvancedCompact("css-a-057","Bornes de dimensions","Sizing boundaries","min(), max() et clamp() permettent de contrôler les dimensions sans multiplier les media queries.","min(), max(), and clamp() control dimensions without multiplying media queries.",".panel { width: min(100% - 2rem, 70rem); }","Limite la largeur d'un contenu tout en le gardant adapté aux petits écrans.","Limit content width while keeping it suitable for small screens.","Quelle fonction choisit la plus petite valeur ?","Which function selects the smallest value?","min()","min()"),
    cssAdvancedCompact("css-a-058","Aspect ratio avancé","Advanced aspect ratios","aspect-ratio réserve une proportion cohérente pour les médias et les cartes sans calcul manuel de hauteur.","aspect-ratio reserves a consistent proportion for media and cards without manual height calculations.",".preview { aspect-ratio: 16 / 9; width: 100%; }","Crée une vignette vidéo qui conserve un rapport 16:9.","Create a video thumbnail that maintains a 16:9 ratio.","Quelle propriété fixe le rapport largeur-hauteur ?","Which property sets the width-to-height ratio?","aspect-ratio","aspect-ratio"),
    cssAdvancedCompact("css-a-059","Tailles intrinsèques","Intrinsic sizing","min-content et max-content adaptent une boîte à la taille minimale ou maximale de son contenu.","min-content and max-content size a box according to the minimum or maximum intrinsic content size.",".label { width: max-content; }\n.title { width: min-content; }","Compare min-content et max-content sur un titre long.","Compare min-content and max-content on a long heading.","Quelle valeur suit la largeur intrinsèque maximale du contenu ?","Which value follows the maximum intrinsic content width?","max-content","max-content"),
    cssAdvancedCompact("css-a-060","Gestion des débordements","Overflow management","overflow contrôle le contenu qui dépasse d'une boîte et peut créer une zone de défilement.","overflow controls content that exceeds a box and can create a scroll area.",".log { max-height: 18rem; overflow: auto; }","Crée un panneau de journal qui défile lorsque son contenu devient trop long.","Create a log panel that scrolls when its content becomes too long.","Quelle valeur affiche le défilement seulement si nécessaire ?","Which value shows scrolling only when needed?","auto","auto"),
    cssAdvancedCompact("css-a-061","Défilement horizontal","Horizontal scrolling","overflow-x gère le débordement horizontal indépendamment de l'axe vertical.","overflow-x manages horizontal overflow independently of the vertical axis.",".code { overflow-x: auto; white-space: pre; }","Permets à un bloc de code de défiler horizontalement sur mobile.","Allow a code block to scroll horizontally on mobile.","Quelle propriété contrôle l'axe horizontal ?","Which property controls the horizontal axis?","overflow-x","overflow-x"),
    cssAdvancedCompact("css-a-062","Gestion du texte long","Long text handling","overflow-wrap et word-break contrôlent la manière dont les mots longs se répartissent dans une boîte étroite.","overflow-wrap and word-break control how long words break inside narrow boxes.",".message { overflow-wrap: anywhere; }","Empêche une longue URL de déborder d'une carte.","Prevent a long URL from overflowing a card.","Quelle propriété autorise une coupure dans un mot trop long ?","Which property allows breaking an overly long word?","overflow-wrap","overflow-wrap"),
    cssAdvancedCompact("css-a-063","Troncature sur une ligne","Single-line truncation","text-overflow: ellipsis affiche une ellipse lorsque le texte est coupé dans un conteneur contraint.","text-overflow: ellipsis displays an ellipsis when text is clipped in a constrained container.",".name { overflow: hidden; white-space: nowrap; text-overflow: ellipsis; }","Limite un nom de fichier à une seule ligne avec ellipse.","Limit a filename to one line with an ellipsis.","Quelle valeur affiche les trois points de troncature ?","Which value displays the truncation dots?","ellipsis","ellipsis"),
    cssAdvancedCompact("css-a-064","Troncature multiligne","Multiline truncation","La limitation de lignes permet de contrôler la hauteur d'un extrait tout en conservant une lecture compacte.","Line clamping controls an excerpt's height while keeping it compact.",".excerpt { display: -webkit-box; -webkit-box-orient: vertical; -webkit-line-clamp: 3; overflow: hidden; }","Limite un résumé à trois lignes.","Limit a summary to three lines.","Quelle propriété indique le nombre de lignes dans cet exemple ?","Which property indicates the number of lines in this example?","-webkit-line-clamp","-webkit-line-clamp"),
    cssAdvancedCompact("css-a-065","Espacement typographique","Typographic spacing","line-height, letter-spacing et word-spacing améliorent la lisibilité lorsqu'ils sont adaptés à la police et à la largeur.","line-height, letter-spacing, and word-spacing improve readability when tuned to the font and width.",".article { line-height: 1.65; letter-spacing: .01em; }","Améliore la lisibilité d'un paragraphe long.","Improve the readability of a long paragraph.","Quelle propriété règle l'espace vertical entre les lignes ?","Which property controls vertical space between lines?","line-height","line-height"),
    cssAdvancedCompact("css-a-066","Texte fluide","Fluid text","clamp() permet de faire évoluer la taille du texte entre une limite minimale et une limite maximale.","clamp() lets text size scale between a minimum and maximum limit.",".hero { font-size: clamp(2rem, 5vw, 4.5rem); }","Crée un titre responsive qui ne devient ni trop petit ni trop grand.","Create a responsive heading that never becomes too small or too large.","Quelle fonction borne une taille fluide ?","Which function bounds a fluid size?","clamp()","clamp()"),
    cssAdvancedCompact("css-a-067","Polices variables","Variable fonts","Les polices variables exposent des axes comme le poids ou la largeur, contrôlables avec font-variation-settings.","Variable fonts expose axes such as weight or width, controlled with font-variation-settings.",".heading { font-variation-settings: 'wght' 720, 'wdth' 95; }","Ajuste le poids et la largeur d'une police variable.","Adjust the weight and width of a variable font.","Quelle propriété règle les axes personnalisés d'une police variable ?","Which property controls custom variable-font axes?","font-variation-settings","font-variation-settings"),
    cssAdvancedCompact("css-a-068","Chargement des polices","Font loading","font-display définit le comportement du texte pendant le chargement d'une police web.","font-display defines how text behaves while a web font loads.","@font-face { font-family: Brand; src: url(brand.woff2) format('woff2'); font-display: swap; }","Configure une police web pour afficher immédiatement un texte de remplacement.","Configure a web font to show fallback text immediately.","Quelle valeur privilégie un affichage rapide du texte ?","Which value prioritizes displaying text quickly?","swap","swap"),
    cssAdvancedCompact("css-a-069","Fallback de police","Font fallbacks","Une pile de polices fournit des alternatives lorsque la police principale n'est pas disponible.","A font stack provides alternatives when the primary font is unavailable.",":root { font-family: Inter, Arial, sans-serif; }","Ajoute deux polices de secours à une police principale.","Add two fallback fonts after a primary font.","Quel est le rôle de sans-serif à la fin de la pile ?","What is the role of sans-serif at the end of the stack?","Famille générique de secours","Generic fallback family"),
    cssAdvancedCompact("css-a-070","Mise en page multi-colonnes","Multi-column layout","CSS Columns répartit un texte continu dans plusieurs colonnes, comme dans un magazine.","CSS Columns flows continuous text into multiple columns, like a magazine.",".story { columns: 3 16rem; column-gap: 2rem; }","Présente un article en colonnes adaptatives.","Display an article in adaptive columns.","Quelle propriété définit l'écart entre les colonnes ?","Which property defines the gap between columns?","column-gap","column-gap"),
    cssAdvancedCompact("css-a-071","Éviter les coupures de blocs","Avoiding column breaks","break-inside peut éviter qu'un élément soit séparé entre deux colonnes ou pages.","break-inside can prevent an element from splitting between columns or pages.",".card { break-inside: avoid; }","Garde chaque carte dans une seule colonne.","Keep each card within one column.","Quelle valeur demande d'éviter une coupure interne ?","Which value requests avoiding an internal break?","avoid","avoid"),
    cssAdvancedCompact("css-a-072","Impression CSS","CSS printing","Les règles @media print adaptent les couleurs, marges et éléments visibles pour l'impression.","@media print rules adapt colors, margins, and visible elements for printing.", "@media print { nav, .no-print { display: none; } body { color: black; } }","Masque la navigation dans la version imprimée.","Hide navigation in the printed version.","Quelle media query cible l'impression ?","Which media query targets printing?","@media print","@media print"),
    cssAdvancedCompact("css-a-073","Sauts de page","Page breaks","Les propriétés break-before et break-after contrôlent les sauts de page dans les documents imprimés.","break-before and break-after control page breaks in printed documents.",".chapter { break-before: page; }","Fais commencer chaque chapitre sur une nouvelle page imprimée.","Start each chapter on a new printed page.","Quelle propriété force un saut avant un élément ?","Which property forces a break before an element?","break-before","break-before"),
    cssAdvancedCompact("css-a-074","Conteneurs de défilement","Scroll containers","scroll-padding définit une zone de marge interne utile pour les ancres et les interfaces avec en-tête fixe.","scroll-padding defines an inner offset useful for anchors and fixed-header interfaces.", "html { scroll-padding-top: 5rem; }","Évite qu'un titre ciblé par une ancre soit caché sous l'en-tête.","Prevent an anchor-targeted heading from being hidden under the header.","Quelle propriété règle la marge interne de défilement ?","Which property sets the scroll container's inner offset?","scroll-padding","scroll-padding"),
    cssAdvancedCompact("css-a-075","Défilement doux","Smooth scrolling","scroll-behavior peut rendre les déplacements vers les ancres plus progressifs, avec une alternative pour les préférences de mouvement réduit.","scroll-behavior can make anchor navigation smoother, with an alternative for reduced-motion preferences.","html { scroll-behavior: smooth; }\n@media (prefers-reduced-motion: reduce) { html { scroll-behavior: auto; } }","Ajoute un défilement doux tout en respectant prefers-reduced-motion.","Add smooth scrolling while respecting prefers-reduced-motion.","Quelle valeur active le défilement doux ?","Which value enables smooth scrolling?","smooth","smooth"),
    cssAdvancedCompact("css-a-076","Ancrage de défilement","Scroll anchoring","overflow-anchor contrôle la compensation automatique du navigateur lorsque le contenu change pendant le défilement.","overflow-anchor controls browser scroll compensation when content changes during scrolling.",".dynamic-panel { overflow-anchor: none; }","Désactive l'ancrage automatique dans un panneau dynamique seulement si nécessaire.","Disable automatic anchoring in a dynamic panel only when necessary.","Quelle valeur désactive l'ancrage ?","Which value disables anchoring?","none","none"),
    cssAdvancedCompact("css-a-077","Barres de défilement","Scrollbar styling","scrollbar-width et scrollbar-color permettent une personnalisation limitée des barres de défilement dans les navigateurs compatibles.","scrollbar-width and scrollbar-color provide limited scrollbar styling in supporting browsers.",".panel { scrollbar-width: thin; scrollbar-color: #1769ff #e8eef8; }","Crée une barre de défilement discrète sans supprimer son accessibilité.","Create a subtle scrollbar without removing its accessibility.","Quelle propriété règle l'épaisseur dans cet exemple ?","Which property sets the thickness in this example?","scrollbar-width","scrollbar-width"),
    cssAdvancedCompact("css-a-078","Zones tactiles","Touch action","touch-action indique au navigateur quels gestes tactiles peuvent être gérés par défaut sur un élément.","touch-action tells the browser which touch gestures may be handled by default on an element.",".canvas { touch-action: pan-y; }","Autorise le défilement vertical sur une zone interactive.","Allow vertical scrolling on an interactive area.","Quelle valeur autorise le panoramique vertical ?","Which value allows vertical panning?","pan-y","pan-y"),
    cssAdvancedCompact("css-a-079","Cibles de pointeur","Pointer interaction","pointer-events contrôle si un élément peut devenir la cible d'un événement de pointeur.","pointer-events controls whether an element can become the target of a pointer event.",".overlay-decoration { pointer-events: none; }","Rends un élément décoratif transparent aux clics.","Make a decorative element transparent to pointer clicks.","Quelle valeur laisse passer les événements de pointeur ?","Which value lets pointer events pass through?","none","none"),
    cssAdvancedCompact("css-a-080","Curseurs personnalisés","Custom cursors","cursor communique visuellement le type d'interaction attendu par l'interface.","cursor visually communicates the expected interaction type.",".draggable { cursor: grab; }\n.draggable:active { cursor: grabbing; }","Indique visuellement qu'un élément peut être déplacé.","Visually indicate that an element can be dragged.","Quelle valeur indique une prise possible ?","Which value indicates an element can be grabbed?","grab","grab"),
    cssAdvancedCompact("css-a-081","États de focus visibles","Visible focus states",":focus-visible permet de présenter un indicateur de focus adapté notamment à la navigation au clavier.",":focus-visible provides a focus indicator suited especially to keyboard navigation.", "button:focus-visible { outline: 3px solid #1769ff; outline-offset: 3px; }","Ajoute un contour visible aux boutons utilisés au clavier.","Add a visible outline to buttons used with a keyboard.","Quel pseudo-sélecteur cible le focus visible ?","Which pseudo-class targets visible focus?"," :focus-visible"," :focus-visible"),
    cssAdvancedCompact("css-a-082","Style de focus cohérent","Consistent focus styling","Un style global de focus améliore la cohérence et aide les utilisateurs à repérer l'élément actif.","A global focus style improves consistency and helps users identify the active element.",":where(a, button, input, select, textarea):focus-visible { outline: 2px solid currentColor; }","Applique un focus cohérent à plusieurs contrôles.","Apply consistent focus styling to several controls.","Pourquoi utiliser :where() dans ce sélecteur ?","Why use :where() in this selector?","Pour réduire la spécificité","To reduce specificity"),
    cssAdvancedCompact("css-a-083","Cibles de survol adaptées","Adaptive hover targets","hover et pointer permettent d'adapter les effets aux appareils qui disposent réellement d'un pointeur précis.","hover and pointer adapt effects to devices that actually have a precise pointer.", "@media (hover: hover) and (pointer: fine) { .card:hover { transform: translateY(-3px); } }","Réserve l'effet de survol aux appareils adaptés.","Reserve the hover effect for suitable devices.","Quelle caractéristique indique un pointeur précis ?","Which feature indicates a precise pointer?","pointer: fine","pointer: fine"),
    cssAdvancedCompact("css-a-084","Préférences de contraste","Contrast preferences","prefers-contrast permet d'adapter certains styles lorsque l'utilisateur demande un contraste renforcé.","prefers-contrast can adapt styles when a user requests increased contrast.", "@media (prefers-contrast: more) { .button { border: 2px solid currentColor; } }","Renforce les bordures lorsque le contraste élevé est demandé.","Strengthen borders when high contrast is requested.","Quelle media feature détecte le contraste préféré ?","Which media feature detects the preferred contrast?","prefers-contrast","prefers-contrast"),
    cssAdvancedCompact("css-a-085","Mode de couleur système","System color scheme","prefers-color-scheme détecte le thème clair ou sombre préféré par le système.","prefers-color-scheme detects the system's preferred light or dark theme.", "@media (prefers-color-scheme: dark) { body { background: #101827; color: white; } }","Adapte les couleurs au thème sombre du système.","Adapt colors to the system's dark theme.","Quelle valeur cible le thème sombre ?","Which value targets the dark theme?","dark","dark"),
    cssAdvancedCompact("css-a-086","Transparence réduite","Reduced transparency","prefers-reduced-transparency peut servir à remplacer des effets transparents par des surfaces plus opaques.","prefers-reduced-transparency can replace transparent effects with more opaque surfaces.", "@media (prefers-reduced-transparency: reduce) { .glass { background: #172033; backdrop-filter: none; } }","Prévois une surface opaque comme alternative à l'effet verre.","Provide an opaque surface as an alternative to the glass effect.","Quelle valeur demande de réduire la transparence ?","Which value requests reduced transparency?","reduce","reduce"),
    cssAdvancedCompact("css-a-087","Orientation de l'écran","Screen orientation","La media query orientation permet d'adapter la disposition en portrait ou en paysage.","The orientation media query adapts layout to portrait or landscape.", "@media (orientation: landscape) { .hero { grid-template-columns: 1fr 1fr; } }","Change la disposition du héros en paysage.","Change the hero layout in landscape orientation.","Quelle valeur cible le paysage ?","Which value targets landscape?","landscape","landscape"),
    cssAdvancedCompact("css-a-088","Largeur de viewport dynamique","Dynamic viewport units","Les unités dvh et dvw suivent la taille dynamique du viewport, notamment lorsque l'interface du navigateur mobile change.","dvh and dvw units follow the dynamic viewport size, including changes to mobile browser UI.",".app { min-height: 100dvh; }","Utilise une hauteur dynamique pour une application mobile plein écran.","Use dynamic height for a full-screen mobile app.","Quelle unité représente la hauteur dynamique du viewport ?","Which unit represents dynamic viewport height?","dvh","dvh"),
    cssAdvancedCompact("css-a-089","Petite et grande viewport","Small and large viewport units","svh et lvh représentent respectivement les dimensions petites et grandes du viewport selon l'interface du navigateur.","svh and lvh represent the small and large viewport dimensions respectively, accounting for browser UI.",".panel { min-height: 100svh; }","Teste la différence entre svh et lvh sur un navigateur mobile.","Test the difference between svh and lvh on a mobile browser.","Quelle unité correspond au petit viewport ?","Which unit corresponds to the small viewport?","svh","svh"),
    cssAdvancedCompact("css-a-090","Unités relatives au conteneur","Container-relative units","cqw et cqh expriment une dimension en fonction de la largeur ou de la hauteur du conteneur de référence.","cqw and cqh express dimensions relative to the reference container's width or height.",".card { container-type: size; }\n.card__title { font-size: 5cqw; }","Fais varier un titre selon la largeur de son conteneur.","Make a heading scale according to its container width.","Quelle unité dépend de la largeur du conteneur ?","Which unit depends on container width?","cqw","cqw"),
    cssAdvancedCompact("css-a-091","Requêtes de conteneur imbriquées","Nested container queries","Les conteneurs imbriqués permettent à des composants internes de réagir à leur propre contexte de mise en page.","Nested containers allow inner components to respond to their own layout context.",".outer { container-type: inline-size; }\n.inner { container-type: inline-size; }\n@container (min-width: 25rem) { .inner-card { display: grid; } }","Construis un composant qui adapte son contenu à son conteneur parent.","Build a component that adapts its content to its parent container.","Quelle règle définit une requête de conteneur ?","Which rule defines a container query?","@container","@container"),
    cssAdvancedCompact("css-a-092","Noms de conteneurs","Named containers","Les noms de conteneurs permettent de cibler un contexte précis lorsqu'une interface possède plusieurs conteneurs.","Container names target a specific context when an interface has multiple containers.",".layout { container: page / inline-size; }\n@container page (min-width: 50rem) { .sidebar { display: block; } }","Nomme un conteneur et cible-le dans une requête.","Name a container and target it in a query.","Comment nomme-t-on le conteneur dans cet exemple ?","How is the container named in this example?","page","page"),
    cssAdvancedCompact("css-a-093","Grilles imbriquées","Nested grids","Une grille CSS peut contenir une autre grille afin de créer des structures complexes et indépendantes.","A CSS grid can contain another grid to create complex independent structures.",".dashboard { display: grid; grid-template-columns: 15rem 1fr; }\n.content { display: grid; grid-template-columns: repeat(2, 1fr); }","Crée une grille de tableau de bord avec une grille interne de cartes.","Create a dashboard grid with an inner card grid.","Quelle propriété active une grille CSS ?","Which property enables a CSS grid?","display: grid","display: grid"),
    cssAdvancedCompact("css-a-094","Grille avec zones nommées","Grid named areas","grid-template-areas donne des noms aux zones d'une grille et rend sa structure plus lisible.","grid-template-areas names grid regions and makes the structure easier to read.",".page { display: grid; grid-template-areas: 'nav main' 'nav footer'; grid-template-columns: 14rem 1fr; }\nnav { grid-area: nav; }","Définis les zones nav, main et footer.","Define nav, main, and footer areas.","Quelle propriété attribue un nom à une zone ?","Which property assigns a name to an area?","grid-area","grid-area"),
    cssAdvancedCompact("css-a-095","Alignement de grille","Grid alignment","justify-items et align-items alignent les éléments dans leurs cellules selon les axes de la grille.","justify-items and align-items align items inside their grid cells along the grid axes.",".grid { display: grid; place-items: center; }","Centre les éléments dans chaque cellule.","Center items inside each cell.","Quelle propriété raccourcie règle les deux axes ?","Which shorthand controls both axes?","place-items","place-items"),
    cssAdvancedCompact("css-a-096","Alignement du contenu de grille","Grid content alignment","place-content aligne l'ensemble des pistes de grille dans l'espace disponible du conteneur.","place-content aligns the entire grid track collection within the container's available space.",".grid { display: grid; place-content: center; min-height: 30rem; }","Centre toute la grille dans un conteneur plus grand.","Center the whole grid inside a larger container.","Quelle propriété raccourcie aligne le contenu sur les deux axes ?","Which shorthand aligns content on both axes?","place-content","place-content"),
    cssAdvancedCompact("css-a-097","Pistes de grille flexibles","Flexible grid tracks","fr distribue l'espace libre entre les pistes de grille après la prise en compte des dimensions fixes.","fr distributes free space among grid tracks after fixed dimensions are considered.",".grid { display: grid; grid-template-columns: 1fr 2fr; }","Crée deux colonnes dont la seconde reçoit deux fois l'espace libre.","Create two columns where the second receives twice the free space.","Que représente l'unité fr ?","What does the fr unit represent?","Une fraction de l'espace libre","A fraction of free space"),
    cssAdvancedCompact("css-a-098","Pistes automatiques","Automatic grid tracks","grid-auto-rows définit la taille des lignes créées automatiquement lorsque la grille reçoit de nouveaux éléments.","grid-auto-rows sets the size of rows created automatically as new items enter the grid.",".grid { display: grid; grid-template-columns: repeat(3, 1fr); grid-auto-rows: minmax(8rem, auto); }","Définis une hauteur minimale pour les lignes automatiques.","Set a minimum height for automatically created rows.","Quelle propriété contrôle les lignes automatiques ?","Which property controls automatic rows?","grid-auto-rows","grid-auto-rows"),
    cssAdvancedCompact("css-a-099","Flux automatique de grille","Grid auto-flow","grid-auto-flow contrôle la manière dont les éléments sont placés dans les cellules disponibles.","grid-auto-flow controls how items are placed into available grid cells.",".grid { display: grid; grid-auto-flow: dense; }","Teste le placement dense avec des éléments de tailles différentes.","Test dense placement with differently sized items.","Quelle valeur tente de combler les trous précédents ?","Which value attempts to fill earlier gaps?","dense","dense"),
    cssAdvancedCompact("css-a-100","Grille responsive sans breakpoint","Responsive grid without breakpoints","auto-fit avec minmax permet de créer une grille qui ajuste automatiquement le nombre de colonnes.","auto-fit with minmax creates a grid that automatically adjusts the number of columns.",".cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(15rem, 1fr)); }","Construis une galerie responsive sans media query.","Build a responsive gallery without a media query.","Quelle fonction définit la taille minimale et maximale d'une piste ?","Which function defines a track's minimum and maximum size?","minmax()","minmax()"),
    cssAdvancedCompact("css-a-101","Sous-grilles avancées","Advanced subgrid","subgrid permet à une grille enfant de reprendre les pistes de sa grille parente pour aligner les contenus.","subgrid lets a child grid reuse its parent's tracks to align content.",".cards { display: grid; grid-template-columns: repeat(3, 1fr); }\n.card { display: grid; grid-template-rows: subgrid; }","Aligne les zones internes de plusieurs cartes avec subgrid.","Align inner sections of several cards using subgrid.","Quelle valeur reprend les pistes de la grille parente ?","Which value reuses the parent grid tracks?","subgrid","subgrid"),
    cssAdvancedCompact("css-a-102","Flexibilité des éléments flex","Flex item sizing","flex-basis définit la taille de base d'un élément flex avant la distribution de l'espace disponible.","flex-basis defines a flex item's base size before free space is distributed.",".item { flex: 1 1 18rem; }","Donne une base de 18rem à chaque carte flexible.","Give each flexible card an 18rem basis.","Quelle partie de flex définit la taille de base ?","Which part of flex defines the base size?","flex-basis","flex-basis"),
    cssAdvancedCompact("css-a-103","Réduction flex contrôlée","Controlled flex shrinking","flex-shrink détermine comment les éléments flex rétrécissent lorsque l'espace manque.","flex-shrink determines how flex items shrink when space is insufficient.",".sidebar { flex-shrink: 0; }\n.content { flex-shrink: 1; }","Empêche une barre latérale de rétrécir.","Prevent a sidebar from shrinking.","Quelle valeur empêche le rétrécissement ?","Which value prevents shrinking?","0","0"),
    cssAdvancedCompact("css-a-104","Croissance flex","Flex growth","flex-grow distribue l'espace libre entre les éléments flex selon leurs facteurs de croissance.","flex-grow distributes free space among flex items according to their growth factors.",".main { flex-grow: 1; }\n.aside { flex-grow: 2; }","Fais recevoir à l'aside deux fois le facteur de croissance du main.","Give the aside twice the growth factor of the main.","Quelle propriété contrôle la croissance ?","Which property controls growth?","flex-grow","flex-grow"),
    cssAdvancedCompact("css-a-105","Espacement avec gap","Spacing with gap","gap crée un espace entre les éléments d'une grille ou d'un conteneur flex sans ajouter de marge à chaque enfant.","gap creates space between grid or flex items without adding margins to each child.",".toolbar { display: flex; gap: 1rem; }","Remplace les marges des boutons par gap.","Replace button margins with gap.","Quelle propriété définit l'espace entre les éléments ?","Which property defines spacing between items?","gap","gap"),
    cssAdvancedCompact("css-a-106","Ordre visuel et sémantique","Visual and semantic order","order change l'ordre visuel des éléments flex ou grid mais ne modifie pas leur ordre logique dans le document.","order changes the visual order of flex or grid items but does not change their logical document order.",".item--featured { order: -1; }","Teste order tout en conservant un ordre HTML logique.","Test order while keeping a logical HTML order.","La propriété order change-t-elle l'ordre du DOM ?","Does the order property change DOM order?","Non","No"),
    cssAdvancedCompact("css-a-107","Positionnement sticky complexe","Advanced sticky positioning","position: sticky dépend du conteneur de défilement et nécessite généralement un seuil comme top.","position: sticky depends on the scroll container and usually needs a threshold such as top.",".sidebar { position: sticky; top: 2rem; align-self: start; }","Crée une barre latérale qui reste visible pendant le défilement de sa zone.","Create a sidebar that remains visible while its area scrolls.","Quelle propriété définit le seuil supérieur ?","Which property defines the top threshold?","top","top"),
    cssAdvancedCompact("css-a-108","Contexte d'empilement","Stacking context","Certains éléments et propriétés créent un contexte d'empilement indépendant pour leurs descendants.","Certain elements and properties create an independent stacking context for descendants.",".modal { position: relative; z-index: 10; }\n.modal__content { position: relative; z-index: 1; }","Analyse quel élément appartient à quel contexte d'empilement.","Analyze which element belongs to which stacking context.","Quelle propriété participe à l'ordre d'empilement ?","Which property contributes to stacking order?","z-index","z-index"),
    cssAdvancedCompact("css-a-109","Isolation de l'empilement","Stacking isolation","isolation: isolate crée un nouveau contexte d'empilement et aide à contenir les interactions de z-index.","isolation: isolate creates a new stacking context and helps contain z-index interactions.",".card { isolation: isolate; }","Isole les couches d'une carte de celles des autres composants.","Isolate a card's layers from those of other components.","Quelle valeur crée un contexte isolé ?","Which value creates an isolated context?","isolate","isolate"),
    cssAdvancedCompact("css-a-110","Contenu superposé","Layered content","Les pseudo-éléments et positionnements permettent de créer des couches décoratives sans ajouter de balises inutiles.","Pseudo-elements and positioning create decorative layers without unnecessary markup.",".card { position: relative; }\n.card::before { content: ''; position: absolute; inset: 0; pointer-events: none; }","Ajoute une couche décorative qui ne bloque pas les clics.","Add a decorative layer that does not block clicks.","Quelle propriété rend la couche insensible aux clics ?","Which property makes the layer ignore pointer clicks?","pointer-events: none","pointer-events: none"),
    cssAdvancedCompact("css-a-111","Pseudo-élément marker","Marker pseudo-element","::marker permet de personnaliser certains aspects du marqueur des éléments de liste.","::marker customizes certain aspects of list item markers.", "li::marker { color: #1769ff; font-size: 1.2em; }","Change la couleur des puces d'une liste.","Change the color of list bullets.","Quel pseudo-élément cible la puce ?","Which pseudo-element targets the bullet?","::marker","::marker"),
    cssAdvancedCompact("css-a-112","Pseudo-élément backdrop","Backdrop pseudo-element","::backdrop stylise l'arrière-plan situé derrière certains éléments affichés en mode supérieur, comme dialog plein écran.","::backdrop styles the backdrop behind certain top-layer elements, such as a fullscreen dialog.", "dialog::backdrop { background: rgb(10 20 40 / 65%); }","Assombris l'arrière-plan derrière une boîte de dialogue.","Dim the background behind a dialog.","Quel pseudo-élément cible l'arrière-plan du dialogue ?","Which pseudo-element targets the dialog backdrop?","::backdrop","::backdrop"),
    cssAdvancedCompact("css-a-113","Transitions de propriétés","Property transitions","transition-property indique les propriétés dont les changements doivent être animés.","transition-property specifies which property changes should be animated.",".button { transition-property: background-color, transform; transition-duration: 180ms; }","Anime seulement la couleur et la transformation d'un bouton.","Animate only a button's color and transform.","Quelle propriété liste les propriétés animées ?","Which property lists the animated properties?","transition-property","transition-property"),
    cssAdvancedCompact("css-a-114","Courbes de transition","Transition timing functions","transition-timing-function contrôle la vitesse de progression d'une transition dans le temps.","transition-timing-function controls how a transition progresses over time.",".panel { transition: transform 300ms cubic-bezier(.2,.8,.2,1); }","Crée une transition avec une courbe personnalisée.","Create a transition with a custom curve.","Quelle fonction permet une courbe personnalisée ?","Which function allows a custom curve?","cubic-bezier()","cubic-bezier()"),
    cssAdvancedCompact("css-a-115","Délais de transition","Transition delays","transition-delay retarde le début d'une transition et peut créer une séquence d'interactions.","transition-delay delays a transition's start and can create an interaction sequence.",".menu-item { transition: opacity 200ms ease 80ms; }","Ajoute un léger délai à l'apparition d'un élément de menu.","Add a short delay to a menu item's appearance.","Quelle valeur contrôle le délai ?","Which value controls the delay?","transition-delay","transition-delay"),
    cssAdvancedCompact("css-a-116","Animations à plusieurs étapes","Multi-step animations","@keyframes définit plusieurs états intermédiaires qu'une animation peut parcourir.","@keyframes defines multiple intermediate states an animation can pass through.", "@keyframes pulse { 0%,100% { opacity: .6; } 50% { opacity: 1; } }\n.badge { animation: pulse 1.4s infinite; }","Crée une animation de pulsation douce.","Create a soft pulsing animation.","Quelle règle définit les étapes d'une animation ?","Which rule defines animation steps?","@keyframes","@keyframes"),
    cssAdvancedCompact("css-a-117","Direction d'animation","Animation direction","animation-direction définit si une animation joue en avant, en arrière ou en alternance.","animation-direction defines whether an animation plays forward, backward, or alternates.",".loader { animation: spin 1s linear infinite alternate; }","Teste une animation qui alterne sa direction.","Test an animation that alternates its direction.","Quelle valeur alterne avant et arrière ?","Which value alternates forward and backward?","alternate","alternate"),
    cssAdvancedCompact("css-a-118","Remplissage d'animation","Animation fill mode","animation-fill-mode détermine quels styles sont appliqués avant ou après l'exécution de l'animation.","animation-fill-mode determines which styles apply before or after an animation runs.",".intro { animation: appear 500ms ease both; }","Conserve l'état final d'une animation d'apparition.","Keep the final state of an entrance animation.","Quelle valeur applique les styles avant et après ?","Which value applies styles both before and after?","both","both"),
    cssAdvancedCompact("css-a-119","État de lecture d'animation","Animation play state","animation-play-state permet de mettre en pause ou de reprendre une animation CSS.","animation-play-state allows a CSS animation to pause or resume.",".loader.paused { animation-play-state: paused; }","Ajoute une classe qui met l'animation en pause.","Add a class that pauses the animation.","Quelle valeur arrête temporairement une animation ?","Which value temporarily stops an animation?","paused","paused"),
    cssAdvancedCompact("css-a-120","Animations synchronisées","Synchronized animations","Des délais négatifs peuvent faire commencer plusieurs animations à des moments différents de leur cycle.","Negative delays can make several animations start at different points in their cycle.",".dot:nth-child(2) { animation-delay: -300ms; }","Décale le cycle initial de plusieurs points animés.","Offset the initial cycle of several animated dots.","Un délai négatif peut-il commencer au milieu du cycle ?","Can a negative delay start partway through a cycle?","Oui","Yes"),
    cssAdvancedCompact("css-a-121","Mouvement réduit et animations","Reduced motion and animations","Les animations non essentielles doivent être réduites ou supprimées lorsque l'utilisateur préfère moins de mouvement.","Non-essential animations should be reduced or removed when a user prefers less motion.", "@media (prefers-reduced-motion: reduce) { *, *::before, *::after { animation-duration: .01ms !important; transition-duration: .01ms !important; } }","Prévois une expérience sans animation décorative.","Provide an experience without decorative animation.","Quelle media feature détecte cette préférence ?","Which media feature detects this preference?","prefers-reduced-motion","prefers-reduced-motion"),
    cssAdvancedCompact("css-a-122","Animations liées au scroll","Scroll-linked animations","Les timelines de défilement peuvent lier la progression d'une animation à la position de défilement.","Scroll timelines can link animation progress to scroll position.", "@keyframes reveal { from { opacity: 0; } to { opacity: 1; } }\n.item { animation: reveal linear both; animation-timeline: view(); }","Teste une animation liée à la visibilité d'un élément.","Test an animation linked to an element's visibility.","Quelle fonction crée une timeline liée à la vue ?","Which function creates a view-linked timeline?","view()","view()"),
    cssAdvancedCompact("css-a-123","Timeline de scroll nommée","Named scroll timelines","Une timeline nommée peut être partagée entre une zone de défilement et une animation descendante.","A named timeline can be shared between a scroll container and a descendant animation.",".scroller { scroll-timeline-name: --reading; scroll-timeline-axis: block; }\n.progress { animation-timeline: --reading; }","Nomme une timeline de lecture et utilise-la pour une barre de progression.","Name a reading timeline and use it for a progress bar.","Quelle propriété nomme la timeline ?","Which property names the timeline?","scroll-timeline-name","scroll-timeline-name"),
    cssAdvancedCompact("css-a-124","Animation de transformation","Transform animation","transform permet de déplacer, faire pivoter ou mettre à l'échelle un élément sans changer le flux normal de mise en page.","transform moves, rotates, or scales an element without changing normal layout flow.",".tile { transform: translate3d(0, -8px, 0) scale(1.02); }","Anime une carte avec une légère élévation.","Animate a card with a slight lift.","Quelle propriété réalise la transformation ?","Which property performs the transformation?","transform","transform"),
    cssAdvancedCompact("css-a-125","Origine de transformation","Transform origin","transform-origin définit le point autour duquel une transformation est effectuée.","transform-origin defines the point around which a transformation occurs.",".door { transform-origin: left center; transform: rotateY(-25deg); }","Fais pivoter un élément autour de son bord gauche.","Rotate an element around its left edge.","Quelle propriété définit le pivot ?","Which property defines the pivot?","transform-origin","transform-origin"),
    cssAdvancedCompact("css-a-126","Perspective 3D","3D perspective","perspective définit la distance de projection utilisée pour donner une impression de profondeur aux transformations 3D.","perspective defines the projection distance used to create depth in 3D transforms.",".scene { perspective: 800px; }\n.card { transform: rotateY(18deg); }","Crée une scène avec un effet de profondeur modéré.","Create a scene with a moderate depth effect.","Quelle propriété crée la perspective du parent ?","Which property creates the parent's perspective?","perspective","perspective"),
    cssAdvancedCompact("css-a-127","Préservation 3D","Preserving 3D transforms","transform-style: preserve-3d permet aux descendants de conserver leur position dans l'espace 3D.","transform-style: preserve-3d lets descendants retain their positions in 3D space.",".scene { transform-style: preserve-3d; }","Construis une scène avec plusieurs faces en 3D.","Build a scene with several 3D faces.","Quelle valeur conserve l'espace 3D des descendants ?","Which value preserves descendants' 3D space?","preserve-3d","preserve-3d"),
    cssAdvancedCompact("css-a-128","Masquage de face","Backface visibility","backface-visibility contrôle si la face arrière d'un élément transformé en 3D est visible.","backface-visibility controls whether the back face of a 3D-transformed element is visible.",".card__back { backface-visibility: hidden; }","Cache la face arrière d'une carte retournable.","Hide the back face of a flipping card.","Quelle valeur masque la face arrière ?","Which value hides the back face?","hidden","hidden"),
    cssAdvancedCompact("css-a-129","Filtres graphiques","Graphic filters","filter applique des effets graphiques comme le flou, la luminosité, le contraste ou les niveaux de gris.","filter applies graphic effects such as blur, brightness, contrast, or grayscale.",".image { filter: saturate(1.25) contrast(1.05); }","Augmente légèrement la saturation d'une image.","Slightly increase an image's saturation.","Quelle propriété applique ces effets ?","Which property applies these effects?","filter","filter"),
    cssAdvancedCompact("css-a-130","Filtres d'arrière-plan","Backdrop filters","backdrop-filter applique des effets aux pixels visibles derrière un élément transparent ou semi-transparent.","backdrop-filter applies effects to pixels visible behind a transparent or translucent element.",".glass { background: rgb(255 255 255 / 20%); backdrop-filter: blur(14px); }","Crée un panneau de verre dépoli avec une solution de repli lisible.","Create a frosted-glass panel with a readable fallback.","Quelle propriété filtre l'arrière-plan derrière un élément ?","Which property filters the backdrop behind an element?","backdrop-filter","backdrop-filter"),
    cssAdvancedCompact("css-a-131","Modes de fusion","Blend modes","mix-blend-mode détermine comment les couleurs d'un élément se mélangent avec celles de son arrière-plan.","mix-blend-mode determines how an element's colors blend with its backdrop.",".label { mix-blend-mode: difference; }","Teste un mode de fusion sur un texte placé sur une image.","Test a blend mode on text placed over an image.","Quelle propriété définit le mode de fusion d'un élément ?","Which property defines an element's blend mode?","mix-blend-mode","mix-blend-mode"),
    cssAdvancedCompact("css-a-132","Modes de fusion d'arrière-plan","Background blend modes","background-blend-mode contrôle la fusion entre plusieurs couches d'arrière-plan d'un même élément.","background-blend-mode controls blending between multiple background layers on one element.",".hero { background-image: linear-gradient(#0006,#0006), url(hero.jpg); background-blend-mode: multiply; }","Assombris une image d'arrière-plan avec une couche de couleur.","Darken a background image with a color layer.","Quelle propriété fusionne les couches d'arrière-plan ?","Which property blends background layers?","background-blend-mode","background-blend-mode"),
    cssAdvancedCompact("css-a-133","Masques CSS","CSS masks","mask-image utilise une image ou un dégradé comme masque pour contrôler la visibilité des parties d'un élément.","mask-image uses an image or gradient as a mask to control which parts of an element are visible.",".fade { mask-image: linear-gradient(to bottom, black, transparent); }","Crée un fondu progressif en bas d'une image.","Create a gradual fade at the bottom of an image.","Quelle propriété définit l'image du masque ?","Which property defines the mask image?","mask-image","mask-image"),
    cssAdvancedCompact("css-a-134","Masque avec dégradé","Gradient masking","Un dégradé utilisé comme masque peut faire disparaître progressivement les bords d'une image.","A gradient used as a mask can gradually fade an image's edges.",".photo { mask-image: radial-gradient(ellipse, black 60%, transparent 100%); }","Crée un masque elliptique autour d'une photo.","Create an elliptical mask around a photo.","Quelle fonction produit un dégradé radial ?","Which function creates a radial gradient?","radial-gradient()","radial-gradient()"),
    cssAdvancedCompact("css-a-135","Découpe avec clip-path","Clipping with clip-path","clip-path définit une région de découpe qui détermine la partie visible d'un élément.","clip-path defines a clipping region that determines which part of an element is visible.",".shape { clip-path: polygon(50% 0, 100% 100%, 0 100%); }","Découpe une image en triangle.","Clip an image into a triangle.","Quelle propriété définit la zone de découpe ?","Which property defines the clipping region?","clip-path","clip-path"),
    cssAdvancedCompact("css-a-136","Formes CSS","CSS shapes","shape-outside permet au texte de s'enrouler autour d'une forme lorsque l'élément est flottant.","shape-outside lets text wrap around a shape when the element is floated.",".avatar { float: left; width: 9rem; shape-outside: circle(50%); }","Fais circuler le texte autour d'une image circulaire.","Make text flow around a circular image.","Quelle propriété définit la forme d'enroulement du texte ?","Which property defines the text-wrapping shape?","shape-outside","shape-outside"),
    cssAdvancedCompact("css-a-137","Images responsives avec object-fit","Responsive images with object-fit","object-fit ajuste le contenu d'une image ou vidéo à sa boîte sans déformer son rapport d'aspect.","object-fit fits an image or video into its box without distorting its aspect ratio.",".cover { width: 100%; height: 18rem; object-fit: cover; }","Crée une image de couverture qui remplit son cadre.","Create a cover image that fills its frame.","Quelle valeur remplit le cadre en pouvant couper l'image ?","Which value fills the frame while possibly cropping the image?","cover","cover"),
    cssAdvancedCompact("css-a-138","Position du contenu média","Media object positioning","object-position déplace le contenu média à l'intérieur de sa boîte lorsque object-fit laisse un espace ou coupe l'image.","object-position moves media content inside its box when object-fit leaves space or crops the image.",".cover { object-fit: cover; object-position: center 30%; }","Place le sujet principal d'une photo vers le haut du cadre.","Position the main subject of a photo toward the top of the frame.","Quelle propriété règle la position de l'image dans sa boîte ?","Which property sets the image position inside its box?","object-position","object-position"),
    cssAdvancedCompact("css-a-139","Dégradés complexes","Advanced gradients","Les dégradés linéaires, radiaux et coniques créent des fonds sans fichier image supplémentaire.","Linear, radial, and conic gradients create backgrounds without an extra image file.",".wheel { background: conic-gradient(red, yellow, lime, aqua, blue, magenta, red); }","Crée une roue de couleurs avec un dégradé conique.","Create a color wheel with a conic gradient.","Quelle fonction crée un dégradé conique ?","Which function creates a conic gradient?","conic-gradient()","conic-gradient()"),
    cssAdvancedCompact("css-a-140","Dégradés répétitifs","Repeating gradients","Les fonctions repeating-linear-gradient et repeating-radial-gradient créent des motifs répétés.","repeating-linear-gradient and repeating-radial-gradient create repeating patterns.",".stripes { background: repeating-linear-gradient(45deg, #1769ff 0 8px, white 8px 16px); }","Crée un motif de bandes diagonales.","Create a diagonal stripe pattern.","Quelle fonction répète un dégradé linéaire ?","Which function repeats a linear gradient?","repeating-linear-gradient()","repeating-linear-gradient()"),
    cssAdvancedCompact("css-a-141","Ombres multiples","Multiple shadows","box-shadow accepte plusieurs ombres séparées par des virgules pour créer de la profondeur.","box-shadow accepts multiple comma-separated shadows to create depth.",".card { box-shadow: 0 2px 6px #0002, 0 18px 40px #0001; }","Crée une ombre courte et une ombre diffuse.","Create a short shadow and a diffuse shadow.","Comment sépare-t-on plusieurs ombres ?","How are multiple shadows separated?","Par des virgules","With commas"),
    cssAdvancedCompact("css-a-142","Ombres de texte","Text shadows","text-shadow ajoute une ou plusieurs ombres au texte et doit conserver un contraste suffisant.","text-shadow adds one or more shadows to text and should preserve sufficient contrast.",".title { text-shadow: 0 2px 8px rgb(0 0 0 / 25%); }","Ajoute une ombre légère à un titre sur une image.","Add a subtle shadow to a heading over an image.","Quelle propriété ajoute une ombre au texte ?","Which property adds a shadow to text?","text-shadow","text-shadow"),
    cssAdvancedCompact("css-a-143","Bordures en dégradé","Gradient borders","border-image peut utiliser un dégradé comme source pour dessiner une bordure décorative.","border-image can use a gradient as a source to draw a decorative border.",".panel { border: 4px solid; border-image: linear-gradient(90deg, #1769ff, #16bfe5) 1; }","Crée une bordure en dégradé autour d'un panneau.","Create a gradient border around a panel.","Quelle propriété utilise la source de bordure ?","Which property uses the border source?","border-image","border-image"),
    cssAdvancedCompact("css-a-144","Coins avec rayon variable","Variable corner radii","border-radius accepte des valeurs différentes pour chaque coin et une syntaxe avec une barre pour les rayons horizontaux et verticaux.","border-radius accepts different values for each corner and slash syntax for horizontal and vertical radii.",".shape { border-radius: 50% 50% 10% 10% / 30% 30% 70% 70%; }","Crée une forme organique avec des rayons asymétriques.","Create an organic shape with asymmetric radii.","Quelle propriété arrondit les coins ?","Which property rounds corners?","border-radius","border-radius"),
    cssAdvancedCompact("css-a-145","Décoration de texte","Text decoration","text-decoration permet de contrôler ligne, style, couleur et épaisseur de la décoration du texte.","text-decoration controls the line, style, color, and thickness of text decoration.",".link { text-decoration: underline wavy #1769ff 2px; }","Crée un soulignement ondulé pour un lien spécial.","Create a wavy underline for a special link.","Quelle propriété raccourcie configure le soulignement ?","Which shorthand configures the underline?","text-decoration","text-decoration"),
    cssAdvancedCompact("css-a-146","Soulignement personnalisé","Custom underlines","text-underline-offset et text-decoration-thickness permettent d'améliorer l'apparence du soulignement.","text-underline-offset and text-decoration-thickness improve underline appearance.",".link { text-decoration-thickness: 2px; text-underline-offset: .2em; }","Éloigne le soulignement du texte et augmente son épaisseur.","Move the underline away from the text and increase its thickness.","Quelle propriété règle la distance du soulignement ?","Which property sets underline distance?","text-underline-offset","text-underline-offset"),
    cssAdvancedCompact("css-a-147","Césure linguistique","Language-aware hyphenation","hyphens: auto permet au navigateur de couper les mots selon les règles linguistiques lorsque la langue du document est définie.","hyphens: auto lets the browser hyphenate words according to language rules when the document language is set.",".article { hyphens: auto; }","Teste la césure automatique dans un paragraphe français avec lang=fr.","Test automatic hyphenation in a French paragraph with lang=fr.","Quelle valeur active la césure automatique ?","Which value enables automatic hyphenation?","auto","auto"),
    cssAdvancedCompact("css-a-148","Direction du texte","Text direction","direction et unicode-bidi permettent de gérer certains comportements de direction du texte, notamment pour les langues RTL.","direction and unicode-bidi manage text direction behavior, including right-to-left languages.",".rtl { direction: rtl; }\n.mixed { unicode-bidi: isolate; }","Prépare un composant capable d'afficher un texte RTL.","Prepare a component that can display RTL text.","Quelle valeur indique une direction droite-vers-gauche ?","Which value indicates right-to-left direction?","rtl","rtl"),
    cssAdvancedCompact("css-a-149","Propriétés logiques avancées","Advanced logical properties","Les propriétés logiques comme margin-inline et padding-block s'adaptent au sens d'écriture et à l'orientation du texte.","Logical properties such as margin-inline and padding-block adapt to writing direction and text orientation.",".card { margin-inline: auto; padding-block: 1.5rem; }","Remplace les marges gauche et droite par une propriété logique.","Replace left and right margins with a logical property.","Quelle propriété logique correspond aux marges horizontales en ligne ?","Which logical property corresponds to inline margins?","margin-inline","margin-inline"),
    cssAdvancedCompact("css-a-150","Projet final CSS avancé","Advanced CSS capstone project","Un projet avancé combine architecture, variables, responsive design, accessibilité, animations mesurées et composants réutilisables.","An advanced project combines architecture, variables, responsive design, accessibility, measured animations, and reusable components.",":root { --brand: #1769ff; --space: clamp(1rem, 3vw, 2rem); }\n.dashboard { display: grid; grid-template-columns: repeat(auto-fit, minmax(16rem, 1fr)); gap: var(--space); }\n.card { border-radius: 1rem; padding: var(--space); transition: transform 180ms ease; }\n@media (prefers-reduced-motion: reduce) { .card { transition: none; } }","Construis un tableau de bord responsive avec cartes, thème, états de focus, et prise en charge du mouvement réduit.","Build a responsive dashboard with cards, theming, focus states, and reduced-motion support.","Quels éléments doivent être réunis dans un projet CSS avancé ?","Which elements should be combined in an advanced CSS project?","Architecture, responsive design et accessibilité","Architecture, responsive design, and accessibility")
)
