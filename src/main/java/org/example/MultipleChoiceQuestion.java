package org.example;

import java.time.LocalDateTime;

public class MultipleChoiceQuestion extends Question {
    private ResponseOption raspunsCorect;
    protected MultipleChoiceQuestion(String intrebare, String autor, LocalDateTime dataAdaugarii, int dificultate, double punctajMaximIntrebare, ResponseOption raspunsCorect) {
        super(intrebare,autor,dataAdaugarii,dificultate,punctajMaximIntrebare);
        this.raspunsCorect = raspunsCorect;
    }
    @Override
    public <T> Correctness checkAnswer(T answer) {
        ResponseOption raspunsUtilizator = (ResponseOption) answer;
        if(raspunsUtilizator == raspunsCorect)
            return Correctness.CORECT;
        return Correctness.GRESIT;
    }
    @Override
    public double grade(Correctness correctness) {
        switch(correctness){
            case CORECT:
                return 1.0;
            default:
                return 0.0;
        }
    }

    @Override
    public String getRaspunsCorect() {
        return raspunsCorect.name();
    }

}
