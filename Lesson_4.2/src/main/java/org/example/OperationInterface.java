package org.example;

public interface OperationInterface {
    double PI = Math.PI;
    void setArea(double area);
    void setPerimeter(double perimeter);
    default void calc(double r) {
        setArea(PI * r * r);
        setPerimeter(2 * PI * r);
    }
    default void calc(double a, double b) {
        setArea(a*b);
        setPerimeter((a + b)*2);
    }
    default void calc(double a, double b, double c) {
        double p = (a + b + c) / 2;
        setArea(Math.sqrt(p * (p - a) * (p - b) * (p - c)));
        setPerimeter(a+b+c);
    }
    void getInfo();
}
