package org.example;

import java.util.Comparator;
// Comparator pentru sortarea notelor studentilor alfabetic dupa nume
public class ComparatorNoteStudenti implements Comparator<NoteStudenti> {
    @Override
    public int compare(NoteStudenti a, NoteStudenti b) {
        return a.getNumeStudent().compareTo(b.getNumeStudent());
    }
}
