package org.example;

public class Main {
    public static void main(String[] args) {
        Figure circle = new Figure();
        circle.setFillColor("red");
        circle.setBorderColor("black");
        circle.calc(5.1);
        circle.getInfo();
        System.out.println();

        Figure rectangle = new Figure();
        rectangle.setFillColor("blue");
        rectangle.setBorderColor("red");
        rectangle.calc(5.5,10);
        rectangle.getInfo();
        System.out.println();

        Figure triangle = new Figure();
        rectangle.setFillColor("green");
        rectangle.setBorderColor("gray");
        rectangle.calc(11,5, 10.5);
        rectangle.getInfo();
    }
}