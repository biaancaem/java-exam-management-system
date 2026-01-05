package org.example;

import java.time.LocalDateTime;
import java.io.*;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Platform {
    // Harta pentru a stoca examenele disponibile pe platformă
    // cheia este un String (numele examenului), iar valoarea este un obiect Exam
    Map<String, Exam> examene = new HashMap<>();

    // Harta pentru a stoca studenții înregistrați pe platformă
    // cheia este un String (numele studentului), iar valoarea este un obiect Student
    Map <String, Student> studenti = new HashMap<>();

    private final Path testDir;
    private final PrintWriter consoleOut;
    private static final DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    public Platform(Path testDir, PrintWriter consoleOut) {
        this.testDir = testDir;// directorul de test
        this.consoleOut = consoleOut;// PrintWriter pentru ieșirea pe consolă
    }
    // Metodă pentru a crea calea completă pentru fișierul de ieșire
    private String createPath(String prefix, String examName, LocalDateTime ts) {
        String fileName = prefix + "_" + examName + "_" + ts.format(format) + ".out";
        return testDir.resolve(fileName).toString(); // creează calea completă pentru fișierul de ieșire
    }

    public void createExam(String numeExamen, LocalDateTime dataInceputExamen, LocalDateTime dataFinalExamen) {
        Exam examen = new Exam(numeExamen, dataInceputExamen, dataFinalExamen);
        examene.put(numeExamen, examen);
    }

    public void addQuestion(LocalDateTime data, String tipIntrebare, String numeExamen, String autor, int dificultate, double punctajMaximIntrebare, String textIntrebare, String raspunsCorect) {
        Exam examen = examene.get(numeExamen);
        switch (tipIntrebare) {
            case "open_ended":
                OpenEndedQuestion openQuestion = new OpenEndedQuestion(textIntrebare, autor, data, dificultate, punctajMaximIntrebare, raspunsCorect);
                examen.adaugareIntrebare(openQuestion);
                break;
            case "multiple_choice":
                 MultipleChoiceQuestion multipleChoiceQuestion = new MultipleChoiceQuestion(textIntrebare, autor, data, dificultate, punctajMaximIntrebare, ResponseOption.valueOf(raspunsCorect));
                 examen.adaugareIntrebare(multipleChoiceQuestion);
                 break;
            case "fill_in_the_blank":
                FillInTheBlankQuestion fillInTheBlankQuestion = new FillInTheBlankQuestion(textIntrebare, autor, data, dificultate, punctajMaximIntrebare, raspunsCorect);
                examen.adaugareIntrebare(fillInTheBlankQuestion);
                break;
            default:
                break;
        }
    }

    public void listQuestionsHistory(LocalDateTime ts, String numeExamen) throws FileNotFoundException {
        Exam examen = examene.get(numeExamen);
        String out = createPath("questions_history", numeExamen, ts);
        PrintWriter pw = new PrintWriter(out); //cream PrintWriter pentru fișierul de ieșire la calea specificată de out
        for (Question q : examen.afisareIntrebari) {
                pw.println(q.getDataAdaugarii().format(format) + " | " + q.getIntrebare() + " | " + q.getRaspunsCorect() + " | " +
                        q.getDificultate() + " | " + String.format(Locale.US, "%.1f", q.getPunctajMaximIntrebare()) + " | " + q.getAutor());
        }
        pw.close();
    }

    public void printExam(LocalDateTime ts, String numeExamen) throws  FileNotFoundException {
        Exam examen = examene.get(numeExamen);
        String out = createPath("print_exam", numeExamen, ts);

        PrintWriter pw = new PrintWriter(out); //cream PrintWriter pentru fișierul de ieșire la calea specificată de out
            for (Question q : examen.vizualizareExamen) {
                pw.println (q.getPunctajMaximIntrebare() + " | " + q.getIntrebare() + " | " + q.getDificultate() + " | " + q.getRaspunsCorect());
            }
        pw.close();
    }

    public void registerStudent(String numeStudent, String grupa) {
        Student student = new Student(numeStudent, grupa);
        studenti.put(numeStudent, student);
    }

    public void submitExam(LocalDateTime timestamp, String examName, String studentName, List<String> raspunsuri) throws SubmissionOutsideTimeIntervalException {
        // cautam examenul cu numele examName in mapa examene si salvam obiectul in variabila examen, daca nu exista examenul, get returneaza null
        double punctajObtinut = 0.0;
        Exam examen = examene.get(examName);
        Student student = studenti.get(studentName);

        // verificam daca timestamp-ul este in intervalul de desfasurare al examenului
        if (timestamp.isBefore(examen.getDataInceputExamen()) || timestamp.isAfter(examen.getDataFinalExamen())) {
            examen.adaugareRezultatStudent(studentName, 0.0);
            student.adaugareNota(examName, 0.0);
            throw new SubmissionOutsideTimeIntervalException(timestamp, studentName);
        }
        int i = 0;
        for( Question q : examen.vizualizareExamen) {
            if (raspunsuri.get(i) == null)
                break;
            String raspuns = raspunsuri.get(i++).trim();// preluam răspunsul studentului pentru întrebarea curentă și eliminăm spațiile, daca sunt
            if (q instanceof MultipleChoiceQuestion) {
                raspuns = raspuns.toUpperCase();
                ResponseOption option = ResponseOption.valueOf(raspuns);
                Correctness corectitudine = q.checkAnswer(option); // folosim metoda checkAnswer din Question pentru a verifica corectitudinea răspunsului
                punctajObtinut += q.grade(corectitudine) * q.getPunctajMaximIntrebare(); // folosim metoda grade din Gradable pentru a calcula punctajul obținut pe întrebare
            } else {
                Correctness corectitudine = q.checkAnswer(raspuns); // folosim metoda checkAnswer din Question pentru a verifica corectitudinea răspunsului
                punctajObtinut += q.grade(corectitudine) * q.getPunctajMaximIntrebare(); // folosim metoda grade din Gradable pentru a calcula punctajul obținut pe întrebare
            }
        }
        examen.adaugareRezultatStudent(studentName, punctajObtinut);
        student.adaugareNota(examName, punctajObtinut);
    }


    public void showStudentScore(LocalDateTime timestamp, String numeStudent, String numeExamen) {
        Student s = studenti.get(numeStudent); // cautam studentul in mapa studenti, s este obiectul Student corespunzator numelui dat
        Double nota = s.getNota(numeExamen); // preluam nota studentului din mapa noteStudent din obiectul Student
        consoleOut.println(timestamp.format(format) + " | The score of " + numeStudent + " for exam " + numeExamen + " is " + String.format("%.2f", nota));
    }

    public void generateReport(LocalDateTime ts, String examName){
        Exam examen = examene.get(examName);
        if (examen == null) return;
        String out = createPath("exam_report", examName, ts);// creează calea completă pentru fișierul de ieșire
        examen.generareRaportNote(out); // generează raportul notelor pentru examenul specificat folosind metoda generareRaportNote din clasa Exam
    }

}
