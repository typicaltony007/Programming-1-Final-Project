import org.example.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class AssignmentTest {
    Department math;
    Course discreteMath;
    Address address1;
    Address address2;
    Address address3;
    Student student1;
    Student student2;
    Student student3;


    @BeforeEach
    void setUp() {
        math = new Department("math");
        discreteMath = new Course("discrete math", 2, math);

        address1 = new Address(123, "Main1", "Montreal", Address.Province.QC, "d08d7d");
        address2 = new Address(321, "Main2", "Montreal", Address.Province.QC, "g3g9v1");
        address3 = new Address(132, "Main3", "Montreal", Address.Province.QC, "v7a6s5");

        student1 = new Student("John1 Doe1", Student.Gender.MALE, address1, math);
        student2 = new Student("Jane2 Doe2", Student.Gender.FEMALE, address1, math);
        student3 = new Student("Ellen3 Joe3", Student.Gender.FEMALE, address1, math);

        student1.registerCourse(discreteMath);
        student2.registerCourse(discreteMath);
        student3.registerCourse(discreteMath);

        discreteMath.addAssignment("Assignment1", 20);
        discreteMath.addAssignment("Assignment2", 20);
        discreteMath.addAssignment("Assignment3", 20);
        discreteMath.addAssignment("Final", 40);
    }

    @AfterEach
    void teardown() {
        math = null;
        discreteMath = null;
        address1 = null;
        address2 = null;
        address3 = null;
        student1 = null;
        student2 = null;
        student3 = null;
    }

    @Test
    void calcAssignmentAvgTest_General() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);
        discreteMath.getAssignments().getFirst().getScores().set(1, 60);
        discreteMath.getAssignments().getFirst().getScores().set(2, 40);

        double expected = 60;
        double result = discreteMath.getAssignments().getFirst().calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void calcAssignmentAvgTest_Edge1_ScoreNull() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);
        discreteMath.getAssignments().get(1).getScores().set(1, 60);
        discreteMath.getAssignments().get(1).getScores().set(2, 40);

        double expected = 80.0 / 3;
        double result = discreteMath.getAssignments().getFirst().calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void calcAssignmentAvgTest_Edge2_ScoreNull() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);
        discreteMath.getAssignments().get(1).getScores().set(1, 60);
        discreteMath.getAssignments().get(1).getScores().set(2, 40);

        double expected = (60.0 + 40.0) / 3;
        double result = discreteMath.getAssignments().get(1).calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }
}
