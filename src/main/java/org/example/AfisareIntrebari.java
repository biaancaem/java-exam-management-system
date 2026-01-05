package org.example;

import java.time.LocalDateTime;
import java.util.Comparator;

// Comparator pentru afisarea intrebarilor in ordinea adaugarii (data si ora) si, in caz de egalitate, alfabetic dupa autor
public class AfisareIntrebari implements Comparator<Question> {
    @Override
    public int compare(Question q1, Question q2) {
        LocalDateTime t1 = q1.getDataAdaugarii();
        LocalDateTime t2 = q2.getDataAdaugarii();
        String autor1 = q1.getAutor();
        String autor2 = q2.getAutor();
        if (t1.isBefore(t2)) {
            return -1;
        } else if (t1.isAfter(t2)) {
            return 1;
        } else {
            int autorComp = autor1.compareTo(autor2);
                return autorComp;
        }
    }
}
