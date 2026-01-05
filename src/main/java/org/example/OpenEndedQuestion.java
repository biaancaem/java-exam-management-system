package org.example;

import java.time.LocalDateTime;

public class OpenEndedQuestion extends Question{
    private String raspunsCorect;

    protected OpenEndedQuestion(String intrebare, String autor, LocalDateTime dataAdaugarii, int dificultate, double punctajMaximIntrebare,String raspunsCorect) {
        super(intrebare,autor,dataAdaugarii,dificultate,punctajMaximIntrebare);
        this.raspunsCorect = raspunsCorect;
    }
    @Override
    public <T> Correctness checkAnswer(T answer) {
        String raspunsUtilizator = (String) answer;
        if (raspunsUtilizator.equalsIgnoreCase(raspunsCorect)) {
            return Correctness.CORECT;
        } else if ((raspunsUtilizator.length() <= (int) (raspunsCorect.length() + 0.3 * raspunsCorect.length()) &&
                (raspunsUtilizator.length() >= (int) (raspunsCorect.length() - 0.3 * raspunsCorect.length()))) &&
                (raspunsUtilizator.toLowerCase().contains(raspunsCorect.toLowerCase()) == true || raspunsCorect.toLowerCase().contains(raspunsUtilizator.toLowerCase())) == true) {
            return Correctness.PARTIAL_CORECT;
        } else {
            return Correctness.GRESIT;
        }
    }

    @Override
    public double grade(Correctness correctness){
        switch(correctness){
            case CORECT:
                return 1;
            case PARTIAL_CORECT:
                return 0.7;
            default:
                return 0;
        }
    }

    @Override
    public String getRaspunsCorect() {
        return raspunsCorect;
    }

}
