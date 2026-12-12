package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
public class Course {
    private String courseId;
    @Setter
    private String courseName;
    @Setter
    private double credits;
    @Setter
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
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
    public int[] calcStudentsAverage() {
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
        if (weight < 0 ||  assignmentName == null || assignmentName.isBlank()) {
            return false;
        }

        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random scores for every assignment
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        calculateFinalScores();
    }

    /**
     * Calculates the weighted final scores and stores it in the finalScores array
     */
    private void calculateFinalScores() {
        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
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

        System.out.printf("%-15s\n", "Final Scores");

        // student rows
        calculateFinalScores();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                if (assignment == null || assignment.getScores().get(i) == null) {
                    System.out.printf("%-15s", "N/A");
                } else {
                    System.out.printf("%-15d", assignment.getScores().get(i));
                }
            }

            if (finalScores.get(i) == null) {
                System.out.printf("%-15s\n", "N/A");
            } else {
                System.out.printf("%-15d\n", finalScores.get(i));
            }
        }

        // average rows
        System.out.printf("%-20s", "Averages");

        for (Assignment assignment : assignments) {
            System.out.printf("%-15d", (int) Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.printf("%-15s\n", "");
    }

    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", department=").append((department == null)? "N/A" : department.getDepartmentName());
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", department=").append((department == null)? "N/A" : department.getDepartmentName());
        sb.append(", assignments=").append(assignments);
        sb.append(", registeredStudents= [");
        for (Student student : registeredStudents) {
            sb.append(student.toSimplifiedString());
        }
        sb.append(" ]");
        sb.append(", isAssignmentWeightValid=").append(isAssignmentWeightValid());
        sb.append('}');
        return sb.toString();
    }
}
