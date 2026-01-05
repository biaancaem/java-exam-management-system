# Tema 2 POO – Platforma de examinare

## Colectii utilizate si motivatia alegerii

### Colectii din clasa `Platform` folosite pentru gestionarea examenelor si studentilor

#### `Map<String, Exam> examene = new HashMap<>();`

Aceasta colectie este utilizata pentru a stoca toate examenele disponibile pe platforma, fiecare examen fiind identificat prin numele sau. Cheia este un String ce reprezinta numele examenului, iar valoarea este obiectul de tip Exam asociat.
Aceasta colectie este folosita in cadrul urmatoarelor comenzi ale platformei: create_exam, add_question, print_exam, list_questions_history, submit_exam și generate_report.
În toate aceste situații este necesară regăsirea rapidă a unui examen pe baza numelui său, fără a parcurge întreaga colecție.
Am ales aceasta colectie, un HashMap, pentru ca am avut nevoie de o structura care sa ofere acces rapid la examene pe baza cheii (numele examenului),
iar aceasta ofera o complexitate de O(1) pentru operațiile de căutare și inserare, ceea ce este esențial pentru performanța platformei, mai ales când numărul de examene poate fi mare.

#### `Map<String, Student> studenti = new HashMap<>();`

Aceasta colectie este utilizata pentru a gestiona studentii inregistrati pe platforma. Fiecare student este identificat prin numele sau, care reprezinta cheia din map, iar valoarea asociata este obiectul de tip Student ce contine toate informatiile despre acesta.
Colectia este folosita in cadrul urmatoarelor comenzi: register_student, submit_exam si show_student_score. Este utila pentru a verifica daca un student este inregistrat, pentru a actualiza notele acestuia sau pentru a afisa informatii despre el fara a parcurge intreaga lista de studenti.
Am ales aceasta colectie, un HashMap, deoarece ofera o modalitate eficienta de a accesa si gestiona datele studentilor pe baza numelui lor, fara a fi nevoie de cautari liniare.

### Colectii din clasa `Exam` folosite pentru gestionarea intrebarilor

Pentru ca aceleasi intrebari trebuie afisate in **doua ordini diferite**, in clasa `Exam` sunt folosite **doua TreeSet-uri distincte**.
In clasa `Exam` am folosit doua TreeSet-uri pentru a stoca intrebarile, fiecare avand un comparator diferit pentru a permite afisarea in ordini diferite, conform cerintelor.
Am creat doua clase Comparator separate pentru a defini regulile de ordonare specifice fiecarei situatii de afisare. 
Clasa `AfisareIntrebari` este utilizata pentru a ordona intrebarile in functie de data adaugarii si autor, in timp ce clasa `VizualizareExamen` ordoneaza intrebarile dupa dificultate si textul intrebarii.

#### `Set<Question> afisareIntrebari = new TreeSet<>(new AfisareIntrebari());`

Aceasta colectie este utilizata pentru stocarea intrebarilor unui examen in vederea afisarii istoricului acestora, fiind folosita in cadrul comenzii list_questions_history. Colecția conține obiecte de tip Question și este implementată ca un TreeSet, ceea ce înseamnă că elementele sunt păstrate permanent într-o ordine determinată de un comparator.
Ordinea este stabilita prin intermediul clasei `AfisareIntrebari` care implementeaza interfata `comparator<Question>` si care compara intrebările dupa data adaugarii, iar daca acesta este egala, compararea se face dupa autor, asigurând astfel afișarea cronologică a intrebarilor.
Am ales sa folosesc un TreeSet pentru ca acesta ofera o modalitate eficienta de a mentine intrebarile ordonate in mod automat, fara a fi nevoie de sortari suplimentare la fiecare afisare deoarece sortarea este realizata in momentul inserarii unei intrebari noi.
Complexitatea temporala pentru adaugarea unei intrebari in aceasta colectie este O(log n), iar afisarea tuturor intrebarilor se realizeaza in mod eficient printr-o  parcurgere, cu complexitatea O(n).

#### `Set<Question> vizualizareExamen = new TreeSet<>(new VizualizareExamen());`

