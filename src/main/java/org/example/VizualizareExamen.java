package org.example;

import java.util.Comparator;
// Comparator pentru afisarea intrebarilor in ordinea dificultatii si, in caz de egalitate, alfabetic dupa intrebare
public class VizualizareExamen implements Comparator<Question> {
    @Override
    public int compare(Question q1, Question q2) {
        int dificultate1 = q1.getDificultate();
        int dificultate2 = q2.getDificultate();
        String intrebare1 = q1.getIntrebare();
        String intrebare2 = q2.getIntrebare();
        if (dificultate1 < dificultate2) {
            return -1;
        } else if (dificultate1 > dificultate2) {
            return 1;
        } else {
            return intrebare1.compareTo(intrebare2);
        }
    }
}
