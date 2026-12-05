package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    @Setter
    private String assignmentName;
    @Setter
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score in scores
     * @return The average score in scores
     */
    public double calcAssignmentAvg() {
        double sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return sum / scores.size();
    }

    /**
     * Generates random scores for all students in an assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int num1 = random.nextInt(0, 11);

            int num2 = switch (num1) {
                case 0 -> random.nextInt(0, 60);
                case 1, 2 -> random.nextInt(60, 70);
                case 3, 4 -> random.nextInt(70, 80);
                case 5, 6, 7, 8 -> random.nextInt(80, 90);
                case 9, 10 -> random.nextInt(90, 101);
                default -> 0;
            };

            scores.set(i, num2);
        }
    }
}
