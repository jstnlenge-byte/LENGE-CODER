package com.lenge.coder

private data class CppAdvancedTopic(
    val title: String,
    val titleEn: String,
    val explanation: String,
    val explanationEn: String,
    val code: String,
    val exercise: String,
    val exerciseEn: String
)

private fun cppAdvancedLesson(
    id: String,
    topic: CppAdvancedTopic
): LearningLesson {
    return LearningLesson(
        id = id,
        title = topic.title,
        titleEn = topic.titleEn,
        objective = "Maîtriser ${topic.title} en C++ avancé.",
        objectiveEn = "Master ${topic.titleEn} in advanced C++.",
        explanation = topic.explanation,
        explanationEn = topic.explanationEn,
        exampleCode = topic.code,
        codeWalkthrough = "Étudie chaque instruction, identifie les types utilisés, les données manipulées et le résultat produit. Modifie ensuite le code pour tester ton propre cas.",
        codeWalkthroughEn = "Study each instruction, identify the types used, the data being handled and the resulting output. Then modify the code to test your own case.",
        exercise = topic.exercise,
        exerciseEn = topic.exerciseEn,
        correction = "Correction : reprends l'exemple, adapte les noms et les valeurs à l'exercice, compile le programme et vérifie le résultat. Assure-toi de gérer les cas limites.",
        correctionEn = "Solution: adapt the example names and values to the exercise, compile the program and verify the result. Make sure to handle edge cases.",
        quiz = listOf(
            QuizQuestion(
                question = "Quel est l'objectif principal de ${topic.title} ?",
                answers = listOf(
                    "Appliquer correctement cette technique en C++",
                    "Supprimer toutes les variables",
                    "Éviter toute fonction",
                    "Remplacer le compilateur"
                ),
                correctAnswerIndex = 0,
                explanation = "Cette technique permet d'écrire des programmes C++ plus maîtrisés et adaptés au problème.",
                questionEn = "What is the main purpose of ${topic.titleEn}?",
                answersEn = listOf(
                    "Apply this technique correctly in C++",
                    "Remove all variables",
                    "Avoid every function",
                    "Replace the compiler"
                ),
                explanationEn = "This technique helps you write more controlled C++ programs suited to the problem."
            )
        )
    )
}

