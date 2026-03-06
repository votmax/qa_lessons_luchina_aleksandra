package org.example;

public class Figure implements OperationInterface{
    private double area;
    private double perimeter;
    private String fillColor;
    private String borderColor;

    public Figure() {
    }

    public void setFillColor(String color) {
        fillColor = color;
    }

    public void setBorderColor(String color) {
        borderColor = color;
    }

    public void setArea(double area){
        this.area = area;
    }

    public void setPerimeter(double perimeter){
        this.perimeter = perimeter;
    }

    public void getInfo() {
        System.out.println("Площадь: " + area);
        System.out.println("Периметр: " + perimeter);
        System.out.println("Цвет границы: " + borderColor);
        System.out.println("Цвет фона: " + fillColor);
    }
}
