package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Checks if the total weight of assignments in this course is equal to 100%
     * @return Returns true if the total weight of assignments in this course is equal to 100%, false otherwise
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return sum == 1;
        // since weight is stored as a percentage (0.20 instead of 20) so we use 1 instead of 100
    }

    /**
     * Adds a student to the course and then adds the course to the student's course list
     * @param student The student
     * @return Returns true if the student is successfully added to the course list, false otherwise
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the students' weighted average score
     * @return Returns an array of the students'
     */
    public int[] calcStudentAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += (score * assignment.getWeight());
                }
            }

            averages[i] = (int) Math.round(sum);
        }

        return averages;
    }

    /**
     * Adds an assignment to the course
     * @param assignmentName The assignment's name
     * @param weight The assignment's weight
     * @return Returns true if the assignment is added successfully, false otherwise
     */
    public boolean addAssignment(String assignmentName, double weight) {
        if (assignmentName == null) {
            return false;
        }

        Assignment assignment = new Assignment(assignmentName, weight);
        return true;
    }

    /**
     * Generates random scores for every assignment
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
    }

    /**
     * Calculates the weighted final scores and stores it in the finalScores array
     */
    private void calculateFinalScores() {
        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                sum += assignment.getScores().get(i);
            }
            sum /= assignments.size();
            sum =  Math.round(sum);
            finalScores.set(i, (int) sum);
        }
    }

    /**
     * Displays the scores of the assignments of every student
     */
    public void displayScores() {
        // header (for assignment names)
        System.out.printf("%-20s", "");

        for (Assignment assignment : assignments) {
            if (assignment == null) {
                System.out.printf("%-15s", "N/A");
            } else {
                System.out.printf("%-15s", assignment.getAssignmentName());
            }
        }

        System.out.printf("%-15s", "Final Score");

        // student rows
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%20s", registeredStudents.get(i));

            for (Assignment assignment : assignments) {
                if (assignment == null || assignment.getScores().get(i) == null) {
                    System.out.printf("%-15s", "N/A");
                } else {
                    System.out.printf("%15d", assignment.getScores().get(i));
                }
            }
        }
    }

    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", department=").append(department);
        sb.append('}');
        return sb.toString();
    }
}
