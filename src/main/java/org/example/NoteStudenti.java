package org.example;
// Clasa pentru retinerea notelor obtinute de studenti
public class NoteStudenti {
    private String numeStudent;
    private double punctajObtinut;

    public NoteStudenti(String numeStudent, double punctajObtinut) {
        this.numeStudent = numeStudent;
        this.punctajObtinut = punctajObtinut;
    }

    public String getNumeStudent() {
        return numeStudent;
    }

    public double getPunctajObtinut() {
        return punctajObtinut;
    }

}
