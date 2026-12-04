package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;
@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private static int nextId = 1;
    private ArrayList<Integer> finalScores;


    public Course(String courseName, double credits, Department department, List<Assignment> assignments) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = assignments;
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Checks if the sum of weights of all assignments of that course equals to 100%
     * @return true if they do
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return sum == 100;
    }

    /**
     * adds a student to the student list of the course and a new null element ot each assignment of this course and a new null element for thr finalScores
     * @param student the student
     * @return true if the student is added, false if the student was already there
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * calculates the students average
     * @return the average
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    /**
     *adds an assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * generates scores
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();
        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * displays the scores on a table
     */
    public void displayScores() {
            System.out.println("Course: " + courseName + "(" + courseId + ")");

            System.out.printf("%8s%-16s", "", "");
            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment.getAssignmentName());
            }
            System.out.printf("%15s%n", "Final Score");

            for (int i = 0; i < registeredStudents.size(); i++) {
                System.out.printf("%8s%-16s", "", registeredStudents.get(i).getStudentName());
                for (Assignment assignment : assignments) {
                    Integer score = assignment.getScores().get(i);
                    System.out.printf("%15s", score == null ? "-" : score);
                }
                Integer finalScore = finalScores.get(i);
                System.out.printf("%15s%n", finalScore == null ? "-" : finalScore);
            }

            System.out.printf("%8s%-16s", "", "Average");
            for (Assignment assignment : assignments) {
                System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
            }
            System.out.println();
    }

    public String toSimplifiedString() {
        return courseId + " " + courseName + " " + credits + " " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String assignmentText = "";
        for (Assignment assignment : assignments) {
            assignmentText += "\n    " + assignment;
        }

        String studentText = "";
        for (Student student : registeredStudents) {
            studentText += "\n    " + student.toSimplifiedString();
        }

        return "Course ID: " + courseId
                + "\nName: " + courseName
                + "\nCredits: " + credits
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments:" + assignmentText
                + "\nRegistered students:" + studentText
                + "\nAssignment weights valid: " + isAssignmentWeightValid();
    }
}
