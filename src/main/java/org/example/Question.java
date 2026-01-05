package org.example;

import java.time.LocalDateTime;

public abstract class Question implements Gradable {
    private String intrebare;
    private String autor;
    private LocalDateTime dataAdaugarii;
    private int dificultate;
    private double punctajMaximIntrebare;

    protected Question(String intrebare, String autor, LocalDateTime dataAdaugarii, int dificultate, double punctajMaximIntrebare) {
        this.intrebare = intrebare;
        this.autor = autor;
        this.dataAdaugarii = dataAdaugarii;
        this.dificultate = dificultate;
        this.punctajMaximIntrebare = punctajMaximIntrebare;
    }

    public String getIntrebare() {
        return intrebare;
    }
    public void setIntrebare(String intrebare) {
        this.intrebare = intrebare;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public LocalDateTime getDataAdaugarii() {
        return dataAdaugarii;
    }
    public void setDataAdaugarii(LocalDateTime dataAdaugarii) {
        this.dataAdaugarii = dataAdaugarii;
    }
    public int getDificultate() {
        return dificultate;
    }
    public void setDificultate(int dificultate) {
        this.dificultate = dificultate;
    }
    public double getPunctajMaximIntrebare() {
        return punctajMaximIntrebare;
    }
    public void setPunctajMaximIntrebare(double punctajMaximIntrebare) {
        this.punctajMaximIntrebare = punctajMaximIntrebare;
    }
    //metoda abstracta generica care primeste fie un ResponseOption, fie un String si returneaza corectitudinea raspunsului
    public abstract <T> Correctness checkAnswer(T value);

    //metoda abstracta care returneaza raspunsul corect al intrebarii
    public abstract String getRaspunsCorect();

}
