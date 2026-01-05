package org.example;

import java.io.File;
import java.io.PrintWriter;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        if (args == null || args.length == 0) {
            System.err.println("Trebuie rulat cu argument: numele folderului de test");
            return;
        }
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");
// Format pentru data si ora
        String testFolder = args[0].trim(); // Numele folderului de test
        File testDir = new File("src/main/resources/" + testFolder);// Directorul de test
        File inputFile = new File(testDir, "input.in"); // cream calea pentru fișierul de intrare
        File consoleFile = new File(testDir, "console.out");// cream calea pentru fișierul de ieșire

        try (Scanner sc = new Scanner(inputFile);
             PrintWriter consoleOut = new PrintWriter(consoleFile)){

            Platform platform = new Platform(testDir.toPath(), consoleOut);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s*\\|\\s*");
                LocalDateTime timestamp = LocalDateTime.parse(parts[0].trim(), format);
                String cmd = parts[1].trim();

                switch (cmd) {
                    case "create_exam": {
                        String examName = parts[2].trim();
                        LocalDateTime start = LocalDateTime.parse(parts[3].trim(), format);
                        LocalDateTime end = LocalDateTime.parse(parts[4].trim(), format);
                        platform.createExam(examName, start, end);
                        break;
                    }

                    case "add_question": {
                        String tip = parts[2].trim();
                        String examName = parts[3].trim();
                        String autor = parts[4].trim();
                        int dificultate = Integer.parseInt(parts[5].trim());
                        double punctajMax = Double.parseDouble(parts[6].trim());
                        String text = parts[7].trim();
                        String raspunsCorect = parts[8].trim();

                        platform.addQuestion(timestamp, tip, examName, autor, dificultate,
                                punctajMax, text, raspunsCorect);
                        break;
                    }

                    case "list_questions_history": {
                        String examName = parts[2].trim();
                        platform.listQuestionsHistory(timestamp, examName);
                        break;
                    }

                    case "print_exam": {
                        String examName = parts[2].trim();
                        platform.printExam(timestamp, examName);
                        break;
                    }

                    case "register_student": {
                        String studentName = parts[2].trim();
                        String grupa = parts[3].trim();
                        platform.registerStudent(studentName, grupa);
                        break;
                    }

                    case "submit_exam": {
                        String examName = parts[2].trim();
                        String studentName = parts[3].trim();

                        List<String> answers = new ArrayList<>();
                        for (int i = 4; i < parts.length; i++) {
                            answers.add(parts[i].trim());
                        }
                        try {
                            platform.submitExam(timestamp, examName, studentName, answers);
                        } catch (SubmissionOutsideTimeIntervalException e) {
                            consoleOut.println(e.toString());
                        }
                        break;
                    }

                    case "show_student_score": {
                        String studentName = parts[2].trim();
                        String examName = parts[3].trim();
                        platform.showStudentScore(timestamp, studentName, examName);
                        break;
                    }

                    case "generate_report": {
                        String examName = parts[2].trim();
                        platform.generateReport(timestamp, examName);
                        break;
                    }
                    case "exit":
                        return;

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}