package org.example;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import lombok.Getter;

@Getter
public class Assignment {
    private List<Integer> scores = new ArrayList<>();
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private static int nextId = 1;

    /**
     * Calculates the average score for this assignment.
     * @return the average score
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    /**
     * Generates a random score for each student in the assignment
     * and stores the scores in the scores list.
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int randomNumber = random.nextInt(11);
            int score;

            if (randomNumber == 0) {
                score = random.nextInt(60);
            } else if (randomNumber <= 2) {
                score = 60 + random.nextInt(10);
            } else if (randomNumber <= 4) {
                score = 70 + random.nextInt(10);
            } else if (randomNumber <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }

            scores.set(i, score);
        }
    }

    public Assignment(String assignmentName, double weight) { //  needed for Course class
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentName='" + assignmentName + '\'' +
                ", assignmentId='" + assignmentId + '\'' +
                ", weight=" + weight +
                '}';
    }
}
