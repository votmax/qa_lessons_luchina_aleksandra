package org.example;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void add(Student student) {
        students.add(student);
    }

    public void removeBadStudents() {
        students.removeIf(s -> s.getAvgGrade() < 3.0);
        System.out.println("Студенты с плохим средним баллом удалены");
        System.out.println();
    }

    public void upStudents() {
        for (int i=0; i<students.size(); i++) {
            students.get(i).up();
        }
        System.out.println("Студенты с хорошим баллом повышены");
        System.out.println();
    }

    public void info() {
        for (int i=0; i<students.size(); i++){
            students.get(i).info();
            System.out.println();
        }
    }

    public void printStudents(int course) {
        printStudents(students, course);
    }

    public static void printStudents(ArrayList<Student> s, int course) {
        System.out.println("Студенты " + course + "го курса:");
        for (int i=0; i<s.size(); i++){
            if (s.get(i).getCourse() == course) System.out.println("- " + s.get(i).getName());
        }
        System.out.println();
    }
}
