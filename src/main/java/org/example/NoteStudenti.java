package org.example;
// Clasa pentru retinerea notelor obtinute de studenti
public class NoteStudenti {
    private String numeStudent;
    private double punctajObținut;

    public NoteStudenti(String numeStudent, double punctajObținut) {
        this.numeStudent = numeStudent;
        this.punctajObținut = punctajObținut;
    }

    public String getNumeStudent() {
        return numeStudent;
    }

    public double getPunctajObținut() {
        return punctajObținut;
    }

}