Această colecție este utilizată pentru afișarea intrebarilor dintr-un examenu în cadrul comenzii print_exam. Am folosit un TreeSet de obiecte Question, care menține elementele într-o ordine determinată de un comparator specific.
Ordinea este stabilita prin intermediul clasei `VizualizareExamen` care implementeaza interfata `comparator<Question>` si care defineste ordinea intrebărilor în functie de dificultatea acestora, intrebarile fiind afisate în ordine crescatoare a dificultătii. Daca doua întrebări au aceeasi dificultate, se ordoneaza alfabetic dupa textul întrebării.
Motivația utilizării unui TreeSet în acest caz este eliminarea necesitătii de a sorta explicit întrebările la fiecare apel al comenzii print_exam. Deoarece intrebările pot fi adăugate în mod repetat pe parcursul execuției, iar afisarile pot avea loc de mai multe ori, menținerea automată a ordinii la inserare oferă o solutie eficientă, avand o complexitate de O(log n) pentru inserare și O(n) pentru afișare.


### Colectiii din clasa `Exam` utilizate pentru gestionarea rezultatelor studentilor

În cadrul clasei Exam am utilizat pentru gestionarea rezultatelor obținute de studenți am folosit doua colectii diferite, fiecare avand un rol specific in cadrul platformei de examinare.

#### `Map<String, Double> rezultateStudenti = new HashMap<>();`

Această colecție este utilizată pentru a stoca scorul curent al fiecărui student. Cheia din map este numele studentului, iar valoarea asociată este punctajul obținut de acesta la examenul respectiv.
Map-ul este folosit în special în cadrul metodei adaugareRezultatStudent, unde este necesar să se verifice rapid dacă un student a mai avut sau nu un rezultat înregistrat anterior.
Am utilizat un HashMap pentru ca operatiile de acces si actualizare sa fie mai eficiente. Deoarece metoda submit_exam poate fi apelată de mai multe ori și poate suprascrie rezultatele anterioare ale unui student, este esențial ca actualizarea punctajului să se realizeze rapid. Astfel, operațiile de căutare și inserare în această colecție au o complexitate medie de O(1).

#### `Set<NoteStudenti> noteStudenti = new TreeSet<>(new ComparatorNoteStudenti());`

Desi punctajele studenților sunt stocate deja într-un HashMap, această structură de date nu permite ordonarea elementelor dupa valoare (adica dupa puncajul obtinut de student), necesara pentru generarea raportului de note.
Din acest motiv, am utilizat un `TreeSet<NoteStudenti>`, care permite menținerea elementelor într-o ordine stabilită prin intermediul unui comparator.
Astfel, Map-ul rezultateStudenti este utilizat exclusiv pentru acces rapid și actualizarea eficientă a punctajelor, în timp ce TreeSet-ul noteStudenti este responsabil de afișarea ordonată a rezultatelor, toate efectuandu-se intru-un mod eficient.
# Clasa `NoteStudenti` si Comparatorul `ComparatorNoteStudenti`
Este utilizată ca structură de date auxiliara pentru stocarea si ordonarea notelor studentilor. Aceasta contine numele studentului și punctajul obtinut.
Clasa `ComparatorNoteStudenti` definește regula de ordonare pentru obiectele de tip NoteStudenti, comparându-le alfabetic după numele studentului. Acest comparator este utilizat de TreeSet pentru a menține permanent ordinea dorită în cadrul raportului de note.

### Clasa Student, colectie folosita pentru gestionarea notelor pe examene

#### `Map<String, Double> noteStudent = new HashMap<>();`
În clasa Student am folosit un HashMap pentru a stoca notele obținute de student la fiecare examen. Cheia este numele examenului, iar valoarea este punctajul. Această structură este potrivită deoarece, pentru un student dat, trebuie să pot obține rapid nota la un anumit examen atunci când se execută comanda `show_student_score` si sa pot actualiza si adauga rapid nota la executarea comenzii `ubmit_exam`.
Prin folosirea unui HashMap, aceste operații se pot realiza în timp constant amortizat, fără a fi nevoie de parcurgerea unei colecții sau de sortare, complexitatea fiind O(1) pentru inserare, căutare și actualizare.


