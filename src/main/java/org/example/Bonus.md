
## BONUS - Detectare Anti-Plagiat pentru Răspunsurile Libere

## Descriere generala
O functionalitate suplimentara care poate fi adaugata aplicatiei este un mecanism de detectare anti-plagiat pentru examenele care contin întrebari cu răspuns liber, in special cele de tip `OpenEndedQuestion` si `FillInTheBlankQuestion`. Aceasta extensie are rolul de a preveni copierea răspunsurilor text între studenți și de a crește corectitudinea procesului de evaluare.
## Conditia de activare
Mecanismul de anti-plagiat se aplica doar daca proportia întrebarilor cu răspuns liber depaseste 50% din totalul întrebarilor din examen.
Daca aceasta conditie nu este indeplinita, examenul este evaluat conform regulilor standard, fara verificari suplimentare.
## Ideea de functionare
La fiecare apel al metodei `submitExam(..)`, se poate construi o semnatura a fiecarui student (un string) bazata exclusiv pe raspunsurile la intrebările cu raspuns liber ale studentului.
Procesul de construire a semnaturii implica urmatorii pasi:
1. Se selecteaza doar raspunsurile asociate întrebarilor de tip `OpenEndedQuestion` si `FillInTheBlankQuestion`, in ordinea in care acestea sunt afisate în examen.
2. Fiecare răspuns este normalizat prin eliminarea spațiilor de la început și sfârșit, transformarea textului în lowercase si reducerea spațiilor multiple consecutive.
3. Răspunsurile normalizate sunt concatenate într-un singur `String`, care reprezintă semnătura studentului pentru acel examen.
## Regula de penalizare
Dacă, în urma verificării, semnătura unui student este identică cu semnătura deja asociată unui alt student, submit-ul este considerat plagiat, iar scorul final al examenului devine `0` pentru studentul respectiv, indiferent de punctajul obținut la celelalte tipuri de întrebări.
## Modificari necesare
Pentru a integra această funcționalitate, ar fi necesare:
### Clasa - `AntiPlagiarismChecker`
-construieste semnătura răspunsurilor libere
-verifica existenta plagiatului
- înregistrarea semnăturile pentru submit-urile viitoare
### Metode adiționale in clasa `Exam`
Metode noi care să gestioneze logica de anti-plagiat:
- `shouldCheckAntiPlagiarism()` – verifica dacă este trecut pragul de 50%
- `applyAntiPlagiarismRule()` – aplica penalizarea în cazul detectării plagiatului