fun cppAdvancedLessons(): List<LearningLesson> {
    val topics = listOf(
        CppAdvancedTopic(
            "Pointeurs avancés",
            "Advanced pointers",
            "Un pointeur stocke l'adresse mémoire d'un objet. Il faut maîtriser son type, sa durée de vie et les risques de pointeur invalide.",
            "A pointer stores the memory address of an object. You must understand its type, lifetime and the risks of invalid pointers.",
            """
#include <iostream>
int main() {
    int value = 42;
    int* pointer = &value;
    std::cout << *pointer << '\n';
}
""",
            "Crée un pointeur vers un entier et modifie la valeur de l'entier à travers ce pointeur.",
            "Create a pointer to an integer and modify the integer through that pointer."
        ),
        CppAdvancedTopic(
            "Pointeurs constants",
            "Constant pointers",
            "Un pointeur constant ne peut pas être redirigé vers une autre adresse après son initialisation. La valeur pointée peut rester modifiable.",
            "A constant pointer cannot be redirected to another address after initialization. The pointed value may still be mutable.",
            """
int main() {
    int a = 10;
    int b = 20;
    int* const pointer = &a;
    *pointer = 15;
}
""",
            "Déclare un pointeur constant vers un entier et modifie uniquement la valeur pointée.",
            "Declare a constant pointer to an integer and modify only the pointed value."
        ),
        CppAdvancedTopic(
            "Pointeurs vers constantes",
            "Pointers to constants",
            "Avec const int*, le pointeur peut changer de cible, mais il ne peut pas modifier la valeur à travers cette adresse.",
            "With const int*, the pointer may change its target, but it cannot modify the value through that address.",
            """
int main() {
    int a = 10;
    const int* pointer = &a;
    pointer = nullptr;
}
""",
            "Crée un pointeur vers une valeur constante et explique pourquoi l'affectation directe est interdite.",
            "Create a pointer to a constant value and explain why direct assignment through it is forbidden."
        ),
        CppAdvancedTopic(
            "Arithmétique des pointeurs",
            "Pointer arithmetic",
            "L'arithmétique des pointeurs permet de parcourir un tableau. Les déplacements sont calculés selon la taille du type pointé.",
            "Pointer arithmetic allows array traversal. Movements are calculated according to the size of the pointed type.",
            """
#include <iostream>
int main() {
    int values[] = {10, 20, 30};
    int* p = values;
    std::cout << *(p + 1) << '\n';
}
""",
            "Parcours un tableau de cinq entiers avec un pointeur et affiche chaque élément.",
            "Traverse an array of five integers using a pointer and print every element."
        ),
        CppAdvancedTopic(
            "Pointeurs doubles",
            "Double pointers",
            "Un pointeur double stocke l'adresse d'un autre pointeur. Il est utile lorsqu'une fonction doit modifier un pointeur appartenant à son appelant.",
            "A double pointer stores the address of another pointer. It is useful when a function must modify a pointer owned by its caller.",
            """
#include <iostream>
int main() {
    int value = 7;
    int* p = &value;
    int** pp = &p;
    std::cout << **pp << '\n';
}
""",
            "Déclare un pointeur double et utilise-le pour afficher une variable entière.",
            "Declare a double pointer and use it to print an integer variable."
        ),
        CppAdvancedTopic(
            "Références et alias",
            "References and aliases",
            "Une référence est un autre nom pour un objet existant. Elle doit être initialisée et ne peut pas être réassignée à un autre objet.",
            "A reference is another name for an existing object. It must be initialized and cannot be reassigned to another object.",
            """
#include <iostream>
int main() {
    int score = 80;
    int& alias = score;
    alias += 5;
    std::cout << score << '\n';
}
""",
            "Crée une référence vers un compteur et augmente le compteur par cette référence.",
            "Create a reference to a counter and increment the counter through that reference."
        ),
        CppAdvancedTopic(
            "Références constantes",
            "Constant references",
            "Une référence constante permet de lire un objet sans le copier et sans autoriser sa modification à travers cette référence.",
            "A constant reference allows reading an object without copying it and without allowing modification through that reference.",
            """
#include <iostream>
void display(const int& value) {
    std::cout << value << '\n';
}
int main() {
    int number = 25;
    display(number);
}
""",
            "Écris une fonction qui reçoit une chaîne par référence constante et l'affiche.",
            "Write a function that receives a string by constant reference and prints it."
        ),
        CppAdvancedTopic(
            "Allocation dynamique avec new",
            "Dynamic allocation with new",
            "L'opérateur new réserve dynamiquement de la mémoire et retourne un pointeur. La mémoire doit être libérée si elle est gérée manuellement.",
            "The new operator dynamically allocates memory and returns a pointer. The memory must be released when managed manually.",
            """
#include <iostream>
int main() {
    int* value = new int(42);
    std::cout << *value << '\n';
    delete value;
}
""",
            "Alloue dynamiquement un entier, modifie sa valeur puis libère correctement la mémoire.",
            "Dynamically allocate an integer, change its value and release the memory correctly."
        ),
        CppAdvancedTopic(
            "Allocation dynamique de tableaux",
            "Dynamic array allocation",
            "new[] réserve un tableau dynamique. Il faut utiliser delete[] pour libérer correctement cette allocation.",
            "new[] allocates a dynamic array. You must use delete[] to release this allocation correctly.",
            """
#include <iostream>
int main() {
    int* values = new int[3]{1, 2, 3};
    std::cout << values[1] << '\n';
    delete[] values;
}
""",
            "Alloue un tableau dynamique de cinq notes et calcule leur moyenne.",
            "Allocate a dynamic array of five grades and calculate their average."
        ),
        CppAdvancedTopic(
            "Fuites mémoire",
            "Memory leaks",
            "Une fuite mémoire survient lorsqu'une allocation n'est plus accessible sans avoir été libérée. Les outils modernes de C++ réduisent ce risque.",
            "A memory leak occurs when an allocation is no longer reachable without being released. Modern C++ tools reduce this risk.",
            """
#include <memory>
int main() {
    auto value = std::make_unique<int>(42);
}
""",
            "Explique pourquoi unique_ptr est préférable à un pointeur brut pour une propriété exclusive.",
            "Explain why unique_ptr is preferable to a raw pointer for exclusive ownership."
        ),
        CppAdvancedTopic(
            "RAII et gestion des ressources",
            "RAII and resource management",
            "RAII associe la durée de vie d'une ressource à celle d'un objet. Le destructeur libère automatiquement la ressource.",
            "RAII ties a resource lifetime to an object's lifetime. Its destructor releases the resource automatically.",
            """
#include <fstream>
int main() {
    std::ofstream file("data.txt");
    file << "LENGE CODER";
}
""",
            "Utilise un objet de fichier pour écrire du texte et laisse sa destruction fermer le fichier.",
            "Use a file object to write text and let its destruction close the file."
        ),
        CppAdvancedTopic(
            "unique_ptr",
            "unique_ptr",
            "unique_ptr représente une propriété exclusive. Il ne peut pas être copié, mais sa propriété peut être transférée avec std::move.",
            "unique_ptr represents exclusive ownership. It cannot be copied, but ownership can be transferred with std::move.",
            """
#include <memory>
int main() {
    auto first = std::make_unique<int>(10);
    auto second = std::move(first);
}
""",
            "Crée un unique_ptr, transfère sa propriété à un second pointeur et vérifie le premier.",
            "Create a unique_ptr, transfer ownership to a second pointer and inspect the first."
        ),
        CppAdvancedTopic(
            "shared_ptr",
            "shared_ptr",
            "shared_ptr permet à plusieurs objets de partager la propriété d'une ressource. La ressource est détruite lorsque le dernier propriétaire disparaît.",
            "shared_ptr allows multiple objects to share ownership of a resource. The resource is destroyed when the last owner disappears.",
            """
#include <iostream>
#include <memory>
int main() {
    auto first = std::make_shared<int>(30);
    auto second = first;
    std::cout << first.use_count() << '\n';
}
""",
            "Crée deux shared_ptr partageant le même entier et affiche le nombre de propriétaires.",
            "Create two shared_ptr instances sharing the same integer and print the owner count."
        ),
        CppAdvancedTopic(
            "weak_ptr",
            "weak_ptr",
            "weak_ptr observe une ressource gérée par shared_ptr sans augmenter son compteur de propriété. Il aide à éviter certains cycles de références.",
            "weak_ptr observes a resource managed by shared_ptr without increasing its ownership count. It helps avoid some reference cycles.",
            """
#include <memory>
int main() {
    auto owner = std::make_shared<int>(12);
    std::weak_ptr<int> observer = owner;
    if (auto locked = observer.lock()) {
        *locked += 1;
    }
}
""",
            "Crée un weak_ptr à partir d'un shared_ptr et teste si la ressource est encore disponible.",
            "Create a weak_ptr from a shared_ptr and test whether the resource is still available."
        ),
        CppAdvancedTopic(
            "Déplacement de ressources",
            "Move semantics",
            "La sémantique de déplacement permet de transférer des ressources d'un objet à un autre sans effectuer nécessairement une copie coûteuse.",
            "Move semantics transfers resources from one object to another without necessarily performing an expensive copy.",
            """
#include <iostream>
#include <string>
#include <utility>
int main() {
    std::string first = "LENGE";
    std::string second = std::move(first);
    std::cout << second << '\n';
}
""",
            "Compare le comportement d'une copie et d'un déplacement de chaîne.",
            "Compare the behavior of copying and moving a string."
        ),
        CppAdvancedTopic(
            "Constructeur de déplacement",
            "Move constructor",
            "Un constructeur de déplacement initialise un nouvel objet en récupérant les ressources d'un objet temporaire ou explicitement déplacé.",
            "A move constructor initializes a new object by taking resources from a temporary or explicitly moved object.",
            """
#include <string>
#include <utility>
struct Buffer {
    std::string data;
    Buffer(std::string value) : data(std::move(value)) {}
};
int main() {
    Buffer item("C++");
}
""",
            "Crée une classe contenant une chaîne et ajoute un constructeur de déplacement approprié.",
            "Create a class containing a string and add an appropriate move constructor."
        ),
        CppAdvancedTopic(
            "Opérateur d'affectation par déplacement",
            "Move assignment operator",
            "L'opérateur d'affectation par déplacement transfère les ressources vers un objet déjà construit. Il doit gérer correctement l'ancienne ressource.",
            "The move assignment operator transfers resources into an already constructed object. It must correctly handle the old resource.",
            """
#include <string>
#include <utility>
int main() {
    std::string first = "source";
    std::string second = "destination";
    second = std::move(first);
}
""",
            "Étudie l'affectation par déplacement de deux chaînes et compare-la à une affectation classique.",
            "Study move assignment between two strings and compare it with ordinary assignment."
        ),
        CppAdvancedTopic(
            "Règle des cinq",
            "Rule of five",
            "Lorsqu'une classe gère directement une ressource, la règle des cinq examine destructeur, constructeur de copie, affectation par copie, constructeur de déplacement et affectation par déplacement.",
            "When a class directly manages a resource, the rule of five considers its destructor, copy constructor, copy assignment, move constructor and move assignment.",
            """
#include <string>
struct Record {
    std::string name;
    Record(const Record&) = default;
    Record& operator=(const Record&) = default;
    Record(Record&&) noexcept = default;
    Record& operator=(Record&&) noexcept = default;
    ~Record() = default;
};
int main() {
    Record r{"C++"};
}
""",
            "Identifie les cinq opérations spéciales d'une classe qui possède une ressource.",
            "Identify the five special operations of a class that owns a resource."
        ),
        CppAdvancedTopic(
            "Règle de zéro",
            "Rule of zero",
            "La règle de zéro recommande d'utiliser des membres qui gèrent déjà leurs ressources afin d'éviter d'écrire manuellement les opérations spéciales.",
            "The rule of zero recommends using members that already manage their resources to avoid manually writing special operations.",
            """
#include <string>
#include <vector>
struct Student {
    std::string name;
    std::vector<int> grades;
};
int main() {
    Student s{"Alex", {15, 18}};
}
""",
            "Conçois une classe étudiant sans écrire manuellement de destructeur ni de constructeur de copie.",
            "Design a student class without manually writing a destructor or copy constructor."
        ),
        CppAdvancedTopic(
            "Templates de fonctions",
            "Function templates",
            "Un template de fonction permet d'écrire une fonction générique dont le type est déterminé lors de l'utilisation.",
            "A function template lets you write a generic function whose type is determined when it is used.",
            """
#include <iostream>
template<typename T>
T maximum(T a, T b) {
    return a > b ? a : b;
}
int main() {
    std::cout << maximum(4, 9);
}
""",
            "Écris un template de fonction qui retourne le minimum de deux valeurs du même type.",
            "Write a function template that returns the minimum of two values of the same type."
        ),
        CppAdvancedTopic(
            "Templates de classes",
            "Class templates",
            "Un template de classe permet de définir une structure réutilisable avec différents types de données.",
            "A class template allows you to define a reusable structure with different data types.",
            """
template<typename T>
class Box {
public:
    T value;
    explicit Box(T item) : value(item) {}
};
int main() {
    Box<int> box(42);
}
""",
            "Crée une classe Box générique capable de contenir un entier ou une chaîne.",
            "Create a generic Box class that can contain an integer or a string."
        ),
        CppAdvancedTopic(
            "Paramètres non types des templates",
            "Non-type template parameters",
            "Un template peut recevoir une valeur constante comme paramètre, par exemple la taille d'un tableau connue à la compilation.",
            "A template can receive a constant value as a parameter, such as an array size known at compile time.",
            """
#include <array>
template<std::size_t N>
struct Data {
    std::array<int, N> values{};
};
int main() {
    Data<5> data;
}
""",
            "Crée un tableau std::array dont la taille est définie par un paramètre template.",
            "Create a std::array whose size is defined by a template parameter."
        ),
        CppAdvancedTopic(
            "Spécialisation de templates",
            "Template specialization",
            "La spécialisation permet de fournir une implémentation particulière pour un type précis ou un ensemble de paramètres.",
            "Specialization allows you to provide a particular implementation for a specific type or set of parameters.",
            """
#include <iostream>
template<typename T>
void show(T value) {
    std::cout << value << '\n';
}
template<>
void show<bool>(bool value) {
    std::cout << (value ? "true" : "false") << '\n';
}
int main() {
    show(true);
}
""",
            "Spécialise une fonction template pour afficher les booléens sous forme de texte.",
            "Specialize a function template to print booleans as text."
        ),
        CppAdvancedTopic(
            "Variadic templates",
            "Variadic templates",
            "Les templates variadiques acceptent un nombre variable de paramètres de types potentiellement différents.",
            "Variadic templates accept a variable number of parameters that may have different types.",
            """
#include <iostream>
void print() {}
template<typename T, typename... Rest>
void print(T first, Rest... rest) {
    std::cout << first << ' ';
    print(rest...);
}
int main() {
    print(1, "C++", 3.5);
}
""",
            "Écris une fonction variadique qui affiche plusieurs arguments successifs.",
            "Write a variadic function that prints several arguments in sequence."
        ),
        CppAdvancedTopic(
            "Concepts C++20",
            "C++20 concepts",
            "Les concepts expriment des contraintes sur les types acceptés par un template. Ils rendent les interfaces génériques plus claires.",
            "Concepts express constraints on types accepted by a template. They make generic interfaces clearer.",
            """
#include <concepts>
template<std::integral T>
T add(T a, T b) {
    return a + b;
}
int main() {
    return add(2, 3);
}
""",
            "Crée un template contraint avec std::integral qui additionne deux entiers.",
            "Create a constrained template using std::integral that adds two integers."
        ),
        CppAdvancedTopic(
            "requires expressions",
            "requires expressions",
            "Une expression requires décrit les opérations qu'un type doit supporter pour être accepté par un template.",
            "A requires expression describes the operations a type must support to be accepted by a template.",
            """
#include <concepts>
template<typename T>
requires requires(T a) { a + a; }
T combine(T a, T b) {
    return a + b;
}
int main() {
    return combine(2, 4);
}
""",
            "Ajoute une contrainte requires à une fonction générique qui utilise l'opérateur +.",
            "Add a requires constraint to a generic function that uses the + operator."
        ),
        CppAdvancedTopic(
            "if constexpr",
            "if constexpr",
            "if constexpr sélectionne une branche à la compilation selon une condition constante. Les branches incompatibles peuvent être écartées.",
            "if constexpr selects a branch at compile time based on a constant condition. Incompatible branches can be discarded.",
            """
#include <iostream>
#include <type_traits>
template<typename T>
void inspect(T value) {
    if constexpr (std::is_integral_v<T>)
        std::cout << "integer";
    else
        std::cout << "other";
}
int main() {
    inspect(10);
}
""",
            "Utilise if constexpr pour distinguer les types entiers et flottants.",
            "Use if constexpr to distinguish integral and floating-point types."
        ),
        CppAdvancedTopic(
            "Déduction auto",
            "auto type deduction",
            "auto demande au compilateur de déduire le type d'une variable à partir de son initialiseur. Il ne signifie pas que la variable change de type.",
            "auto asks the compiler to deduce a variable's type from its initializer. It does not mean that the variable changes type.",
            """
#include <iostream>
int main() {
    auto count = 12;
    auto ratio = 2.5;
    std::cout << count << ' ' << ratio;
}
""",
            "Déclare plusieurs variables avec auto et identifie leurs types déduits.",
            "Declare several variables using auto and identify their deduced types."
        ),
        CppAdvancedTopic(
            "decltype",
            "decltype",
            "decltype détermine le type d'une expression sans nécessairement l'évaluer. Il est utile pour les interfaces génériques.",
            "decltype determines the type of an expression without necessarily evaluating it. It is useful for generic interfaces.",
            """
#include <type_traits>
int main() {
    int value = 5;
    decltype(value) copy = 10;
    static_assert(std::is_same_v<decltype(copy), int>);
}
""",
            "Utilise decltype pour déclarer une variable du même type qu'une expression existante.",
            "Use decltype to declare a variable with the same type as an existing expression."
        ),
        CppAdvancedTopic(
            "Valeurs lvalue et rvalue",
            "Lvalues and rvalues",
            "Une lvalue désigne un objet identifiable et durablement accessible dans une expression. Une rvalue représente généralement une valeur temporaire.",
            "An lvalue identifies an object that can be accessed as an entity. An rvalue generally represents a temporary value.",
            """
#include <iostream>
int main() {
    int number = 10;
    int& left = number;
    int&& right = 20;
    std::cout << left + right;
}
""",
            "Identifie les lvalues et rvalues dans plusieurs expressions C++.",
            "Identify lvalues and rvalues in several C++ expressions."
        ),
        CppAdvancedTopic(
            "Références universelles",
            "Forwarding references",
            "Une référence de transfert apparaît notamment avec T&& dans un contexte de déduction de type. Elle peut se lier à une lvalue ou une rvalue.",
            "A forwarding reference appears notably with T&& in a type-deduction context. It can bind to an lvalue or an rvalue.",
            """
template<typename T>
void process(T&& value) {
    (void)value;
}
int main() {
    int number = 5;
    process(number);
    process(10);
}
""",
            "Écris un template qui accepte aussi bien une variable existante qu'une valeur temporaire.",
            "Write a template that accepts both an existing variable and a temporary value."
        ),
        CppAdvancedTopic(
            "Perfect forwarding",
            "Perfect forwarding",
            "std::forward conserve la catégorie de valeur d'un argument déduit afin de transmettre correctement les lvalues et rvalues.",
            "std::forward preserves the value category of a deduced argument so lvalues and rvalues are forwarded correctly.",
            """
#include <utility>
template<typename T>
void relay(T&& value) {
    auto local = std::forward<T>(value);
    (void)local;
}
int main() {
    relay(42);
}
""",
            "Crée une fonction relais qui transmet un argument avec std::forward.",
            "Create a relay function that forwards an argument using std::forward."
        ),
        CppAdvancedTopic(
            "Lambda expressions",
            "Lambda expressions",
            "Une lambda est une fonction anonyme qui peut capturer des variables de son environnement et être utilisée comme objet appelable.",
            "A lambda is an anonymous function that can capture variables from its environment and be used as a callable object.",
            """
#include <iostream>
int main() {
    int factor = 3;
    auto multiply = [factor](int value) {
        return value * factor;
    };
    std::cout << multiply(5);
}
""",
            "Crée une lambda qui capture un taux et calcule le prix après application de ce taux.",
            "Create a lambda that captures a rate and calculates a price after applying that rate."
        ),
        CppAdvancedTopic(
            "Captures par valeur et référence",
            "Value and reference captures",
            "Une capture par valeur conserve une copie de la variable. Une capture par référence permet à la lambda d'accéder à l'objet original.",
            "A value capture stores a copy of the variable. A reference capture lets the lambda access the original object.",
            """
#include <iostream>
int main() {
    int count = 0;
    auto increment = [&count]() { ++count; };
    increment();
    std::cout << count;
}
""",
            "Compare deux lambdas, l'une capturant un compteur par valeur et l'autre par référence.",
            "Compare two lambdas, one capturing a counter by value and the other by reference."
        ),
        CppAdvancedTopic(
            "Lambdas génériques",
            "Generic lambdas",
            "Une lambda générique utilise auto dans ses paramètres. Le compilateur génère les variantes adaptées aux types utilisés.",
            "A generic lambda uses auto in its parameters. The compiler generates suitable variants for the types used.",
            """
#include <iostream>
int main() {
    auto show = [](const auto& value) {
        std::cout << value << '\n';
    };
    show(42);
    show("C++");
}
""",
            "Écris une lambda générique qui affiche des entiers et des chaînes.",
            "Write a generic lambda that prints integers and strings."
        ),
        CppAdvancedTopic(
            "std::function",
            "std::function",
            "std::function est un wrapper qui peut stocker différentes fonctions, lambdas ou objets appelables compatibles avec une même signature.",
            "std::function is a wrapper that can store different functions, lambdas or callable objects compatible with one signature.",
            """
#include <functional>
#include <iostream>
int main() {
    std::function<int(int)> square =
        [](int value) { return value * value; };
    std::cout << square(6);
}
""",
            "Stocke une lambda dans std::function et appelle-la avec plusieurs valeurs.",
            "Store a lambda in std::function and call it with several values."
        ),
        CppAdvancedTopic(
            "std::bind",
            "std::bind",
            "std::bind construit un objet appelable en fixant certains arguments d'une fonction. Les lambdas sont souvent une alternative plus lisible.",
            "std::bind creates a callable object by fixing some function arguments. Lambdas are often a clearer alternative.",
            """
#include <functional>
#include <iostream>
int add(int a, int b) { return a + b; }
int main() {
    auto addTen = std::bind(add, 10, std::placeholders::_1);
    std::cout << addTen(5);
}
""",
            "Crée une fonction partiellement liée qui ajoute toujours dix à son argument.",
            "Create a partially bound function that always adds ten to its argument."
        ),
        CppAdvancedTopic(
            "Exceptions personnalisées",
            "Custom exceptions",
            "Une exception personnalisée peut hériter de std::exception afin de représenter une erreur métier avec un message explicite.",
            "A custom exception can inherit from std::exception to represent a domain error with a clear message.",
            """
#include <exception>
#include <iostream>
struct InvalidAge : std::exception {
    const char* what() const noexcept override {
        return "Invalid age";
    }
};
int main() {
    try { throw InvalidAge{}; }
    catch (const std::exception& e) {
        std::cout << e.what();
    }
}
""",
            "Définis une exception personnalisée pour signaler un solde insuffisant.",
            "Define a custom exception for reporting an insufficient balance."
        ),
        CppAdvancedTopic(
            "Propagation des exceptions",
            "Exception propagation",
            "Une exception non interceptée dans une fonction remonte vers son appelant jusqu'à trouver un bloc catch compatible.",
            "An exception not caught in a function propagates to its caller until a matching catch block is found.",
            """
#include <iostream>
void operation() {
    throw std::runtime_error("Failure");
}
int main() {
    try { operation(); }
    catch (const std::exception& e) {
        std::cout << e.what();
    }
}
""",
            "Crée deux fonctions et propage une exception de la seconde vers la première.",
            "Create two functions and propagate an exception from the second to the first."
        ),
        CppAdvancedTopic(
            "noexcept",
            "noexcept",
            "noexcept indique qu'une fonction ne doit pas laisser sortir d'exception. Une violation entraîne std::terminate.",
            "noexcept indicates that a function must not let an exception escape. Violating this causes std::terminate.",
            """
#include <iostream>
void show() noexcept {
    std::cout << "Safe operation";
}
int main() {
    show();
}
""",
            "Déclare une fonction noexcept qui effectue une opération simple sans lancer d'exception.",
            "Declare a noexcept function that performs a simple operation without throwing."
        ),
        CppAdvancedTopic(
            "std::optional",
            "std::optional",
            "std::optional représente une valeur qui peut être présente ou absente sans utiliser un pointeur nul ni une valeur spéciale.",
            "std::optional represents a value that may be present or absent without using a null pointer or a special sentinel value.",
            """
#include <iostream>
#include <optional>
std::optional<int> findScore(bool found) {
    if (found) return 95;
    return std::nullopt;
}
int main() {
    auto score = findScore(true);
    if (score) std::cout << *score;
}
""",
            "Écris une fonction qui retourne un âge facultatif selon la disponibilité d'un profil.",
            "Write a function that returns an optional age depending on profile availability."
        ),
        CppAdvancedTopic(
            "std::variant",
            "std::variant",
            "std::variant stocke une valeur parmi plusieurs types possibles. std::visit permet de traiter le type actuellement actif.",
            "std::variant stores a value from several possible types. std::visit processes the currently active type.",
            """
#include <iostream>
#include <variant>
#include <string>
int main() {
    std::variant<int, std::string> value = "C++";
    std::visit([](const auto& item) {
        std::cout << item;
    }, value);
}
""",
            "Crée un variant contenant un entier ou une chaîne et affiche sa valeur avec std::visit.",
            "Create a variant containing an integer or string and print its value with std::visit."
        ),
        CppAdvancedTopic(
            "std::any",
            "std::any",
            "std::any peut contenir une valeur de presque n'importe quel type copiable. std::any_cast permet de récupérer le type attendu.",
            "std::any can hold a value of almost any copyable type. std::any_cast retrieves the expected type.",
            """
#include <any>
#include <iostream>
#include <string>
int main() {
    std::any value = std::string("LENGE");
    std::cout << std::any_cast<std::string>(value);
}
""",
            "Stocke un entier puis une chaîne dans std::any et récupère chaque valeur avec le bon type.",
            "Store an integer and then a string in std::any and retrieve each value using the correct type."
        ),
        CppAdvancedTopic(
            "std::string_view",
            "std::string_view",
            "std::string_view représente une vue non propriétaire sur une séquence de caractères. La chaîne d'origine doit rester vivante.",
            "std::string_view is a non-owning view over a character sequence. The original string must remain alive.",
            """
#include <iostream>
#include <string_view>
void display(std::string_view text) {
    std::cout << text;
}
int main() {
    display("LENGE CODER");
}
""",
            "Écris une fonction qui reçoit un texte avec std::string_view sans effectuer de copie.",
            "Write a function that receives text using std::string_view without making a copy."
        ),
        CppAdvancedTopic(
            "std::span",
            "std::span",
            "std::span fournit une vue sur une séquence contiguë sans en prendre possession. Il permet de transmettre tableaux et vecteurs à une même fonction.",
            "std::span provides a view over a contiguous sequence without owning it. It allows arrays and vectors to be passed to the same function.",
            """
#include <iostream>
#include <span>
void display(std::span<const int> values) {
    for (int value : values) std::cout << value << ' ';
}
int main() {
    int data[] = {2, 4, 6};
    display(data);
}
""",
            "Écris une fonction qui calcule la somme d'une séquence reçue sous forme de std::span.",
            "Write a function that calculates the sum of a sequence received as std::span."
        ),
        CppAdvancedTopic(
            "std::array",
            "std::array",
            "std::array est un conteneur de taille fixe connu à la compilation. Il conserve les avantages des tableaux classiques avec une interface standard.",
            "std::array is a fixed-size container whose size is known at compile time. It provides the benefits of ordinary arrays with a standard interface.",
            """
#include <array>
#include <iostream>
int main() {
    std::array<int, 3> values{3, 6, 9};
    std::cout << values.size();
}
""",
            "Crée un std::array de six résultats et calcule le résultat maximal.",
            "Create a std::array of six results and calculate the maximum result."
        ),
        CppAdvancedTopic(
            "std::vector avancé",
            "Advanced std::vector",
            "std::vector est un tableau dynamique contigu. Sa capacité peut dépasser sa taille et une réallocation peut invalider certaines références.",
            "std::vector is a contiguous dynamic array. Its capacity may exceed its size and reallocation can invalidate some references.",
            """
#include <iostream>
#include <vector>
int main() {
    std::vector<int> values;
    values.reserve(100);
    values.push_back(10);
    std::cout << values.capacity();
}
""",
            "Compare size et capacity après plusieurs insertions dans un vector.",
            "Compare size and capacity after several insertions into a vector."
        ),
        CppAdvancedTopic(
            "std::deque",
            "std::deque",
            "std::deque est un conteneur à accès indexé qui permet des insertions efficaces aux deux extrémités.",
            "std::deque is an indexed container that supports efficient insertion at both ends.",
            """
#include <deque>
#include <iostream>
int main() {
    std::deque<int> tasks;
    tasks.push_front(1);
    tasks.push_back(2);
    std::cout << tasks.front() << tasks.back();
}
""",
            "Implémente une file de tâches où l'on peut ajouter au début et à la fin.",
            "Implement a task sequence where items can be added at both the front and back."
        ),
        CppAdvancedTopic(
            "std::list",
            "std::list",
            "std::list est une liste doublement chaînée. Les insertions et suppressions à une position connue sont efficaces, mais l'accès indexé est absent.",
            "std::list is a doubly linked list. Insertions and removals at a known position are efficient, but indexed access is unavailable.",
            """
#include <iostream>
#include <list>
int main() {
    std::list<int> values{1, 3};
    auto it = values.begin();
    ++it;
    values.insert(it, 2);
    for (int x : values) std::cout << x;
}
""",
            "Insère et supprime des éléments dans une std::list en utilisant des itérateurs.",
            "Insert and remove elements in a std::list using iterators."
        ),
        CppAdvancedTopic(
            "std::map",
            "std::map",
            "std::map stocke des paires clé-valeur triées selon un ordre de clés. Les recherches et insertions ont généralement un coût logarithmique.",
            "std::map stores key-value pairs ordered by their keys. Lookups and insertions generally have logarithmic complexity.",
            """
#include <iostream>
#include <map>
int main() {
    std::map<std::string, int> scores;
    scores["Alex"] = 90;
    std::cout << scores.at("Alex");
}
""",
            "Crée un registre de notes avec std::map et affiche la note d'un étudiant.",
            "Create a grade registry with std::map and print a student's grade."
        ),
        CppAdvancedTopic(
            "std::unordered_map",
            "std::unordered_map",
            "std::unordered_map utilise une table de hachage. Les opérations sont en moyenne constantes, mais peuvent devenir linéaires dans le pire cas.",
            "std::unordered_map uses a hash table. Operations are constant on average but can become linear in the worst case.",
            """
#include <iostream>
#include <unordered_map>
int main() {
    std::unordered_map<std::string, int> stock;
    stock["Laptop"] = 5;
    std::cout << stock["Laptop"];
}
""",
            "Construis un inventaire par nom de produit avec std::unordered_map.",
            "Build a product inventory keyed by product name using std::unordered_map."
        ),
        CppAdvancedTopic(
            "std::set",
            "std::set",
            "std::set stocke des valeurs uniques ordonnées. Il convient aux collections qui doivent éviter automatiquement les doublons.",
            "std::set stores unique ordered values. It is suitable for collections that must automatically avoid duplicates.",
            """
#include <iostream>
#include <set>
int main() {
    std::set<int> ids{3, 1, 3, 2};
    for (int id : ids) std::cout << id << ' ';
}
""",
            "Utilise std::set pour conserver une liste d'identifiants uniques et triés.",
            "Use std::set to maintain a list of unique sorted identifiers."
        ),
        CppAdvancedTopic(
            "std::unordered_set",
            "std::unordered_set",
            "std::unordered_set utilise le hachage pour conserver des valeurs uniques sans garantir leur ordre d'itération.",
            "std::unordered_set uses hashing to store unique values without guaranteeing iteration order.",
            """
#include <iostream>
#include <unordered_set>
int main() {
    std::unordered_set<int> ids{1, 2, 2, 3};
    std::cout << ids.size();
}
""",
            "Vérifie rapidement si un identifiant existe dans un ensemble non ordonné.",
            "Quickly check whether an identifier exists in an unordered set."
        ),
        CppAdvancedTopic(
            "Adaptateurs de conteneurs",
            "Container adapters",
            "Les adaptateurs stack, queue et priority_queue fournissent des interfaces spécialisées construites à partir d'autres conteneurs.",
            "The stack, queue and priority_queue adapters provide specialized interfaces built on top of other containers.",
            """
#include <iostream>
#include <queue>
#include <stack>
int main() {
    std::stack<int> history;
    history.push(10);
    history.push(20);
    std::cout << history.top();
}
""",
            "Choisis entre stack et queue pour modéliser un historique et une file d'attente.",
            "Choose between stack and queue to model a history and a waiting line."
        ),
        CppAdvancedTopic(
            "Itérateurs",
            "Iterators",
            "Les itérateurs fournissent une abstraction uniforme pour parcourir les éléments des conteneurs de la bibliothèque standard.",
            "Iterators provide a uniform abstraction for traversing elements of standard library containers.",
            """
#include <iostream>
#include <vector>
int main() {
    std::vector<int> values{2, 4, 6};
    for (auto it = values.begin(); it != values.end(); ++it)
        std::cout << *it << ' ';
}
""",
            "Parcours un vector avec des itérateurs et modifie les éléments lorsque cela est autorisé.",
            "Traverse a vector using iterators and modify elements when allowed."
        ),
        CppAdvancedTopic(
            "Itérateurs inverses",
            "Reverse iterators",
            "Les reverse iterators parcourent une séquence dans l'ordre inverse sans modifier l'ordre réel des éléments.",
            "Reverse iterators traverse a sequence in reverse order without changing the actual element order.",
            """
#include <iostream>
#include <vector>
int main() {
    std::vector<int> values{1, 2, 3};
    for (auto it = values.rbegin(); it != values.rend(); ++it)
        std::cout << *it << ' ';
}
""",
            "Affiche les éléments d'un vector du dernier au premier avec rbegin et rend.",
            "Print vector elements from last to first using rbegin and rend."
        ),
        CppAdvancedTopic(
            "Algorithmes de la STL",
            "STL algorithms",
            "Les algorithmes de la bibliothèque standard réalisent des opérations comme rechercher, trier, transformer ou compter sur des plages d'éléments.",
            "Standard library algorithms perform operations such as searching, sorting, transforming and counting ranges of elements.",
            """
#include <algorithm>
#include <iostream>
#include <vector>
int main() {
    std::vector<int> values{5, 1, 4};
    std::sort(values.begin(), values.end());
    for (int x : values) std::cout << x << ' ';
}
""",
            "Utilise sort, find et count_if sur un ensemble de résultats.",
            "Use sort, find and count_if on a collection of results."
        ),
        CppAdvancedTopic(
            "std::transform",
            "std::transform",
            "std::transform applique une opération à une plage et écrit les résultats dans une destination.",
            "std::transform applies an operation to a range and writes the results to a destination.",
            """
#include <algorithm>
#include <vector>
int main() {
    std::vector<int> values{1, 2, 3};
    std::transform(values.begin(), values.end(),
                   values.begin(),
                   [](int x) { return x * 2; });
}
""",
            "Transforme une liste de prix en prix majorés de dix pour cent.",
            "Transform a list of prices into prices increased by ten percent."
        ),
        CppAdvancedTopic(
            "std::accumulate",
            "std::accumulate",
            "std::accumulate combine les éléments d'une plage dans une valeur initiale, souvent pour calculer une somme ou un produit.",
            "std::accumulate combines range elements into an initial value, often to calculate a sum or product.",
            """
#include <numeric>
#include <vector>
int main() {
    std::vector<int> values{2, 3, 4};
    int total = std::accumulate(values.begin(), values.end(), 0);
}
""",
            "Calcule la somme et la moyenne d'un vector avec accumulate.",
            "Calculate the sum and average of a vector using accumulate."
        ),
        CppAdvancedTopic(
            "std::ranges",
            "std::ranges",
            "Les ranges de C++20 offrent une manière composable de travailler sur des séquences et de relier plusieurs opérations.",
            "C++20 ranges provide a composable way to work with sequences and connect multiple operations.",
            """
#include <algorithm>
#include <iostream>
#include <ranges>
#include <vector>
int main() {
    std::vector<int> values{1, 2, 3, 4};
    auto result = values | std::views::filter(
        [](int x) { return x % 2 == 0; });
    for (int x : result) std::cout << x;
}
""",
            "Filtre les nombres pairs d'un vector avec std::views::filter.",
            "Filter even numbers from a vector using std::views::filter."
        ),
        CppAdvancedTopic(
            "std::sort avec comparateur",
            "std::sort with comparator",
            "Un comparateur personnalisé permet de définir l'ordre de tri selon une règle métier, comme un prix ou une note.",
            "A custom comparator defines sorting order according to a business rule, such as price or grade.",
            """
#include <algorithm>
#include <vector>
int main() {
    std::vector<int> values{3, 8, 1};
    std::sort(values.begin(), values.end(),
              [](int a, int b) { return a > b; });
}
""",
            "Trie une liste de notes du plus élevé au plus faible avec un comparateur.",
            "Sort a list of grades from highest to lowest using a comparator."
        ),
        CppAdvancedTopic(
            "std::priority_queue",
            "std::priority_queue",
            "priority_queue permet de récupérer rapidement l'élément prioritaire. Par défaut, la plus grande valeur est au sommet.",
            "priority_queue provides quick access to the highest-priority element. By default, the largest value is on top.",
            """
#include <iostream>
#include <queue>
int main() {
    std::priority_queue<int> tasks;
    tasks.push(3);
    tasks.push(10);
    tasks.push(5);
    std::cout << tasks.top();
}
""",
            "Gère des tâches avec des priorités numériques et traite toujours la priorité la plus élevée.",
            "Manage tasks with numeric priorities and always process the highest priority first."
        )
    )


    val extraTopics = listOf(
        CppAdvancedTopic("Classes abstraites", "Abstract classes",
            "Une classe abstraite contient au moins une fonction virtuelle pure. Elle sert de contrat et ne peut pas être instanciée directement.",
            "An abstract class has at least one pure virtual function. It defines a contract and cannot be instantiated directly.",
            "#include <iostream>\nstruct Shape { virtual double area() const = 0; virtual ~Shape() = default; };\nstruct Square : Shape { double side; double area() const override { return side * side; } };\nint main() { Square s{4}; std::cout << s.area(); }",
            "Crée une classe abstraite Animal avec une fonction speak() et deux classes dérivées.",
            "Create an abstract Animal class with a speak() function and two derived classes."),
        CppAdvancedTopic("Fonctions virtuelles", "Virtual functions",
            "Une fonction virtuelle permet de choisir à l'exécution la méthode correspondant au type réel de l'objet.",
            "A virtual function selects at runtime the method corresponding to the object's actual type.",
            "#include <iostream>\nstruct Animal { virtual void speak() const { std::cout << \"Animal\"; } virtual ~Animal() = default; };\nstruct Dog : Animal { void speak() const override { std::cout << \"Woof\"; } };\nint main() { Dog d; Animal& a = d; a.speak(); }",
            "Ajoute une fonction virtuelle dans une classe de base et redéfinis-la dans deux classes dérivées.",
            "Add a virtual function to a base class and override it in two derived classes."),
        CppAdvancedTopic("Destructeurs virtuels", "Virtual destructors",
            "Un destructeur virtuel garantit la destruction correcte d'un objet dérivé lorsqu'il est supprimé via un pointeur de base.",
            "A virtual destructor ensures correct destruction of a derived object when deleted through a base pointer.",
            "#include <iostream>\nstruct Base { virtual ~Base() { std::cout << \"Base\"; } };\nstruct Child : Base { ~Child() override { std::cout << \"Child\"; } };\nint main() { Base* p = new Child; delete p; }",
            "Crée une hiérarchie de classes et vérifie l'ordre des destructeurs avec un pointeur de base.",
            "Create a class hierarchy and verify destructor order through a base pointer."),
        CppAdvancedTopic("Polymorphisme dynamique", "Runtime polymorphism",
            "Le polymorphisme dynamique permet d'utiliser une interface commune pour des objets de types dérivés différents.",
            "Runtime polymorphism allows a common interface to be used with objects of different derived types.",
            "#include <iostream>\nstruct Payment { virtual void pay() const = 0; virtual ~Payment() = default; };\nstruct Card : Payment { void pay() const override { std::cout << \"Card\"; } };\nvoid checkout(const Payment& p) { p.pay(); }\nint main() { Card c; checkout(c); }",
            "Crée trois méthodes de paiement partageant une même interface virtuelle.",
            "Create three payment methods sharing the same virtual interface."),
        CppAdvancedTopic("dynamic_cast", "dynamic_cast",
            "dynamic_cast effectue une conversion contrôlée dans une hiérarchie polymorphe. Pour un pointeur, l'échec retourne nullptr.",
            "dynamic_cast performs a checked cast in a polymorphic hierarchy. For a pointer, failure returns nullptr.",
            "#include <iostream>\nstruct Base { virtual ~Base() = default; };\nstruct Derived : Base { void run() { std::cout << \"OK\"; } };\nint main() { Base* p = new Derived; if (auto d = dynamic_cast<Derived*>(p)) d->run(); delete p; }",
            "Teste une conversion dynamique réussie puis une conversion qui échoue.",
            "Test a successful dynamic cast and then a cast that fails."),
        CppAdvancedTopic("override et final", "override and final",
            "override vérifie qu'une méthode redéfinit une méthode virtuelle. final empêche une nouvelle redéfinition ou dérivation.",
            "override verifies that a method overrides a virtual method. final prevents further overriding or derivation.",
            "#include <iostream>\nstruct Base { virtual void run() const { std::cout << \"Base\"; } };\nstruct Child final : Base { void run() const override { std::cout << \"Child\"; } };\nint main() { Child c; c.run(); }",
            "Utilise override pour sécuriser une redéfinition et final pour bloquer une extension.",
            "Use override to secure an override and final to prevent further extension."),
        CppAdvancedTopic("Héritage multiple", "Multiple inheritance",
            "L'héritage multiple permet à une classe de dériver de plusieurs classes de base. Il demande une attention particulière aux ambiguïtés.",
            "Multiple inheritance allows a class to derive from several base classes. It requires careful handling of ambiguities.",
            "#include <iostream>\nstruct Printer { void print() const { std::cout << \"Print\"; } };\nstruct Scanner { void scan() const { std::cout << \"Scan\"; } };\nstruct Machine : Printer, Scanner {};\nint main() { Machine m; m.print(); m.scan(); }",
            "Crée une classe multifonction qui hérite de deux interfaces distinctes.",
            "Create a multifunction class inheriting from two separate interfaces."),
        CppAdvancedTopic("Héritage virtuel", "Virtual inheritance",
            "L'héritage virtuel permet d'éviter plusieurs copies d'une même classe de base dans le cas du diamant.",
            "Virtual inheritance avoids multiple copies of the same base class in the diamond inheritance pattern.",
            "#include <iostream>\nstruct Device { int id = 1; };\nstruct Printer : virtual Device {};\nstruct Scanner : virtual Device {};\nstruct Copier : Printer, Scanner {};\nint main() { Copier c; std::cout << c.id; }",
            "Reproduis le problème du diamant puis corrige-le avec l'héritage virtuel.",
            "Reproduce the diamond problem and fix it using virtual inheritance."),
        CppAdvancedTopic("Composition plutôt qu'héritage", "Composition over inheritance",
            "La composition construit un objet à partir d'autres objets. Elle réduit souvent le couplage et rend les responsabilités plus faciles à remplacer.",
            "Composition builds an object from other objects. It often reduces coupling and makes responsibilities easier to replace.",
            "#include <iostream>\nstruct Engine { void start() { std::cout << \"Started\"; } };\nstruct Car { Engine engine; void start() { engine.start(); } };\nint main() { Car c; c.start(); }",
            "Conçois une voiture qui contient un moteur au lieu d'hériter de la classe Engine.",
            "Design a car that contains an engine instead of inheriting from Engine."),
        CppAdvancedTopic("Encapsulation avancée", "Advanced encapsulation",
            "L'encapsulation protège l'état interne d'un objet et expose des opérations contrôlées pour préserver ses invariants.",
            "Encapsulation protects an object's internal state and exposes controlled operations to preserve its invariants.",
            "#include <stdexcept>\nclass Account { double balance = 0; public: void deposit(double x) { if (x <= 0) throw std::invalid_argument(\"amount\"); balance += x; } double getBalance() const { return balance; } };\nint main() { Account a; a.deposit(50); }",
            "Crée une classe compte bancaire qui refuse les dépôts négatifs.",
            "Create a bank account class that rejects negative deposits."),
        CppAdvancedTopic("Classes imbriquées", "Nested classes",
            "Une classe imbriquée est déclarée dans une autre classe. Elle permet de regrouper un type étroitement lié à son contexte.",
            "A nested class is declared inside another class. It groups a type closely related to its enclosing context.",
            "#include <iostream>\nclass Network { public: class Address { public: int port = 8080; }; };\nint main() { Network::Address a; std::cout << a.port; }",
            "Déclare une classe Address à l'intérieur d'une classe Network.",
            "Declare an Address class inside a Network class."),
        CppAdvancedTopic("Méthodes statiques", "Static member functions",
            "Une méthode statique appartient à la classe et non à une instance. Elle n'accède directement qu'aux membres statiques.",
            "A static member function belongs to the class rather than an instance. It directly accesses only static members.",
            "#include <iostream>\nclass Counter { public: static int total; static int getTotal() { return total; } };\nint Counter::total = 0;\nint main() { std::cout << Counter::getTotal(); }",
            "Crée une classe qui compte le nombre d'objets créés grâce à un membre statique.",
            "Create a class that counts created objects using a static member."),
        CppAdvancedTopic("Membres const", "Const member functions",
            "Une méthode const promet de ne pas modifier l'état observable de l'objet. Elle peut être appelée sur des objets constants.",
            "A const member function promises not to modify the object's observable state. It can be called on constant objects.",
            "#include <iostream>\nclass Product { int price; public: explicit Product(int p): price(p) {} int getPrice() const { return price; } };\nint main() { const Product p(20); std::cout << p.getPrice(); }",
            "Ajoute des méthodes de lecture const à une classe Produit.",
            "Add const getter methods to a Product class."),
        CppAdvancedTopic("Initialisation des membres", "Member initialization",
            "Les listes d'initialisation construisent directement les membres avant l'exécution du corps du constructeur.",
            "Member initializer lists construct members directly before the constructor body executes.",
            "#include <string>\nclass User { const int id; std::string name; public: User(int i, std::string n): id(i), name(std::move(n)) {} };\nint main() { User u(1, \"Alex\"); }",
            "Initialise un membre const et une chaîne dans la liste d'initialisation.",
            "Initialize a const member and a string in the initializer list."),
        CppAdvancedTopic("Délégation de constructeurs", "Delegating constructors",
            "Un constructeur peut appeler un autre constructeur de la même classe afin de centraliser l'initialisation.",
            "A constructor can call another constructor of the same class to centralize initialization.",
            "#include <string>\nclass User { std::string name; int age; public: User(): User(\"Guest\", 0) {} User(std::string n, int a): name(std::move(n)), age(a) {} };\nint main() { User u; }",
            "Crée un constructeur par défaut qui délègue à un constructeur complet.",
            "Create a default constructor that delegates to a full constructor."),
        CppAdvancedTopic("Opérateurs de conversion", "Conversion operators",
            "Un opérateur de conversion permet à un objet de fournir explicitement une valeur d'un autre type. explicit limite les conversions implicites.",
            "A conversion operator lets an object provide a value of another type. explicit restricts implicit conversions.",
            "#include <iostream>\nclass Score { int value; public: explicit Score(int v): value(v) {} explicit operator int() const { return value; } };\nint main() { Score s(90); std::cout << static_cast<int>(s); }",
            "Ajoute une conversion explicite d'une classe Distance vers un nombre.",
            "Add an explicit conversion from a Distance class to a number."),
        CppAdvancedTopic("Surcharge de l'opérateur d'appel", "Function call operator",
            "operator() permet à un objet de se comporter comme une fonction. Ces objets sont appelés foncteurs.",
            "operator() lets an object behave like a function. Such objects are called function objects or functors.",
            "#include <iostream>\nstruct Multiplier { int factor; int operator()(int x) const { return x * factor; } };\nint main() { Multiplier m{3}; std::cout << m(5); }",
            "Crée un foncteur qui applique une remise à un prix.",
            "Create a functor that applies a discount to a price."),
        CppAdvancedTopic("Surcharge des opérateurs de comparaison", "Comparison operator overloading",
            "La surcharge des comparaisons définit comment deux objets métier sont comparés. C++20 permet aussi l'opérateur spaceship.",
            "Comparison overloading defines how two domain objects are compared. C++20 also provides the spaceship operator.",
            "#include <compare>\nstruct Version { int major; int minor; auto operator<=>(const Version&) const = default; };\nint main() { Version a{1, 2}, b{1, 3}; return a < b ? 0 : 1; }",
            "Compare deux versions logicielles en utilisant leurs numéros majeur et mineur.",
            "Compare two software versions using their major and minor numbers."),
        CppAdvancedTopic("Opérateurs de flux", "Stream operator overloading",
            "Les opérateurs << et >> peuvent être surchargés pour rendre les objets compatibles avec les flux d'entrée et de sortie.",
            "The << and >> operators can be overloaded to make objects compatible with input and output streams.",
            "#include <iostream>\nstruct Point { int x, y; };\nstd::ostream& operator<<(std::ostream& out, const Point& p) { return out << '(' << p.x << ',' << p.y << ')'; }\nint main() { std::cout << Point{2, 4}; }",
            "Surcharge << pour afficher proprement une classe Point.",
            "Overload << to print a Point class cleanly."),
        CppAdvancedTopic("Pattern Singleton", "Singleton pattern",
            "Singleton limite une classe à une instance accessible par un point d'accès commun. Son usage doit être évalué car il introduit un état global.",
            "Singleton limits a class to one instance accessible through a shared access point. Its use should be evaluated because it introduces global state.",
            "#include <iostream>\nclass Config { public: static Config& instance() { static Config value; return value; } void show() const { std::cout << \"Config\"; } };\nint main() { Config::instance().show(); }",
            "Implémente une configuration partagée avec une instance locale statique.",
            "Implement shared configuration using a local static instance."),
        CppAdvancedTopic("Pattern Factory", "Factory pattern",
            "Factory centralise la création d'objets et évite de disperser la logique de construction dans le programme.",
            "Factory centralizes object creation and avoids scattering construction logic throughout the program.",
            "#include <memory>\nstruct Shape { virtual ~Shape() = default; };\nstruct Circle : Shape {};\nstd::unique_ptr<Shape> makeShape() { return std::make_unique<Circle>(); }\nint main() { auto s = makeShape(); }",
            "Crée une fonction factory qui retourne différentes formes selon un choix.",
            "Create a factory function that returns different shapes based on a choice."),
        CppAdvancedTopic("Pattern Strategy", "Strategy pattern",
            "Strategy encapsule plusieurs algorithmes interchangeables derrière une interface commune.",
            "Strategy encapsulates interchangeable algorithms behind a common interface.",
            "#include <iostream>\nstruct Discount { virtual double apply(double p) const = 0; virtual ~Discount() = default; };\nstruct NoDiscount : Discount { double apply(double p) const override { return p; } };\nint main() { NoDiscount d; std::cout << d.apply(100); }",
            "Crée deux stratégies de calcul de remise et sélectionne celle à utiliser.",
            "Create two discount strategies and select which one to use."),
        CppAdvancedTopic("Pattern Observer", "Observer pattern",
            "Observer permet à plusieurs objets abonnés d'être avertis lorsqu'un sujet change d'état.",
            "Observer allows multiple subscribers to be notified when a subject changes state.",
            "#include <functional>\n#include <vector>\nstruct Event { std::vector<std::function<void(int)>> listeners; void subscribe(std::function<void(int)> f) { listeners.push_back(f); } void notify(int x) { for (auto& f : listeners) f(x); } };\nint main() { Event e; e.subscribe([](int x) { (void)x; }); e.notify(1); }",
            "Crée un sujet qui notifie deux observateurs lorsqu'une valeur change.",
            "Create a subject that notifies two observers when a value changes."),
        CppAdvancedTopic("Pattern Adapter", "Adapter pattern",
            "Adapter convertit l'interface d'un composant en une interface attendue par le client.",
            "Adapter converts a component's interface into an interface expected by the client.",
            "#include <iostream>\nstruct OldPrinter { void oldPrint() { std::cout << \"Printed\"; } };\nstruct PrinterAdapter { OldPrinter& old; void print() { old.oldPrint(); } };\nint main() { OldPrinter p; PrinterAdapter a{p}; a.print(); }",
            "Adapte une ancienne API d'impression à une nouvelle interface print().",
            "Adapt an old printing API to a new print() interface."),
        CppAdvancedTopic("Pattern Decorator", "Decorator pattern",
            "Decorator ajoute des responsabilités à un objet en l'enveloppant sans modifier sa classe d'origine.",
            "Decorator adds responsibilities to an object by wrapping it without modifying its original class.",
            "#include <iostream>\nstruct Message { virtual void show() const { std::cout << \"Hello\"; } virtual ~Message() = default; };\nstruct Prefix : Message { Message& inner; Prefix(Message& m): inner(m) {} void show() const override { std::cout << \"[INFO] \"; inner.show(); } };\nint main() { Message m; Prefix p(m); p.show(); }",
            "Ajoute un décorateur qui préfixe un message avec un niveau de journalisation.",
            "Add a decorator that prefixes a message with a logging level."),
        CppAdvancedTopic("Principe SOLID : responsabilité unique", "SOLID: single responsibility",
            "Le principe de responsabilité unique recommande qu'une classe ait une seule raison principale de changer.",
            "The single responsibility principle recommends that a class have one main reason to change.",
            "struct Invoice { double total() const { return 100.0; } };\nstruct InvoicePrinter { void print(const Invoice&) {} };\nint main() { Invoice i; InvoicePrinter p; p.print(i); }",
            "Sépare le calcul d'une facture et son affichage dans deux classes.",
            "Separate invoice calculation and printing into two classes."),
        CppAdvancedTopic("Principe SOLID : ouvert-fermé", "SOLID: open-closed principle",
            "Le principe ouvert-fermé recommande d'étendre le comportement sans modifier constamment le code déjà testé.",
            "The open-closed principle recommends extending behavior without constantly modifying already tested code.",
            "#include <iostream>\nstruct Area { virtual double get() const = 0; virtual ~Area() = default; };\nstruct Square : Area { double side; double get() const override { return side * side; } };\nint main() { Square s{3}; std::cout << s.get(); }",
            "Ajoute une nouvelle forme sans modifier le code qui utilise l'interface Area.",
            "Add a new shape without modifying code that uses the Area interface."),
        CppAdvancedTopic("Principe SOLID : substitution de Liskov", "SOLID: Liskov substitution",
            "Une classe dérivée doit pouvoir remplacer sa classe de base sans casser les attentes du programme.",
            "A derived class should be usable wherever its base class is expected without breaking program expectations.",
            "struct Reader { virtual int read() = 0; virtual ~Reader() = default; };\nstruct FileReader : Reader { int read() override { return 1; } };\nint useReader(Reader& r) { return r.read(); }\nint main() { FileReader f; return useReader(f); }",
            "Conçois une hiérarchie où chaque classe dérivée respecte le contrat de la classe de base.",
            "Design a hierarchy where every derived class respects the base class contract."),
        CppAdvancedTopic("Principe SOLID : ségrégation des interfaces", "SOLID: interface segregation",
            "Les clients ne devraient pas dépendre de méthodes qu'ils n'utilisent pas. Plusieurs petites interfaces sont parfois préférables à une grande.",
            "Clients should not depend on methods they do not use. Several small interfaces may be better than one large interface.",
            "struct Printable { virtual void print() = 0; virtual ~Printable() = default; };\nstruct Scannable { virtual void scan() = 0; virtual ~Scannable() = default; };\nstruct Printer : Printable { void print() override {} };\nint main() { Printer p; p.print(); }",
            "Sépare les capacités d'impression et de numérisation en interfaces distinctes.",
            "Separate printing and scanning capabilities into distinct interfaces."),
        CppAdvancedTopic("Principe SOLID : inversion des dépendances", "SOLID: dependency inversion",
            "Les modules de haut niveau doivent dépendre d'abstractions plutôt que de détails concrets.",
            "High-level modules should depend on abstractions rather than concrete details.",
            "#include <iostream>\nstruct Logger { virtual void write() = 0; virtual ~Logger() = default; };\nstruct ConsoleLogger : Logger { void write() override { std::cout << \"Log\"; } };\nstruct App { Logger& logger; void run() { logger.write(); } };\nint main() { ConsoleLogger l; App a{l}; a.run(); }",
            "Injecte une interface Logger dans une classe Application au lieu de créer le logger à l'intérieur.",
            "Inject a Logger interface into an Application class instead of creating the logger inside it."),
        CppAdvancedTopic("Séparation des fichiers header et source", "Header and source separation",
            "Les déclarations sont généralement placées dans les fichiers .hpp et les définitions dans les fichiers .cpp pour organiser les projets.",
            "Declarations are commonly placed in .hpp files and definitions in .cpp files to organize projects.",
            "// User.hpp\n#pragma once\nclass User { public: void greet() const; };\n// User.cpp\n#include \"User.hpp\"\n#include <iostream>\nvoid User::greet() const { std::cout << \"Hello\"; }",
            "Sépare une classe Calculator entre un fichier d'en-tête et un fichier source.",
            "Split a Calculator class between a header file and a source file."),
        CppAdvancedTopic("Protection des en-têtes", "Header guards",
            "Les gardes d'inclusion empêchent qu'un même en-tête soit traité plusieurs fois dans une unité de compilation.",
            "Header guards prevent the same header from being processed multiple times in one translation unit.",
            "#ifndef USER_HPP\n#define USER_HPP\nstruct User { int id; };\n#endif",
            "Ajoute des gardes d'inclusion à un fichier d'en-tête contenant une classe.",
            "Add include guards to a header file containing a class."),
        CppAdvancedTopic("Préprocesseur conditionnel", "Conditional preprocessing",
            "Les directives conditionnelles permettent de compiler certains blocs selon des macros ou la plateforme ciblée.",
            "Conditional directives allow selected blocks to be compiled according to macros or the target platform.",
            "#include <iostream>\nint main() {\n#ifdef NDEBUG\nstd::cout << \"Release\";\n#else\nstd::cout << \"Debug\";\n#endif\n}",
            "Affiche un message différent selon qu'une macro DEBUG est définie.",
            "Print a different message depending on whether a DEBUG macro is defined."),
        CppAdvancedTopic("Macros et alternatives modernes", "Macros and modern alternatives",
            "Les macros remplacent du texte avant la compilation. Les constantes et fonctions inline sont souvent plus sûres et mieux typées.",
            "Macros replace text before compilation. Constants and inline functions are often safer and better typed.",
            "#include <iostream>\nconstexpr int doubleValue(int x) { return x * 2; }\nint main() { std::cout << doubleValue(5); }",
            "Remplace une macro de calcul par une fonction constexpr.",
            "Replace a calculation macro with a constexpr function."),
        CppAdvancedTopic("Namespaces avancés", "Advanced namespaces",
            "Les espaces de noms regroupent les symboles et préviennent les collisions de noms dans les grands projets.",
            "Namespaces group symbols and prevent name collisions in large projects.",
            "#include <iostream>\nnamespace billing { void run() { std::cout << \"Billing\"; } }\nnamespace reports { void run() { std::cout << \"Reports\"; } }\nint main() { billing::run(); reports::run(); }",
            "Crée deux namespaces qui possèdent chacun une fonction portant le même nom.",
            "Create two namespaces that each contain a function with the same name."),
        CppAdvancedTopic("Alias de namespaces", "Namespace aliases",
            "Un alias de namespace fournit un nom plus court pour accéder à un espace de noms long.",
            "A namespace alias provides a shorter name for accessing a long namespace.",
            "#include <iostream>\nnamespace company { namespace technology { void start() { std::cout << \"Start\"; } } }\nnamespace tech = company::technology;\nint main() { tech::start(); }",
            "Crée un alias pour un namespace imbriqué et utilise-le dans main().",
            "Create an alias for a nested namespace and use it in main()."),
        CppAdvancedTopic("Espaces de noms anonymes", "Unnamed namespaces",
            "Un namespace anonyme donne une liaison interne aux noms qu'il contient dans le fichier courant.",
            "An unnamed namespace gives internal linkage to the names it contains in the current file.",
            "#include <iostream>\nnamespace { int internalValue = 42; }\nint main() { std::cout << internalValue; }",
            "Place une fonction utilitaire privée au fichier dans un namespace anonyme.",
            "Place a file-private utility function in an unnamed namespace."),
        CppAdvancedTopic("constexpr avancé", "Advanced constexpr",
            "constexpr permet d'évaluer une fonction ou une expression à la compilation lorsque ses arguments le permettent.",
            "constexpr allows a function or expression to be evaluated at compile time when its arguments permit it.",
            "#include <array>\nconstexpr int square(int x) { return x * x; }\nint main() { constexpr int result = square(8); std::array<int, result> data{}; }",
            "Écris une fonction constexpr qui calcule le cube d'un entier connu à la compilation.",
            "Write a constexpr function that calculates the cube of an integer known at compile time."),
        CppAdvancedTopic("consteval", "consteval",
            "consteval impose qu'une fonction soit évaluée à la compilation. Elle ne peut pas être appelée avec des arguments nécessitant une évaluation à l'exécution.",
            "consteval requires a function to be evaluated at compile time. It cannot be called with arguments requiring runtime evaluation.",
            "consteval int square(int x) { return x * x; }\nint main() { constexpr int value = square(6); }",
            "Crée une fonction consteval qui calcule une valeur de configuration fixe.",
            "Create a consteval function that calculates a fixed configuration value."),
        CppAdvancedTopic("constinit", "constinit",
            "constinit exige l'initialisation statique d'une variable à durée de stockage statique ou thread-local, sans rendre la variable constante.",
            "constinit requires static initialization for a static-storage or thread-local variable without making the variable constant.",
            "constinit int applicationVersion = 3;\nint main() { applicationVersion++; }",
            "Déclare une variable globale constinit et montre qu'elle reste modifiable.",
            "Declare a global constinit variable and show that it remains mutable."),
        CppAdvancedTopic("Modules C++20", "C++20 modules",
            "Les modules permettent d'exporter des déclarations depuis une unité de module et constituent une alternative moderne aux inclusions textuelles.",
            "Modules allow declarations to be exported from a module unit and provide a modern alternative to textual inclusion.",
            "// math.cppm\nexport module math;\nexport int add(int a, int b) { return a + b; }\n// main.cpp uses: import math;",
            "Organise une petite bibliothèque mathématique avec un module exporté et un fichier utilisateur.",
            "Organize a small math library with an exported module and a user file."),
        CppAdvancedTopic("Coroutines C++20", "C++20 coroutines",
            "Les coroutines peuvent suspendre et reprendre une fonction. Leur utilisation nécessite un type de retour adapté et un mécanisme de promesse.",
            "Coroutines can suspend and resume a function. Their use requires a suitable return type and a promise mechanism.",
            "// Conceptual coroutine structure\n#include <coroutine>\nstruct Task { struct promise_type { Task get_return_object() { return {}; } std::suspend_never initial_suspend() noexcept { return {}; } std::suspend_never final_suspend() noexcept { return {}; } void return_void() {} void unhandled_exception() {} }; };\nTask work() { co_return; }\nint main() { work(); }",
            "Étudie le rôle de promise_type, initial_suspend et final_suspend dans une coroutine.",
            "Study the role of promise_type, initial_suspend and final_suspend in a coroutine."),
        CppAdvancedTopic("std::thread", "std::thread",
            "std::thread lance une fonction dans un nouveau fil d'exécution. Le programme doit attendre sa fin ou transférer sa gestion.",
            "std::thread runs a function on a new execution thread. The program must join it or transfer its management.",
            "#include <iostream>\n#include <thread>\nint main() { std::thread worker([] { std::cout << \"Working\"; }); worker.join(); }",
            "Lance un thread qui calcule une valeur puis attends sa terminaison avec join().",
            "Launch a thread that calculates a value and wait for it using join()."),
        CppAdvancedTopic("std::jthread", "std::jthread",
            "std::jthread, introduit en C++20, rejoint automatiquement son thread à la destruction et prend en charge l'arrêt coopératif.",
            "std::jthread, introduced in C++20, automatically joins its thread on destruction and supports cooperative cancellation.",
            "#include <iostream>\n#include <thread>\nint main() { std::jthread worker([] { std::cout << \"Safe thread\"; }); }",
            "Remplace un std::thread simple par std::jthread et compare leur gestion de durée de vie.",
            "Replace a simple std::thread with std::jthread and compare their lifetime management."),
        CppAdvancedTopic("std::mutex", "std::mutex",
            "Un mutex protège une section critique afin qu'un seul thread à la fois accède à une ressource partagée.",
            "A mutex protects a critical section so only one thread at a time accesses a shared resource.",
            "#include <iostream>\n#include <mutex>\n#include <thread>\nint main() { std::mutex m; int value = 0; auto work = [&] { std::lock_guard<std::mutex> lock(m); ++value; }; std::thread a(work), b(work); a.join(); b.join(); std::cout << value; }",
            "Protège un compteur partagé utilisé par deux threads avec un mutex.",
            "Protect a shared counter used by two threads with a mutex."),
        CppAdvancedTopic("std::lock_guard", "std::lock_guard",
            "lock_guard verrouille un mutex à sa construction et le libère automatiquement à sa destruction.",
            "lock_guard locks a mutex when constructed and automatically unlocks it when destroyed.",
            "#include <mutex>\nint main() { std::mutex m; { std::lock_guard<std::mutex> lock(m); /* critical section */ } }",
            "Utilise lock_guard pour protéger une mise à jour et garantir la libération du verrou.",
            "Use lock_guard to protect an update and guarantee that the lock is released."),
        CppAdvancedTopic("std::unique_lock", "std::unique_lock",
            "unique_lock possède un verrou de manière flexible. Il peut être différé, libéré temporairement ou déplacé.",
            "unique_lock owns a lock flexibly. It can be deferred, temporarily unlocked or moved.",
            "#include <mutex>\nint main() { std::mutex m; std::unique_lock<std::mutex> lock(m, std::defer_lock); lock.lock(); lock.unlock(); }",
            "Crée un unique_lock avec defer_lock puis verrouille et déverrouille explicitement.",
            "Create a unique_lock with defer_lock and then explicitly lock and unlock it."),
        CppAdvancedTopic("std::scoped_lock", "std::scoped_lock",
            "scoped_lock peut verrouiller plusieurs mutex sans risque classique d'interblocage lié à leur ordre de verrouillage.",
            "scoped_lock can lock multiple mutexes without the common deadlock risk caused by inconsistent lock ordering.",
            "#include <mutex>\nint main() { std::mutex a, b; { std::scoped_lock lock(a, b); /* protected work */ } }",
            "Protège simultanément deux ressources avec scoped_lock.",
            "Protect two resources simultaneously using scoped_lock."),
        CppAdvancedTopic("std::condition_variable", "std::condition_variable",
            "condition_variable permet à un thread d'attendre qu'une condition soit satisfaite par un autre thread.",
            "condition_variable allows a thread to wait until a condition is satisfied by another thread.",
            "#include <condition_variable>\n#include <mutex>\n#include <thread>\nint main() { std::mutex m; std::condition_variable cv; bool ready = false; std::thread t([&] { std::lock_guard<std::mutex> l(m); ready = true; cv.notify_one(); }); { std::unique_lock<std::mutex> l(m); cv.wait(l, [&] { return ready; }); } t.join(); }",
            "Construis un petit scénario producteur-consommateur avec une condition de disponibilité.",
            "Build a small producer-consumer scenario with an availability condition."),
        CppAdvancedTopic("std::atomic", "std::atomic",
            "std::atomic fournit des opérations indivisibles sur une variable partagée et peut éviter un verrou explicite pour des opérations simples.",
            "std::atomic provides indivisible operations on a shared variable and can avoid an explicit lock for simple operations.",
            "#include <atomic>\n#include <thread>\nint main() { std::atomic<int> count{0}; std::thread a([&]{ ++count; }); std::thread b([&]{ ++count; }); a.join(); b.join(); return count.load() == 2 ? 0 : 1; }",
            "Remplace un compteur partagé non protégé par std::atomic<int>.",
            "Replace an unprotected shared counter with std::atomic<int>."),
        CppAdvancedTopic("Ordres mémoire atomiques", "Atomic memory ordering",
            "Les ordres mémoire définissent les garanties de visibilité et d'organisation des opérations entre threads. Le modèle par défaut est séquentiellement cohérent.",
            "Memory orders define visibility and ordering guarantees for operations between threads. The default model is sequential consistency.",
            "#include <atomic>\nint main() { std::atomic<int> value{0}; value.store(5, std::memory_order_relaxed); int x = value.load(std::memory_order_relaxed); return x; }",
            "Compare memory_order_relaxed et l'ordre par défaut dans un exercice documenté.",
            "Compare memory_order_relaxed with the default ordering in a documented exercise."),
        CppAdvancedTopic("std::future et std::promise", "std::future and std::promise",
            "promise permet de fournir un résultat à un future. Le thread consommateur peut récupérer ce résultat ultérieurement.",
            "promise provides a result to a future. A consumer thread can retrieve that result later.",
            "#include <future>\n#include <iostream>\nint main() { std::promise<int> p; auto f = p.get_future(); p.set_value(42); std::cout << f.get(); }",
            "Transmets le résultat d'un calcul à un autre contexte avec promise et future.",
            "Transfer a calculation result to another context using promise and future."),
        CppAdvancedTopic("std::async", "std::async",
            "std::async exécute une tâche et fournit un future pour récupérer son résultat. La politique d'exécution peut être précisée.",
            "std::async runs a task and provides a future to retrieve its result. Its execution policy can be specified.",
            "#include <future>\n#include <iostream>\nint main() { auto result = std::async(std::launch::async, [] { return 6 * 7; }); std::cout << result.get(); }",
            "Lance un calcul asynchrone et récupère son résultat avec get().",
            "Launch an asynchronous calculation and retrieve its result using get()."),
        CppAdvancedTopic("std::packaged_task", "std::packaged_task",
            "packaged_task associe une fonction à un future et permet de programmer son exécution séparément.",
            "packaged_task associates a function with a future and allows its execution to be scheduled separately.",
            "#include <future>\n#include <iostream>\nint main() { std::packaged_task<int()> task([] { return 21 * 2; }); auto f = task.get_future(); task(); std::cout << f.get(); }",
            "Emballe une fonction de calcul dans packaged_task puis récupère son résultat.",
            "Wrap a calculation function in packaged_task and retrieve its result."),
        CppAdvancedTopic("Thread-local storage", "Thread-local storage",
            "thread_local crée une variable distincte pour chaque thread. Les threads ne partagent donc pas la même instance de cette variable.",
            "thread_local creates a separate variable for each thread. Threads therefore do not share the same instance of that variable.",
            "#include <iostream>\n#include <thread>\nthread_local int counter = 0;\nvoid work() { ++counter; std::cout << counter; }\nint main() { std::thread a(work), b(work); a.join(); b.join(); }",
            "Crée une variable thread_local et observe sa valeur dans deux threads.",
            "Create a thread_local variable and observe its value in two threads."),
        CppAdvancedTopic("Interblocages", "Deadlocks",
            "Un interblocage survient lorsque plusieurs threads attendent indéfiniment des ressources détenues les uns par les autres.",
            "A deadlock occurs when multiple threads wait indefinitely for resources held by one another.",
            "#include <mutex>\nint main() { std::mutex a, b; std::scoped_lock lock(a, b); }",
            "Étudie un exemple d'interblocage à deux mutex puis corrige-le avec scoped_lock.",
            "Study a two-mutex deadlock example and fix it using scoped_lock."),
        CppAdvancedTopic("Race conditions", "Race conditions",
            "Une condition de concurrence apparaît lorsque le résultat dépend de l'ordre imprévisible d'accès concurrents à des données partagées.",
            "A race condition occurs when the result depends on the unpredictable order of concurrent accesses to shared data.",
            "#include <atomic>\n#include <thread>\nint main() { std::atomic<int> safe{0}; std::thread a([&]{ ++safe; }); std::thread b([&]{ ++safe; }); a.join(); b.join(); }",
            "Identifie une donnée partagée non protégée et propose une synchronisation adaptée.",
            "Identify an unprotected shared datum and propose suitable synchronization."),
        CppAdvancedTopic("Pool de threads", "Thread pool",
            "Un pool de threads réutilise un ensemble limité de threads pour exécuter des tâches, réduisant le coût de créations répétées.",
            "A thread pool reuses a limited set of threads to execute tasks, reducing repeated thread creation costs.",
            "#include <iostream>\n#include <thread>\n#include <vector>\nint main() { std::vector<std::jthread> workers; for (int i = 0; i < 3; ++i) workers.emplace_back([i] { std::cout << i; }); }",
            "Conçois le plan d'un pool avec une file de tâches et un nombre fixe de travailleurs.",
            "Design a pool using a task queue and a fixed number of workers."),
        CppAdvancedTopic("Parallélisme avec les algorithmes STL", "Parallel STL algorithms",
            "Certains algorithmes STL acceptent une politique d'exécution parallèle. Leur disponibilité dépend de l'implémentation et de la configuration.",
            "Some STL algorithms accept a parallel execution policy. Availability depends on the implementation and configuration.",
            "#include <algorithm>\n#include <execution>\n#include <vector>\nint main() { std::vector<int> values{3, 2, 1}; std::sort(std::execution::seq, values.begin(), values.end()); }",
            "Compare une exécution séquentielle et une politique parallèle sur un grand ensemble de données.",
            "Compare sequential execution and a parallel policy on a large data set."),
        CppAdvancedTopic("Entrées-sorties binaires", "Binary input and output",
            "Les flux binaires lisent et écrivent des octets. Le format doit être défini explicitement pour rester portable.",
            "Binary streams read and write bytes. The format must be explicitly defined to remain portable.",
            "#include <fstream>\n#include <cstdint>\nint main() { std::uint32_t value = 123; std::ofstream out(\"data.bin\", std::ios::binary); out.write(reinterpret_cast<const char*>(&value), sizeof(value)); }",
            "Écris un entier dans un fichier binaire et relis-le dans un second programme.",
            "Write an integer to a binary file and read it back in a second program."),
        CppAdvancedTopic("Lecture de fichiers ligne par ligne", "Reading files line by line",
            "std::getline lit un fichier texte ligne par ligne et facilite le traitement de journaux ou de données simples.",
            "std::getline reads a text file line by line and simplifies processing logs or simple data.",
            "#include <fstream>\n#include <string>\nint main() { std::ifstream file(\"data.txt\"); std::string line; while (std::getline(file, line)) { /* process line */ } }",
            "Lis un fichier de résultats et compte le nombre de lignes non vides.",
            "Read a results file and count the number of non-empty lines."),
        CppAdvancedTopic("Écriture atomique de fichiers", "Atomic file writing",
            "Pour limiter le risque de fichier partiellement écrit, un programme peut écrire dans un fichier temporaire puis le remplacer après validation.",
            "To reduce the risk of partially written files, a program can write to a temporary file and replace the destination after validation.",
            "#include <fstream>\nint main() { { std::ofstream temp(\"config.tmp\"); temp << \"version=1\\n\"; } /* validate, then rename using filesystem */ }",
            "Écris une configuration temporaire, vérifie son contenu puis remplace l'ancien fichier.",
            "Write a temporary configuration, verify its contents and then replace the old file."),
        CppAdvancedTopic("std::filesystem", "std::filesystem",
            "std::filesystem fournit des opérations portables sur les chemins, fichiers et répertoires.",
            "std::filesystem provides portable operations on paths, files and directories.",
            "#include <filesystem>\n#include <iostream>\nint main() { std::filesystem::path p = \"data/report.txt\"; std::cout << p.extension(); }",
            "Vérifie l'existence d'un dossier et crée-le s'il est absent.",
            "Check whether a directory exists and create it if it is missing."),
        CppAdvancedTopic("Gestion des chemins", "Path management",
            "std::filesystem::path assemble et manipule les chemins sans supposer un séparateur propre à un système.",
            "std::filesystem::path builds and manipulates paths without assuming a system-specific separator.",
            "#include <filesystem>\n#include <iostream>\nint main() { std::filesystem::path p = std::filesystem::path(\"data\") / \"users\" / \"list.txt\"; std::cout << p.string(); }",
            "Construis un chemin de sauvegarde en combinant plusieurs composants.",
            "Build a backup path by combining several components."),
        CppAdvancedTopic("Itération sur un répertoire", "Directory iteration",
            "directory_iterator permet de parcourir les entrées d'un répertoire et d'inspecter chaque fichier.",
            "directory_iterator traverses directory entries and allows each file to be inspected.",
            "#include <filesystem>\n#include <iostream>\nint main() { for (const auto& entry : std::filesystem::directory_iterator(\".\")) std::cout << entry.path() << '\\n'; }",
            "Liste les fichiers d'un dossier et filtre ceux qui ont l'extension .cpp.",
            "List files in a directory and filter those with the .cpp extension."),
        CppAdvancedTopic("Gestion des erreurs de fichiers", "File error handling",
            "Les opérations sur les fichiers peuvent échouer. Il faut vérifier l'état du flux et produire un message exploitable.",
            "File operations can fail. You should check stream state and produce a useful error message.",
            "#include <fstream>\n#include <iostream>\nint main() { std::ifstream file(\"missing.txt\"); if (!file) std::cerr << \"Cannot open file\\n\"; }",
            "Gère proprement l'absence d'un fichier de configuration.",
            "Handle a missing configuration file cleanly."),
        CppAdvancedTopic("Sérialisation de données", "Data serialization",
            "La sérialisation transforme un objet en représentation stockable ou transmissible. Le format doit définir les types et versions.",
            "Serialization transforms an object into a storable or transferable representation. The format must define types and versions.",
            "#include <iostream>\n#include <string>\nstruct User { int id; std::string name; };\nint main() { User u{1, \"Alex\"}; std::cout << u.id << ',' << u.name; }",
            "Définis un format texte simple pour sauvegarder puis restaurer un utilisateur.",
            "Define a simple text format to save and restore a user."),
        CppAdvancedTopic("Parsing de texte", "Text parsing",
            "Le parsing découpe et interprète une entrée selon une grammaire ou un format attendu. Il doit rejeter les données invalides.",
            "Parsing splits and interprets input according to an expected grammar or format. Invalid data must be rejected.",
            "#include <sstream>\n#include <iostream>\nint main() { std::istringstream input(\"42 3.5\"); int id; double score; if (input >> id >> score) std::cout << id + static_cast<int>(score); }",
            "Analyse une ligne contenant un identifiant et une note et gère les entrées incorrectes.",
            "Parse a line containing an identifier and grade and handle invalid input."),
        CppAdvancedTopic("std::regex", "std::regex",
            "std::regex permet de rechercher et valider des motifs textuels. Les expressions régulières complexes peuvent coûter cher en calcul.",
            "std::regex can search and validate text patterns. Complex regular expressions can be computationally expensive.",
            "#include <regex>\n#include <iostream>\nint main() { std::regex pattern(R\"(^[A-Z]{2}[0-9]{3}$)\"); std::cout << std::regex_match(\"AB123\", pattern); }",
            "Valide un identifiant composé de deux lettres majuscules et trois chiffres.",
            "Validate an identifier made of two uppercase letters and three digits."),
        CppAdvancedTopic("std::chrono", "std::chrono",
            "std::chrono fournit des types pour représenter les durées, les instants et les horloges de manière sûre.",
            "std::chrono provides types for representing durations, time points and clocks safely.",
            "#include <chrono>\n#include <iostream>\nint main() { auto start = std::chrono::steady_clock::now(); auto end = std::chrono::steady_clock::now(); auto elapsed = std::chrono::duration_cast<std::chrono::milliseconds>(end - start); std::cout << elapsed.count(); }",
            "Mesure la durée d'une opération avec steady_clock.",
            "Measure the duration of an operation using steady_clock."),
        CppAdvancedTopic("Mesure de performance", "Performance measurement",
            "Une mesure fiable doit isoler l'opération, répéter les essais et éviter de tirer des conclusions à partir d'une seule exécution.",
            "Reliable measurement isolates the operation, repeats trials and avoids conclusions based on a single run.",
            "#include <chrono>\n#include <iostream>\nint main() { auto a = std::chrono::steady_clock::now(); volatile int x = 0; for (int i = 0; i < 100000; ++i) x += i; auto b = std::chrono::steady_clock::now(); std::cout << std::chrono::duration<double>(b-a).count(); }",
            "Compare deux versions d'un calcul en répétant les mesures plusieurs fois.",
            "Compare two versions of a calculation by repeating measurements several times."),
        CppAdvancedTopic("Complexité algorithmique", "Algorithmic complexity",
            "La complexité décrit l'évolution du temps ou de la mémoire nécessaires selon la taille de l'entrée.",
            "Complexity describes how required time or memory grows with input size.",
            "#include <iostream>\nint linearSearch(const int* a, int n, int target) { for (int i = 0; i < n; ++i) if (a[i] == target) return i; return -1; }\nint main() { int a[]{2,4,6}; return linearSearch(a, 3, 4); }",
            "Compare la recherche linéaire et la recherche binaire sur une séquence triée.",
            "Compare linear search and binary search on a sorted sequence."),
        CppAdvancedTopic("Optimisation des copies", "Copy optimization",
            "Éviter les copies inutiles peut améliorer les performances. Il faut toutefois mesurer avant de complexifier le code.",
            "Avoiding unnecessary copies can improve performance. However, measure before making code more complex.",
            "#include <string>\n#include <utility>\nstd::string makeName() { return \"LENGE\"; }\nint main() { std::string name = makeName(); }",
            "Compare un passage de chaîne par valeur, référence constante et déplacement.",
            "Compare passing a string by value, constant reference and move."),
        CppAdvancedTopic("Réservation de capacité", "Capacity reservation",
            "reserve demande à un conteneur dynamique de prévoir une capacité afin de réduire les réallocations successives.",
            "reserve asks a dynamic container to prepare capacity to reduce repeated reallocations.",
            "#include <vector>\nint main() { std::vector<int> values; values.reserve(1000); for (int i = 0; i < 1000; ++i) values.push_back(i); }",
            "Mesure les réallocations d'un vector avec et sans reserve.",
            "Measure vector reallocations with and without reserve."),
        CppAdvancedTopic("Localité mémoire", "Memory locality",
            "Les données contiguës peuvent améliorer l'utilisation du cache processeur. Le choix du conteneur influence les performances réelles.",
            "Contiguous data can improve CPU cache usage. Container choice affects real-world performance.",
            "#include <vector>\n#include <numeric>\nint main() { std::vector<int> values(1000, 1); long total = std::accumulate(values.begin(), values.end(), 0L); return static_cast<int>(total); }",
            "Compare le parcours d'un vector et d'une structure chaînée sur un grand nombre d'éléments.",
            "Compare traversing a vector and a linked structure over many elements."),
        CppAdvancedTopic("Profilage d'application", "Application profiling",
            "Le profilage identifie les fonctions qui consomment le plus de temps ou de mémoire afin de guider l'optimisation.",
            "Profiling identifies functions that consume the most time or memory to guide optimization.",
            "// Compile with debug symbols and use a profiler such as perf or a platform profiler.\nint compute(int n) { int total = 0; for (int i = 0; i < n; ++i) total += i; return total; }\nint main() { return compute(100000); }",
            "Prépare un programme avec plusieurs fonctions et identifie la fonction la plus coûteuse avec un profileur.",
            "Prepare a program with several functions and identify the most expensive one using a profiler."),
        CppAdvancedTopic("Assertions", "Assertions",
            "assert vérifie une hypothèse pendant le développement. Elle peut être désactivée avec NDEBUG et ne remplace pas la validation des entrées.",
            "assert checks an assumption during development. It can be disabled with NDEBUG and does not replace input validation.",
            "#include <cassert>\nint main() { int value = 10; assert(value > 0); }",
            "Ajoute des assertions pour vérifier les invariants d'une fonction de calcul.",
            "Add assertions to verify the invariants of a calculation function."),
        CppAdvancedTopic("Tests unitaires", "Unit testing",
            "Un test unitaire vérifie une petite unité de comportement de manière reproductible et indépendante.",
            "A unit test verifies a small unit of behavior in a repeatable and independent way.",
            "#include <cassert>\nint add(int a, int b) { return a + b; }\nint main() { assert(add(2, 3) == 5); assert(add(-1, 1) == 0); }",
            "Écris plusieurs tests pour une fonction qui calcule une remise.",
            "Write several tests for a function that calculates a discount."),
        CppAdvancedTopic("Tests basés sur les propriétés", "Property-based testing",
            "Les tests basés sur les propriétés vérifient des règles générales sur de nombreuses entrées plutôt que quelques exemples fixes.",
            "Property-based tests verify general rules over many inputs rather than only a few fixed examples.",
            "#include <cassert>\nint twice(int x) { return x * 2; }\nint main() { for (int x = -100; x <= 100; ++x) assert(twice(x) % 2 == 0); }",
            "Définis une propriété mathématique et teste-la sur une plage de valeurs.",
            "Define a mathematical property and test it over a range of values."),
        CppAdvancedTopic("Tests d'intégration", "Integration testing",
            "Un test d'intégration vérifie que plusieurs composants collaborent correctement, au-delà du comportement isolé de chaque unité.",
            "An integration test verifies that multiple components work together correctly beyond each unit's isolated behavior.",
            "#include <cassert>\nstruct Tax { double apply(double x) const { return x * 0.16; } };\nstruct Invoice { Tax tax; double total(double x) const { return x + tax.apply(x); } };\nint main() { Invoice i; assert(i.total(100) == 116); }",
            "Teste ensemble deux composants qui calculent le montant total d'une commande.",
            "Test two components together when calculating an order total."),
        CppAdvancedTopic("Débogage avec symboles", "Debug symbols",
            "Les symboles de débogage relient le programme compilé aux noms et lignes du code source pour faciliter l'analyse des erreurs.",
            "Debug symbols connect the compiled program to source names and lines to make error analysis easier.",
            "// Example build command:\n// g++ -g -O0 main.cpp -o app\nint main() { int value = 10; return value; }",
            "Compile un programme avec les symboles de débogage et examine une variable dans un débogueur.",
            "Compile a program with debug symbols and inspect a variable in a debugger."),
        CppAdvancedTopic("Sanitizers", "Sanitizers",
            "Les sanitizers détectent certaines erreurs à l'exécution, comme des accès mémoire invalides ou des comportements indéfinis.",
            "Sanitizers detect certain runtime errors, such as invalid memory accesses or undefined behavior.",
            "// Example build command:\n// g++ -fsanitize=address,undefined -g main.cpp -o app\nint main() { int values[2]{}; return values[0]; }",
            "Compile un petit programme avec AddressSanitizer et UndefinedBehaviorSanitizer.",
            "Compile a small program with AddressSanitizer and UndefinedBehaviorSanitizer."),
        CppAdvancedTopic("Gestion des avertissements", "Compiler warnings",
            "Les avertissements signalent des constructions suspectes. Des options strictes aident à repérer les problèmes tôt.",
            "Warnings report suspicious constructs. Strict options help identify problems early.",
            "// Example build command:\n// g++ -Wall -Wextra -Wpedantic main.cpp -o app\nint main() { int value = 0; return value; }",
            "Compile un fichier avec -Wall -Wextra -Wpedantic et corrige les avertissements.",
            "Compile a file with -Wall -Wextra -Wpedantic and fix the warnings."),
        CppAdvancedTopic("CMake avancé", "Advanced CMake",
            "CMake décrit la configuration et les dépendances d'un projet indépendamment du générateur de build utilisé.",
            "CMake describes project configuration and dependencies independently of the build generator used.",
            "cmake_minimum_required(VERSION 3.20)\nproject(LengeApp LANGUAGES CXX)\nadd_executable(app main.cpp)\ntarget_compile_features(app PRIVATE cxx_std_20)",
            "Crée un projet CMake qui compile plusieurs fichiers source en C++20.",
            "Create a CMake project that compiles several source files using C++20."),
        CppAdvancedTopic("Bibliothèques statiques et dynamiques", "Static and shared libraries",
            "Une bibliothèque statique est intégrée lors de l'édition de liens. Une bibliothèque partagée est chargée séparément à l'exécution.",
            "A static library is incorporated during linking. A shared library is loaded separately at runtime.",
            "// Example static library build:\n// g++ -c math.cpp -o math.o\n// ar rcs libmath.a math.o\nint main() { return 0; }",
            "Sépare une fonction mathématique dans une bibliothèque puis lie-la à un programme.",
            "Separate a math function into a library and link it to a program."),
        CppAdvancedTopic("Gestion des dépendances", "Dependency management",
            "Les dépendances doivent être déclarées et versionnées afin de rendre les builds reproductibles et de limiter les conflits.",
            "Dependencies should be declared and versioned to make builds reproducible and limit conflicts.",
            "// CMake example:\n// find_package(Threads REQUIRED)\n// target_link_libraries(app PRIVATE Threads::Threads)\nint main() { return 0; }",
            "Déclare une dépendance système dans CMake et documente sa version requise.",
            "Declare a system dependency in CMake and document its required version."),
        CppAdvancedTopic("Compilation séparée", "Separate compilation",
            "La compilation séparée transforme chaque fichier source en unité objet avant l'édition de liens finale.",
            "Separate compilation turns each source file into an object unit before final linking.",
            "// g++ -c main.cpp -o main.o\n// g++ -c math.cpp -o math.o\n// g++ main.o math.o -o app\nint main() { return 0; }",
            "Compile deux fichiers séparément puis lie les fichiers objets.",
            "Compile two files separately and then link the object files."),
        CppAdvancedTopic("ODR et définitions multiples", "ODR and multiple definitions",
            "La One Definition Rule encadre le nombre et la cohérence des définitions d'entités dans un programme C++.",
            "The One Definition Rule governs the number and consistency of entity definitions in a C++ program.",
            "// Header:\n#pragma once\ninline int appVersion() { return 1; }\nint main() { return appVersion(); }",
            "Corrige une erreur de définitions multiples en séparant déclaration et définition.",
            "Fix a multiple-definition error by separating declaration and definition."),
        CppAdvancedTopic("Fonctions inline", "Inline functions",
            "inline autorise certaines définitions dans plusieurs unités de compilation selon les règles ODR. Le compilateur reste libre de décider de l'inlining machine.",
            "inline permits certain definitions across translation units under ODR rules. The compiler remains free to decide machine-code inlining.",
            "#pragma once\ninline int increment(int x) { return x + 1; }\nint main() { return increment(4); }",
            "Place une petite fonction inline dans un fichier d'en-tête partagé.",
            "Place a small inline function in a shared header file."),
        CppAdvancedTopic("Templates et fichiers d'en-tête", "Templates and header files",
            "Les définitions de templates doivent généralement être visibles au point d'instanciation, souvent en étant placées dans les en-têtes.",
            "Template definitions generally need to be visible at the point of instantiation, often by placing them in headers.",
            "// math.hpp\n#pragma once\ntemplate<typename T> T twice(T x) { return x + x; }\nint main() { return twice(3); }",
            "Organise un template dans un en-tête et utilise-le depuis un fichier source.",
            "Organize a template in a header and use it from a source file."),
        CppAdvancedTopic("Types énumérés enum class", "Scoped enumerations",
            "enum class fournit des énumérations fortement typées et évite de polluer l'espace de noms avec des valeurs non qualifiées.",
            "enum class provides strongly typed enumerations and avoids polluting the namespace with unqualified values.",
            "#include <iostream>\nenum class Status { Ready, Running, Failed };\nint main() { Status s = Status::Ready; if (s == Status::Ready) std::cout << \"Ready\"; }",
            "Modélise les états d'une commande avec enum class et un switch.",
            "Model order states using enum class and a switch statement."),
        CppAdvancedTopic("std::bitset", "std::bitset",
            "std::bitset représente un nombre fixe de bits et fournit des opérations pratiques de test, modification et combinaison.",
            "std::bitset represents a fixed number of bits and provides convenient test, modification and combination operations.",
            "#include <bitset>\n#include <iostream>\nint main() { std::bitset<8> flags(5); flags.set(1); std::cout << flags; }",
            "Utilise un bitset pour représenter plusieurs options activées ou désactivées.",
            "Use a bitset to represent several enabled or disabled options."),
        CppAdvancedTopic("Opérations bit à bit", "Bitwise operations",
            "Les opérations bit à bit manipulent directement les bits d'entiers et sont utiles pour les masques et protocoles.",
            "Bitwise operations directly manipulate integer bits and are useful for masks and protocols.",
            "#include <iostream>\nint main() { unsigned flags = 0b0101; flags |= 0b0010; bool enabled = (flags & 0b0010) != 0; std::cout << enabled; }",
            "Crée un masque de permissions avec les opérateurs OR, AND et NOT.",
            "Create a permission mask using OR, AND and NOT operators."),
        CppAdvancedTopic("Alignement mémoire", "Memory alignment",
            "L'alignement impose certaines contraintes sur les adresses mémoire afin de permettre des accès efficaces et conformes à l'architecture.",
            "Alignment imposes constraints on memory addresses to enable efficient and architecture-compliant access.",
            "#include <iostream>\n#include <cstddef>\nstruct alignas(16) Data { double value; };\nint main() { std::cout << alignof(Data); }",
            "Observe alignof sur plusieurs types et crée un type avec alignas.",
            "Inspect alignof for several types and create a type using alignas."),
        CppAdvancedTopic("std::byte", "std::byte",
            "std::byte représente une unité de stockage sans lui attribuer directement une sémantique numérique.",
            "std::byte represents a unit of storage without directly assigning it numeric semantics.",
            "#include <cstddef>\nint main() { std::byte flags{0x01}; flags |= std::byte{0x02}; }",
            "Utilise std::byte pour construire et combiner un petit champ de bits.",
            "Use std::byte to build and combine a small bit field."),
        CppAdvancedTopic("Pointeurs de fonctions", "Function pointers",
            "Un pointeur de fonction stocke l'adresse d'une fonction ayant une signature compatible et permet de choisir un comportement à l'exécution.",
            "A function pointer stores the address of a function with a compatible signature and allows runtime behavior selection.",
            "#include <iostream>\nint add(int a, int b) { return a + b; }\nint main() { int (*operation)(int,int) = add; std::cout << operation(2,3); }",
            "Passe un pointeur de fonction à une fonction qui applique une opération mathématique.",
            "Pass a function pointer to a function that applies a mathematical operation."),
        CppAdvancedTopic("Pointeurs vers méthodes membres", "Pointers to member functions",
            "Un pointeur vers méthode membre désigne une méthode d'une classe et nécessite un objet pour être invoqué.",
            "A pointer to a member function refers to a class method and requires an object to invoke it.",
            "#include <iostream>\nstruct Device { void start() { std::cout << \"Start\"; } };\nint main() { Device d; auto method = &Device::start; (d.*method)(); }",
            "Stocke un pointeur vers une méthode et appelle-la sur une instance.",
            "Store a pointer to a method and invoke it on an instance."),
        CppAdvancedTopic("std::invoke", "std::invoke",
            "std::invoke fournit une syntaxe uniforme pour appeler fonctions, objets appelables et pointeurs vers méthodes membres.",
            "std::invoke provides a uniform syntax for calling functions, callable objects and pointers to member functions.",
            "#include <functional>\n#include <iostream>\nstruct User { void greet() const { std::cout << \"Hello\"; } };\nint main() { User u; std::invoke(&User::greet, u); }",
            "Appelle une fonction membre et une lambda avec std::invoke.",
            "Call a member function and a lambda using std::invoke."),
        CppAdvancedTopic("std::tuple", "std::tuple",
            "std::tuple regroupe plusieurs valeurs éventuellement de types différents dans un seul objet.",
            "std::tuple groups several values, potentially of different types, into one object.",
            "#include <tuple>\n#include <iostream>\nint main() { auto user = std::make_tuple(1, std::string(\"Alex\"), 20); std::cout << std::get<1>(user); }",
            "Retourne plusieurs informations d'une fonction sous forme de tuple.",
            "Return several pieces of information from a function using a tuple."),
        CppAdvancedTopic("Structured bindings", "Structured bindings",
            "Les structured bindings décomposent un tableau, une paire, un tuple ou certains objets en variables nommées.",
            "Structured bindings decompose an array, pair, tuple or certain objects into named variables.",
            "#include <iostream>\n#include <utility>\nint main() { auto [id, score] = std::pair{7, 95}; std::cout << id << score; }",
            "Décompose un tuple contenant un identifiant, un nom et une note.",
            "Decompose a tuple containing an identifier, a name and a grade."),
        CppAdvancedTopic("std::tie", "std::tie",
            "std::tie crée un tuple de références, utile pour décomposer des valeurs ou comparer plusieurs membres.",
            "std::tie creates a tuple of references, useful for unpacking values or comparing several members.",
            "#include <tuple>\n#include <string>\nint main() { int id; std::string name; std::tie(id, name) = std::make_tuple(1, std::string(\"Alex\")); }",
            "Utilise std::tie pour récupérer les résultats d'une fonction qui retourne un tuple.",
            "Use std::tie to retrieve the results of a function returning a tuple."),
        CppAdvancedTopic("std::variant et std::visit avancés", "Advanced variant visitation",
            "std::visit peut traiter plusieurs types alternatifs avec une lambda générique ou un ensemble de visiteurs spécialisés.",
            "std::visit can handle multiple alternative types using a generic lambda or a set of specialized visitors.",
            "#include <variant>\n#include <iostream>\n#include <string>\nint main() { std::variant<int, std::string> v = 12; std::visit([](const auto& x) { std::cout << x; }, v); }",
            "Traite trois types alternatifs avec une fonction visiteuse adaptée.",
            "Handle three alternative types using an appropriate visitor function."),
        CppAdvancedTopic("std::expected", "std::expected",
            "std::expected, disponible en C++23, représente un résultat réussi ou une erreur typée sans lancer nécessairement une exception.",
            "std::expected, available in C++23, represents either a successful result or a typed error without necessarily throwing an exception.",
            "#include <expected>\n#include <string>\nstd::expected<int, std::string> parse(bool ok) { if (ok) return 42; return std::unexpected(\"invalid\"); }\nint main() { auto r = parse(true); return r ? *r : 0; }",
            "Crée une fonction de validation qui retourne expected avec une erreur explicite.",
            "Create a validation function that returns expected with an explicit error."),
        CppAdvancedTopic("std::generator et ranges", "Generators and ranges",
            "Les générateurs exposent des séquences produites progressivement. Leur intégration aux ranges dépend des fonctionnalités disponibles dans la version C++ utilisée.",
            "Generators expose sequences produced progressively. Their integration with ranges depends on features available in the C++ version used.",
            "// C++23 library support varies by compiler.\n// A generator can yield values lazily instead of storing the whole sequence.\nint main() { return 0; }",
            "Compare une séquence stockée dans un vector et une séquence produite à la demande.",
            "Compare a sequence stored in a vector with one produced on demand."),
        CppAdvancedTopic("Vues lazy des ranges", "Lazy range views",
            "Les vues de ranges calculent souvent les éléments à la demande sans construire immédiatement un nouveau conteneur.",
            "Range views often compute elements on demand without immediately building a new container.",
            "#include <ranges>\n#include <vector>\nint main() { std::vector<int> v{1,2,3,4}; auto view = v | std::views::filter([](int x){ return x > 2; }); for (int x : view) (void)x; }",
            "Combine filter et transform pour produire une vue de valeurs calculées.",
            "Combine filter and transform to produce a view of calculated values."),
        CppAdvancedTopic("Adaptateurs de ranges", "Range adaptors",
            "Les adaptateurs transforment une vue en une autre vue. Leur composition permet de décrire un pipeline lisible.",
            "Range adaptors transform one view into another. Their composition describes a readable pipeline.",
            "#include <ranges>\n#include <vector>\nint main() { std::vector<int> v{1,2,3,4,5}; auto result = v | std::views::drop(1) | std::views::take(3); for (int x : result) (void)x; }",
            "Crée un pipeline qui ignore le premier élément puis conserve les trois suivants.",
            "Create a pipeline that skips the first element and keeps the next three."),
        CppAdvancedTopic("Allocateurs personnalisés", "Custom allocators",
            "Un allocateur contrôle la stratégie de réservation et de libération de mémoire utilisée par certains conteneurs standard.",
            "An allocator controls the memory allocation and deallocation strategy used by some standard containers.",
            "#include <memory>\n#include <vector>\nint main() { std::allocator<int> alloc; int* p = alloc.allocate(2); std::allocator_traits<decltype(alloc)>::construct(alloc, p, 7); std::allocator_traits<decltype(alloc)>::destroy(alloc, p); alloc.deallocate(p, 2); }",
            "Étudie le cycle allocation, construction, destruction et libération d'un objet.",
            "Study the allocation, construction, destruction and deallocation lifecycle of an object."),
        CppAdvancedTopic("PMR et mémoire polymorphe", "PMR polymorphic memory",
            "La bibliothèque pmr permet de choisir une ressource mémoire à l'exécution pour plusieurs conteneurs compatibles.",
            "The pmr library allows a memory resource to be selected at runtime for several compatible containers.",
            "#include <memory_resource>\n#include <vector>\nint main() { std::byte buffer[1024]; std::pmr::monotonic_buffer_resource pool(buffer, sizeof buffer); std::pmr::vector<int> values(&pool); values.push_back(1); }",
            "Crée un vector PMR utilisant une ressource mémoire locale.",
            "Create a PMR vector using a local memory resource."),
        CppAdvancedTopic("Placement new", "Placement new",
            "Placement new construit un objet à une adresse déjà réservée. La destruction doit être gérée explicitement et l'usage demande de la prudence.",
            "Placement new constructs an object at an already allocated address. Destruction must be handled explicitly and use requires care.",
            "#include <new>\n#include <iostream>\nstruct Item { int value; };\nint main() { alignas(Item) unsigned char storage[sizeof(Item)]; Item* p = new (storage) Item{7}; std::cout << p->value; p->~Item(); }",
            "Construis puis détruis un objet dans un espace mémoire correctement aligné.",
            "Construct and then destroy an object in correctly aligned storage."),
        CppAdvancedTopic("Durée de vie des objets", "Object lifetime",
            "La durée de vie d'un objet détermine quand son stockage et ses ressources sont valides. Les références pendantes sont une source fréquente de bugs.",
            "An object's lifetime determines when its storage and resources are valid. Dangling references are a common source of bugs.",
            "#include <string>\nconst std::string& safeReference(const std::string& value) { return value; }\nint main() { std::string name = \"Alex\"; const auto& ref = safeReference(name); return ref.size(); }",
            "Repère une référence pendante dans un exemple et corrige sa durée de vie.",
            "Identify a dangling reference in an example and fix its lifetime."),
        CppAdvancedTopic("Undefined behavior", "Undefined behavior",
            "Un comportement indéfini signifie que le standard C++ n'impose aucun résultat. Le programme peut sembler fonctionner puis échouer ailleurs.",
            "Undefined behavior means the C++ standard imposes no result. A program may appear to work and then fail elsewhere.",
            "#include <iostream>\nint main() { int value = 10; int* p = &value; std::cout << *p; }",
            "Identifie plusieurs comportements indéfinis possibles et explique comment les éviter.",
            "Identify several possible cases of undefined behavior and explain how to avoid them."),
        CppAdvancedTopic("Sécurité des entiers", "Integer safety",
            "Les dépassements d'entiers signés entraînent un comportement indéfini. Les limites doivent être vérifiées avant les opérations.",
            "Signed integer overflow causes undefined behavior. Limits should be checked before operations.",
            "#include <limits>\n#include <stdexcept>\nint safeAdd(int a, int b) { if (b > 0 && a > std::numeric_limits<int>::max() - b) throw std::overflow_error(\"overflow\"); return a + b; }\nint main() { return safeAdd(2, 3); }",
            "Écris une addition sécurisée qui détecte un dépassement positif ou négatif.",
            "Write a safe addition that detects positive or negative overflow."),
        CppAdvancedTopic("Sécurité des conversions", "Conversion safety",
            "Les conversions numériques peuvent perdre de la précision ou changer le signe. Les conversions explicites rendent l'intention visible.",
            "Numeric conversions can lose precision or change sign. Explicit conversions make intent visible.",
            "#include <iostream>\nint main() { double price = 19.95; int roundedDown = static_cast<int>(price); std::cout << roundedDown; }",
            "Analyse les conversions entre int, unsigned et double dans plusieurs cas limites.",
            "Analyze conversions between int, unsigned and double in several edge cases."),
        CppAdvancedTopic("Validation des entrées", "Input validation",
            "Toute donnée externe doit être considérée comme non fiable et validée avant d'être utilisée dans la logique métier.",
            "All external data should be treated as untrusted and validated before being used in business logic.",
            "#include <iostream>\n#include <limits>\nint main() { int age; if (!(std::cin >> age) || age < 0 || age > 120) return 1; }",
            "Valide un âge, un prix et un identifiant avant de les accepter.",
            "Validate an age, a price and an identifier before accepting them."),
        CppAdvancedTopic("Gestion des erreurs sans exceptions", "Error handling without exceptions",
            "Certaines interfaces utilisent des codes de retour ou des types résultat pour rendre les erreurs explicites.",
            "Some interfaces use return codes or result types to make errors explicit.",
            "#include <optional>\nstd::optional<int> divide(int a, int b) { if (b == 0) return std::nullopt; return a / b; }\nint main() { auto r = divide(10, 2); return r.value_or(0); }",
            "Réécris une opération risquée pour retourner optional au lieu de lancer une exception.",
            "Rewrite a risky operation to return optional instead of throwing an exception."),
        CppAdvancedTopic("Journalisation structurée", "Structured logging",
            "Une journalisation structurée enregistre des champs cohérents comme le niveau, l'heure, le composant et le message.",
            "Structured logging records consistent fields such as level, time, component and message.",
            "#include <iostream>\n#include <string>\nvoid log(const std::string& level, const std::string& message) { std::cout << \"level=\" << level << \" message=\" << message << '\\n'; }\nint main() { log(\"INFO\", \"Started\"); }",
            "Crée une fonction de journalisation avec niveau, composant et message.",
            "Create a logging function with level, component and message."),
        CppAdvancedTopic("Configuration d'application", "Application configuration",
            "Une configuration sépare les paramètres modifiables du code métier et permet d'adapter l'application à plusieurs environnements.",
            "Configuration separates changeable settings from business code and allows an application to adapt to multiple environments.",
            "#include <string>\nstruct Settings { std::string host = \"localhost\"; int port = 8080; };\nint main() { Settings config; return config.port; }",
            "Conçois une structure Settings et valide ses valeurs avant le démarrage.",
            "Design a Settings structure and validate its values before startup."),
        CppAdvancedTopic("Architecture en couches", "Layered architecture",
            "Une architecture en couches sépare présentation, logique métier et accès aux données afin de clarifier les responsabilités.",
            "Layered architecture separates presentation, business logic and data access to clarify responsibilities.",
            "struct Repository { int load() const { return 10; } };\nstruct Service { const Repository& repo; int calculate() const { return repo.load() * 2; } };\nint main() { Repository r; Service s{r}; return s.calculate(); }",
            "Sépare un mini système de gestion en trois couches indépendantes.",
            "Separate a small management system into three independent layers."),
        CppAdvancedTopic("Injection de dépendances", "Dependency injection",
            "L'injection de dépendances fournit à un objet les services dont il a besoin depuis l'extérieur, ce qui facilite les tests et le remplacement.",
            "Dependency injection supplies an object with required services from outside, making testing and replacement easier.",
            "#include <iostream>\nstruct Clock { virtual int now() const = 0; virtual ~Clock() = default; };\nstruct FakeClock : Clock { int now() const override { return 123; } };\nint main() { FakeClock clock; std::cout << clock.now(); }",
            "Injecte une horloge simulée dans un service pour rendre ses tests déterministes.",
            "Inject a fake clock into a service to make its tests deterministic."),
        CppAdvancedTopic("API stable et ABI", "Stable API and ABI",
            "Une API décrit l'interface source. L'ABI décrit les conventions binaires entre composants compilés et peut être affectée par les changements de classes.",
            "An API describes the source interface. An ABI describes binary conventions between compiled components and can be affected by class changes.",
            "// Public API example\nclass Library { public: int version() const; };\nint main() { return 0; }",
            "Identifie les changements qui peuvent casser une API ou une ABI publique.",
            "Identify changes that can break a public API or ABI."),
        CppAdvancedTopic("Versionnement sémantique", "Semantic versioning",
            "Le versionnement sémantique distingue changements incompatibles, ajouts compatibles et corrections de bugs.",
            "Semantic versioning distinguishes breaking changes, compatible additions and bug fixes.",
            "#include <iostream>\nstruct Version { int major, minor, patch; };\nint main() { Version v{2, 1, 0}; std::cout << v.major << '.' << v.minor << '.' << v.patch; }",
            "Définis une politique de versionnement pour une bibliothèque C++.",
            "Define a versioning policy for a C++ library."),
        CppAdvancedTopic("Documentation Doxygen", "Doxygen documentation",
            "Doxygen extrait la documentation depuis des commentaires structurés et génère des pages de référence pour les développeurs.",
            "Doxygen extracts documentation from structured comments and generates reference pages for developers.",
            "/** Adds two numbers.\n * @param a first value\n * @param b second value\n * @return their sum\n */\nint add(int a, int b) { return a + b; }\nint main() { return add(2, 3); }",
            "Documente une classe publique avec description, paramètres et valeurs de retour.",
            "Document a public class with description, parameters and return values."),
        CppAdvancedTopic("Projet final : moteur de tâches", "Final project: task engine",
            "Un moteur de tâches combine modèles, conteneurs, algorithmes, exceptions et gestion claire des responsabilités.",
            "A task engine combines models, containers, algorithms, exceptions and clear responsibility management.",
            "#include <iostream>\n#include <vector>\n#include <string>\nstruct Task { int id; std::string title; bool done = false; };\nint main() { std::vector<Task> tasks{{1,\"Learn C++\",false}}; for (const auto& t : tasks) std::cout << t.id << ':' << t.title; }",
            "Construis un gestionnaire de tâches avec ajout, recherche, achèvement, suppression et sauvegarde.",
            "Build a task manager with adding, searching, completing, deleting and saving tasks."),
        CppAdvancedTopic("Projet final : gestionnaire de stock", "Final project: inventory manager",
            "Un gestionnaire de stock mobilise les classes, les collections, la validation, la persistance et les tests.",
            "An inventory manager uses classes, collections, validation, persistence and testing.",
            "#include <map>\n#include <string>\nstruct Product { int quantity; double price; };\nint main() { std::map<std::string, Product> stock; stock[\"Keyboard\"] = {5, 20.0}; }",
            "Crée une application de stock avec entrées, sorties, recherche et rapport de valeur totale.",
            "Create an inventory app with stock in, stock out, search and total value reporting."),
        CppAdvancedTopic("Projet final : système bancaire", "Final project: banking system",
            "Un système bancaire pédagogique doit protéger les invariants, tracer les opérations et tester les cas d'erreur.",
            "An educational banking system must protect invariants, record operations and test error cases.",
            "#include <stdexcept>\nclass Account { double balance = 0; public: void deposit(double x) { if (x <= 0) throw std::invalid_argument(\"amount\"); balance += x; } double get() const { return balance; } };\nint main() { Account a; a.deposit(100); }",
            "Construis un système de comptes avec dépôts, retraits, transferts et historique.",
            "Build an account system with deposits, withdrawals, transfers and history."),
        CppAdvancedTopic("Projet final : analyseur de fichiers", "Final project: file analyzer",
            "Un analyseur de fichiers combine parcours de répertoires, lecture de flux, parsing, statistiques et gestion d'erreurs.",
            "A file analyzer combines directory traversal, stream reading, parsing, statistics and error handling.",
            "#include <filesystem>\n#include <iostream>\nint main() { for (const auto& e : std::filesystem::directory_iterator(\".\")) if (e.is_regular_file()) std::cout << e.path() << '\\n'; }",
            "Crée un outil qui analyse les fichiers d'un dossier et produit un rapport.",
            "Create a tool that analyzes files in a directory and produces a report."),
        CppAdvancedTopic("Projet final : application multithread", "Final project: multithreaded application",
            "Une application multithread exige une répartition de tâches claire, une synchronisation correcte et une gestion propre de l'arrêt.",
            "A multithreaded application requires clear task distribution, correct synchronization and clean shutdown handling.",
            "#include <atomic>\n#include <thread>\nint main() { std::atomic<int> total{0}; std::jthread a([&]{ total.fetch_add(10); }); std::jthread b([&]{ total.fetch_add(20); }); }",
            "Conçois un programme qui répartit des calculs sur plusieurs travailleurs et rassemble les résultats.",
            "Design a program that distributes calculations across workers and gathers the results.")
    );

    val allTopics = (topics + extraTopics).take(150)

    return allTopics.mapIndexed { index, topic ->
        cppAdvancedLesson(
            id = "cpp-a-${(index + 1).toString().padStart(3, '0')}",
            topic = topic
        )
    }
}
