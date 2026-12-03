package org.example;

import java.util.ArrayList;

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

    /**
     * Adds a course to the student's course list
     * @param course The original course
     * @return Returns true if course is added successfully, false otherwise
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }


    }
}

