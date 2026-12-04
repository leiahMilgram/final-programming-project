package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Setter
@Getter

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId =  String.format("%01d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the assignment average
     * @return the average
     */
    public double calcAssignmentAvg() {
        int sum = 0;

        for (Integer score : scores) {
            sum += score;
        }
        double avg = (double) sum / scores.size();
        return avg;
    }

    /**
     * generates a random score
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);
            } else if (number <= 2) {
                score = 60 + random.nextInt(10);
            } else if (number <= 4) {
                score = 70 + random.nextInt(10);
            } else if (number <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }

            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return assignmentId + " " + assignmentName + " (" + weight + "%)";
    }
}
