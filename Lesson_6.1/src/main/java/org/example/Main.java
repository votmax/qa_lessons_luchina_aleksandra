package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Никита", 666, 1);
        ArrayList<Integer> g = new ArrayList<>(Arrays.asList(4,2,3,5,4,4,5));
        s.addGrades(g);
        s.addGrade(5);

        Student s2 = new Student("Петя", 911, 3);
        ArrayList<Integer> g2 = new ArrayList<>(Arrays.asList(3,3,3,3,2));
        s2.addGrades(g2);

        Student s3 = new Student("Вася", 929, 4);
        ArrayList<Integer> g3 = new ArrayList<>(Arrays.asList(3,3,3));
        s3.addGrades(g3);


        StudentManager students = new StudentManager();
        students.add(s);
        students.add(s2);
        students.add(s3);
        students.info();
        students.removeBadStudents();
        students.upStudents();
        students.info();

        ArrayList<Student> students2 = new ArrayList<>();
        students2.add(s);
        students2.add(s2);
        students2.add(s3);
        StudentManager.printStudents(students2,5);
        students.printStudents(2);
    }
}