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

    //colectie pentru stocarea rezultatelor studentilor in ordinea alfabetica dupa nume
    Map<String, Double> rezultateStudenti = new TreeMap<>();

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

    //metoda pentru adaugarea rezultatului unui student la examen
    public void adaugareRezultatStudent(String numeStudent, double punctajObtinut) {
        rezultateStudenti.put(numeStudent, punctajObtinut);//actualizare punctaj in map
    }
    public void generareRaportNote(String numeFisier) throws FileNotFoundException {
        //generare raport note intr-un fisier text
        PrintWriter pw = new PrintWriter(numeFisier);//cream PrintWriter pentru fisierul de iesire la calea specificata de out
            for (Map.Entry<String, Double> entry : rezultateStudenti.entrySet()) {
                String numeStudent = entry.getKey();
                Double punctaj = entry.getValue();
                pw.println(numeStudent + " | " + String.format("%.2f", punctaj));
            }
        pw.close();
    }

}
