package org.example;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.*;

public class Exam {
    private String numeExamen;
    private LocalDateTime dataInceputExamen;
    private LocalDateTime dataFinalExamen;

    public Exam(String numeExamen,  LocalDateTime dataInceputExamen, LocalDateTime dataFinalExamen) {
        this.numeExamen = numeExamen;
        this.dataInceputExamen = dataInceputExamen;
        this.dataFinalExamen = dataFinalExamen;
    }

    public String getNumeExamen() {
        return numeExamen;
    }
    public void setNumeExamen(String numeExamen) {
        this.numeExamen = numeExamen;
    }
    public LocalDateTime getDataInceputExamen() {
        return dataInceputExamen;
    }
    public void setDataInceputExamen(LocalDateTime dataInceputExamen) {
        this.dataInceputExamen = dataInceputExamen;
    }
    public LocalDateTime getDataFinalExamen() {
        return dataFinalExamen;
    }
    public void setDataFinalExamen(LocalDateTime dataFinalExamen) {
        this.dataFinalExamen = dataFinalExamen;
    }

    //colectii pentru stocarea intrebarilor la afisare
    Set<Question> afisareIntrebari = new TreeSet<>(new AfisareIntrebari());
    //colectie pentru stocarea intrebarilor la vizualizare examen
    Set<Question> vizualizareExamen = new TreeSet<>(new VizualizareExamen());

    public void adaugareIntrebare(Question intrebare) {
        afisareIntrebari.add(intrebare);
        vizualizareExamen.add(intrebare);
    }
    public void afisareIntrebari() {
        for (Question intrebare : afisareIntrebari) {
            System.out.println(intrebare.getIntrebare());
        }
    }
    public void vizualizareExamen() {
        for (Question intrebare : vizualizareExamen) {
            System.out.println(intrebare.getIntrebare());
        }
    }

    //colectie pentru stocarea rezultatelor studentilor
    Map<String, Double> rezultateStudenti = new HashMap<>();
    //colectie pentru stocarea notelor studentilor intr-un set ordonat
    Set<NoteStudenti> noteStudenti = new TreeSet<>(new ComparatorNoteStudenti());

    //metoda pentru adaugarea rezultatului unui student la examen
    public void adaugareRezultatStudent(String numeStudent, double punctajObtinut) {
        Double punctajExistent = rezultateStudenti.get(numeStudent);//verificare daca studentul are deja un punctaj inregistrat
        if(punctajExistent != null) {//daca exista un punctaj existent, il eliminam din setul ordonat
            NoteStudenti student = new NoteStudenti(numeStudent, punctajExistent);//creare obiect NoteStudenti pentru a-l cauta in set
            if(student.getPunctajObtinut() != punctajObtinut) {//verificare daca punctajul s-a schimbat
                noteStudenti.remove(student);//eliminare vechiul punctaj din set
            }
        }
        rezultateStudenti.put(numeStudent, punctajObtinut);//actualizare punctaj in map
        noteStudenti.add(new NoteStudenti(numeStudent, punctajObtinut));//adaugare pereche nota-student in setul ordonat
    }
    public void generareRaportNote(String numeFisier) {
        //generare raport note intr-un fisier text
        try (PrintWriter pw = new PrintWriter(numeFisier)) {
            for (NoteStudenti ns : noteStudenti) {
                pw.println(ns.getNumeStudent() + " | " + String.format("%.2f", ns.getPunctajObtinut()));
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
