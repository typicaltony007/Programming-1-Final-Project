package org.example;

public class Main {
    static void main() {
        Department math = new Department("math");
        Course discreteMath = new Course("discrete math", 2, math);

        Address address1 = new Address(123, "Main1", "Montreal", Address.Province.QC, "d08d7d");
        Address address2 = new Address(321, "Main2", "Montreal", Address.Province.QC, "g3g9v1");
        Address address3 = new Address(132, "Main3", "Montreal", Address.Province.QC, "v7a6s5");

        Student student1 = new Student("John1 Doe1", Student.Gender.MALE, address1, math);
        Student student2 = new Student("Jane2 Doe2", Student.Gender.FEMALE, address1, math);
        Student student3 = new Student("Ellen3 Joe3", Student.Gender.FEMALE, address1, math);

        student1.registerCourse(discreteMath);
        student2.registerCourse(discreteMath);
        student3.registerCourse(discreteMath);

        discreteMath.addAssignment("Assignment1", 20);
        discreteMath.addAssignment("Assignment2", 20);
        discreteMath.addAssignment("Assignment3", 20);
        discreteMath.addAssignment("Final", 40);

        for (Assignment assignment : discreteMath.getAssignments()) {
            assignment.generateRandomScore();
        }

        discreteMath.displayScores();

        System.out.println(discreteMath.getAssignments().toString());
    }
}
