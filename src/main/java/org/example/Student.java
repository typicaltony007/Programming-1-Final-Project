package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;

    public enum Gender {
        MALE, FEMALE
    }

    private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Adds a course to the student's course list
     * @param course The original course
     * @return Returns true if course is added successfully, false otherwise
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }                                           // crash protection

        registeredCourses.add(course);              // add course to student
        course.getRegisteredStudents().add(this);   // add student to course
        course.getFinalScores().add(null);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Drops a course from the student's course list
     * @param course The original course
     * @return Returns true if the course is dropped successfully, false otherwise
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }                                               // crash protection

        registeredCourses.remove(course);               // remove course from student
        course.getRegisteredStudents().remove(this); // remove student from course

        return true;
    }

    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", department=").append((department == null)? "N/A" : department.getDepartmentName());
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", address=").append(address);
        sb.append(", department=").append((department == null)? "N/A" : department.getDepartmentName());
        sb.append(", registeredCourses= [");
        for (Course course : registeredCourses) {
            sb.append(course.toSimplifiedString());
        }
        sb.append(']');
        sb.append('}');
        return sb.toString();
    }
}

