package org.example;

import java.util.Arrays;
import java.util.ArrayList;

public class Student {
    private String name;
    private int group;
    private int course;
    private ArrayList<Integer> grades = new ArrayList<>();
    private float avg_grade = 0;

    public Student(String name, int group, int course) {
        this.name = name;
        this.group = group;
        this.course = course;
    }

    public Student(String name, int group, int course, ArrayList<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new ArrayList<>(grades);
        avg_grade = calcAvgGrade();
    }

    public void addGrade(Integer grade) {
        grades.add(grade);
        avg_grade = calcAvgGrade();
    }

    public void addGrades(ArrayList<Integer> grades) {
        this.grades.addAll(grades);
        avg_grade = calcAvgGrade();
    }

    public void info() {
        System.out.println("Имя: " + name);
        System.out.println("Группа: " + group);
        System.out.println("Курс: " + course);
        System.out.println("Оценки: " + grades);
        System.out.println("Средняя оценка: " + avg_grade);
    }

    public float getAvgGrade() {
        return avg_grade;
    }

    private float calcAvgGrade() {
        Integer sum = 0;
        for (int i=0; i < grades.size(); i++) {
            sum += grades.get(i);
        }
        return (float)sum/grades.size();

    }

    public void up() {
        if (avg_grade >= 3.0) course++;
    }

    public int getCourse() {
        return this.course;
    }

    public String getName() {
        return this.name;
    }
}
