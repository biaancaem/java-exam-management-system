package org.example;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String numeStudent;
    private String grupaStudent;
    public Student(String numeStudent, String grupaStudent) {
        this.numeStudent = numeStudent;
        this.grupaStudent = grupaStudent;
    }

    // map ce stocheaza notele studentului la diferite examene
    private Map <String, Double> noteStudent = new HashMap<>();

    public void adaugareNota(String numeExamen, double nota) {
        noteStudent.put(numeExamen, nota);
    }

    public Double getNota(String numeExamen) {
        return noteStudent.get(numeExamen);
    }
}
