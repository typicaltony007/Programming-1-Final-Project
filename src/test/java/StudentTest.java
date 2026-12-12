import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class StudentTest {
    @Test
    void registerCourseTest_General1() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department math = new Department("math");
        Student student = new Student("asdf", Student.Gender.MALE, address, math);
        Course discreteMath = new Course("discrete math", 2, math);

        student.registerCourse(discreteMath);

        boolean expected = true;
        boolean result = discreteMath.getRegisteredStudents().contains(student) && student.getRegisteredCourses().contains(discreteMath);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerCourseTest_General2() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department physics = new Department("physics");
        Student student = new Student("asdf", Student.Gender.MALE, address, physics);
        Course mechanics = new Course("discrete math", 2, physics);

        student.registerCourse(mechanics);

        boolean expected = true;
        boolean result = mechanics.getRegisteredStudents().contains(student) && student.getRegisteredCourses().contains(mechanics);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerCourseTest_Edge1_CourseNull() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department math = new Department("math");
        Student student = new Student("asdf", Student.Gender.MALE, address, math);
        Course discreteMath = null;

        student.registerCourse(discreteMath);

        boolean expected = false;
        boolean result = student.getRegisteredCourses().contains(discreteMath);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerCourseTest_Edge2_CourseAlreadyExists() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department math = new Department("math");
        Student student = new Student("asdf", Student.Gender.MALE, address, math);
        Course discreteMath = new Course("discrete math", 2, math);

        student.registerCourse(discreteMath);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(discreteMath);

        student.registerCourse(discreteMath);

        boolean expected = true;
        boolean result = student.getRegisteredCourses().equals(courses);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void dropCourseTest_General1() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department math = new Department("math");
        Student student = new Student("asdf", Student.Gender.MALE, address, math);
        Course discreteMath = new Course("discrete math", 2, math);

        student.registerCourse(discreteMath);
        student.dropCourse(discreteMath);

        boolean expected = false;
        boolean result = discreteMath.getRegisteredStudents().contains(student) && student.getRegisteredCourses().contains(discreteMath);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void dropCourseTest_General2() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department physics = new Department("physics");
        Student student = new Student("asdf", Student.Gender.MALE, address, physics);
        Course mechanics = new Course("discrete math", 2, physics);

        student.registerCourse(mechanics);
        student.dropCourse(mechanics);

        boolean expected = false;
        boolean result = mechanics.getRegisteredStudents().contains(student) && student.getRegisteredCourses().contains(mechanics);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void dropCourseTest_Edge_CourseNull() {
        Address address = new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d");
        Department math = new Department("math");
        Student student = new Student("asdf", Student.Gender.MALE, address, math);
        Course discreteMath = null;

        student.registerCourse(discreteMath);
        student.dropCourse(discreteMath);

        boolean expected = false;
        boolean result = student.getRegisteredCourses().contains(discreteMath);

        Assertions.assertEquals(expected, result);
    }
}
