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

    //colecții pentru stocarea întrebărilor la afisare
    Set<Question> afisareIntrebari = new TreeSet<>(new AfisareIntrebari());
    //colecție pentru stocarea întrebărilor la vizualizare examen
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

    //colecție pentru stocarea rezultatelor studenților
    Map<String, Double> rezultateStudenti = new HashMap<>();
    //colecție pentru stocarea notelor studenților într-un set ordonat
    Set<NoteStudenti> noteStudenti = new TreeSet<>(new ComparatorNoteStudenti());

    //metoda pentru adăugarea rezultatului unui student la examen
    public void adaugareRezultatStudent(String numeStudent, double punctajObținut) {
        Double punctajExistent = rezultateStudenti.get(numeStudent);//verificare dacă studentul are deja un punctaj înregistrat
        if(punctajExistent != null) {//dacă există un punctaj existent, îl eliminăm din setul ordonat
            NoteStudenti student = new NoteStudenti(numeStudent, punctajExistent);//creare obiect NoteStudenti pentru a-l căuta în set
            if(student.getPunctajObținut() != punctajObținut) {//verificare dacă punctajul s-a schimbat
                noteStudenti.remove(student);//eliminare vechiul punctaj din set
            }
        }
        rezultateStudenti.put(numeStudent, punctajObținut);//actualizare punctaj în map
        noteStudenti.add(new NoteStudenti(numeStudent, punctajObținut));//adaugare pereche nota-student in setul ordonat
    }
    public void generareRaportNote(String numeFisier) {
        //generare raport note într-un fișier text
        try (PrintWriter pw = new PrintWriter(numeFisier)) {
            for (NoteStudenti ns : noteStudenti) {
                pw.println(ns.getNumeStudent() + " | " + String.format("%.2f", ns.getPunctajObținut()));
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
