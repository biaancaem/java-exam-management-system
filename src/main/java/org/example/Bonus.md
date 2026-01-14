
## BONUS - Detectare Anti-Plagiat pentru Răspunsurile Libere

## Descriere
O functionalitate suplimentara pe care as adauga-o aplicatiei este un mecanism de detectare anti-plagiat pentru examenele care contin un anumit procent de intrebari cu raspuns liber, adica cele de tipul `OpenEndedQuestion` si `FillInTheBlankQuestion`.
Cred ca acesta functionalitate suplimentara ajuta la cresterea corectitudinii procesului de evaluare.
Mecanismul de anti-plagiat se aplica doar atunci cand procentul întrebarilor cu răspuns liber depaseste 50% din totalul întrebarilor din examen.
Daca aceasta conditie nu este indeplinita, examenul este evaluat conform regulilor standard, fara alte verificari.
## Ideea de functionare
Dupa ce un examen s-a terminat si nu se mai pot adauga rezolvari noi, se va construi "o semnatura" a fiecarui student (un string) formata din raspunsurile la intrebările cu raspuns liber ale studentului.
Stringul care reprezinta semnătura se construieste astfel:
- Se selecteaza doar raspunsurile asociate întrebarilor de tip `OpenEndedQuestion` si `FillInTheBlankQuestion`, in ordinea in care acestea sunt afisate în examen. 
- Din fiecare raspuns sunt eliminate spatiile de la începutul si sfârșitul textului, se transforma textul astfel incat sa fie lowercase si se elimina spatiilor multiple consecutive.
- Răspunsurile sunt concatenate într-un singur `String`, care reprezintă semnătura studentului pentru acel examen.
## Regula de penalizare
Dacă, în urma verificării, semnătura unui student este identică cu semnătura asociată unui alt student, submit-ul este considerat plagiat, iar scorul final al examenului devine `0` pentru ambii studenti cu raspunsuri identice.
## Modificari necesare
Pentru a integra această funcționalitate, ar fi necesare:
### Clasa - PlagiatChecker
- construieste semnătura răspunsurilor libere
- verifica existenta plagiatului
- returneaza lista de studenti care au plagiat
### Metode adiționale in clasa Exam
Metode noi care să gestioneze logica de anti-plagiat:
- `checkAntiPlagiat()` – verifica dacă este trecut procentul de 50%
- `applyAntiPlagiatRule()` – aplica penalizarea în cazul detectării plagiatului

