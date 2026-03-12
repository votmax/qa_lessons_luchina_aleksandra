package org.example;

public class MyArrayDataException extends NumberFormatException {
    public MyArrayDataException(int i, int j) {
        System.out.println("Ошибка: в ячейке [" + i + "," + j + "] лежат неверные данные");
    }
}