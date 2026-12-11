package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

@EqualsAndHashCode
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
        this.weight = ((int) weight > 1) ? weight / 100 : weight;
        /*
         weight is stored as a percentage
         e.g. 0.20 instead of 20
              0.0167 instead of 1,67
         */
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score in scores
     * @return The average score in scores
     */
    public double calcAssignmentAvg() {
        double sum = 0;

        for (Integer score : scores) {
            if (score == null) {
                sum += 0;
            } else {
                sum += score;
                }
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

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append('}');
        return sb.toString();
    }
}
