import org.example.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class CourseTest {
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
        student2 = new Student("Jane2 Doe2", Student.Gender.FEMALE, address2, math);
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
    void isAssignmentWeightValidTest_General1() {
        boolean expected = true;
        boolean result = discreteMath.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentWeightValidTest_General2() {
        discreteMath.getAssignments().getFirst().setWeight(10);

        boolean expected = false;
        boolean result = discreteMath.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentWeightValidTest_General3() {
        discreteMath.getAssignments().getFirst().setWeight(30);

        boolean expected = false;
        boolean result = discreteMath.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerStudentTest_General() {
        Student student4 = new Student("Allen4 Coe4", Student.Gender.MALE, address3, math);
        discreteMath.registerStudent(student4);

        boolean expected = true;
        boolean result = student4.getRegisteredCourses().contains(discreteMath) && discreteMath.getRegisteredStudents().contains(student4);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerStudentTest_Edge1_StudentNull() {
        Student student4 = null;
        discreteMath.registerStudent(student4);

        boolean expected = false;
        boolean result = discreteMath.getRegisteredStudents().contains(student4);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerStudentTest_Edge2_StudentAlreadyExists() {
        discreteMath.registerStudent(student3);

        ArrayList<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        boolean expected = true;
        boolean result = discreteMath.getRegisteredStudents().equals(students);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void calcStudentAverageTest_General() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);    // assignment1
        discreteMath.getAssignments().getFirst().getScores().set(1, 60);
        discreteMath.getAssignments().getFirst().getScores().set(2, 40);

        discreteMath.getAssignments().get(1).getScores().set(0, 80);        // assignment2
        discreteMath.getAssignments().get(1).getScores().set(1, 60);
        discreteMath.getAssignments().get(1).getScores().set(2, 40);

        discreteMath.getAssignments().get(2).getScores().set(0, 80);        // assignment3
        discreteMath.getAssignments().get(2).getScores().set(1, 60);
        discreteMath.getAssignments().get(2).getScores().set(2, 40);

        discreteMath.getAssignments().get(3).getScores().set(0, 80);        // finals
        discreteMath.getAssignments().get(3).getScores().set(1, 60);
        discreteMath.getAssignments().get(3).getScores().set(2, 40);

        int[] expected = {80, 60, 40};
        int[] result = discreteMath.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void calcStudentAverageTest_Edge_OneIsNull1() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);    // assignment1
        discreteMath.getAssignments().getFirst().getScores().set(1, 60);
        discreteMath.getAssignments().getFirst().getScores().set(2, null);

        discreteMath.getAssignments().get(1).getScores().set(0, 80);        // assignment2
        discreteMath.getAssignments().get(1).getScores().set(1, 60);
        discreteMath.getAssignments().get(1).getScores().set(2, null);

        discreteMath.getAssignments().get(2).getScores().set(0, 80);        // assignment3
        discreteMath.getAssignments().get(2).getScores().set(1, 60);
        discreteMath.getAssignments().get(2).getScores().set(2, null);

        discreteMath.getAssignments().get(3).getScores().set(0, 80);        // finals
        discreteMath.getAssignments().get(3).getScores().set(1, 60);
        discreteMath.getAssignments().get(3).getScores().set(2, null);

        int[] expected = {80, 60, 0};
        int[] result = discreteMath.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void calcStudentAverageTest_Edge_OneIsNull2() {
        discreteMath.getAssignments().getFirst().getScores().set(0, 80);    // assignment1
        discreteMath.getAssignments().getFirst().getScores().set(1, 60);
        discreteMath.getAssignments().getFirst().getScores().set(2, null);

        discreteMath.getAssignments().get(1).getScores().set(0, 80);        // assignment2
        discreteMath.getAssignments().get(1).getScores().set(1, 60);
        discreteMath.getAssignments().get(1).getScores().set(2, null);

        discreteMath.getAssignments().get(2).getScores().set(0, 80);        // assignment3
        discreteMath.getAssignments().get(2).getScores().set(1, 60);
        discreteMath.getAssignments().get(2).getScores().set(2, null);

        discreteMath.getAssignments().get(3).getScores().set(0, 80);        // finals
        discreteMath.getAssignments().get(3).getScores().set(1, 60);
        discreteMath.getAssignments().get(3).getScores().set(2, 100);

        int[] expected = {80, 60, 40};
        int[] result = discreteMath.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void addAssignmentTest_General() {
        discreteMath.addAssignment("Bonus Assignment", 10);

        Integer[] expected = {null, null, null};
        ArrayList<Integer> result = discreteMath.getAssignments().getLast().getScores();

        Assertions.assertArrayEquals(expected, result.toArray());
    }

    @Test
    void addAssignmentTest_Edge_Null() {
        boolean expected = false;
        boolean result = discreteMath.addAssignment(null, 10);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void addAssignmentTest_Edge_NegativeWeight() {
        boolean expected = false;
        boolean result = discreteMath.addAssignment("Bonus", -10);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void addAssignmentTest_Edge_BlankName() {
        boolean expected = false;
        boolean result = discreteMath.addAssignment("", 10);

        Assertions.assertEquals(expected, result);
    }
}
