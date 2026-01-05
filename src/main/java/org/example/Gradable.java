package org.example;

public interface Gradable {
    //metoda returneaza un scor in functie de corectitudinea raspunsului
    public abstract double grade(Correctness correctness);
}
