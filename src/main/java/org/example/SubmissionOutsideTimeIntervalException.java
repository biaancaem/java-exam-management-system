package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SubmissionOutsideTimeIntervalException extends Exception {
    //date-time format pentru afisarea corecta a timestamp-ului
    private DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");
    private LocalDateTime timestamp;
    private String numeStudent;

    public SubmissionOutsideTimeIntervalException(LocalDateTime timestamp, String numeStudent) {
        this.timestamp = timestamp;
        this.numeStudent = numeStudent;
    }

    @Override
    public String toString() {
        return timestamp.format(format) + " | Submission outside of time interval for student " + numeStudent;
    }
}
