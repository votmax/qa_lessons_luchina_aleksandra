package org.example;
import java.util.Arrays;
// Напишите метод, на вход которого подаётся двумерный строковый массив размером 4х4. При подаче массива другого размера необходимо бросить исключение MyArraySizeException.
//
//Далее метод должен пройтись по всем элементам массива, преобразовать в int и просуммировать.
// Если в каком-то элементе массива преобразование не удалось (например, в ячейке лежит символ или текст вместо числа),
// должно быть брошено исключение MyArrayDataException с детализацией, в какой именно ячейке лежат неверные данные.
//
//В методе main() вызвать полученный метод, обработать возможные исключения MyArraySizeException и MyArrayDataException и вывести результат расчета.
//
//Напишите код для генерации и поимки ArrayIndexOutOfBoundsException.
public class Main {
    public static void main(String[] args) {
        String[][] array = new String[4][4];
        for (int i=0; i<4; i++) {
            for (int j=0; j<4; j++) {
                array[i][j] = Integer.toString(i+j);
            }
        }



        // Валидная операция
        try {
            System.out.println(Arrays.deepToString(array));
            System.out.println("Сумма элементов: " + sumArray.sum(array));
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Выход из программы");
        }
        System.out.println();

        // проверка переполнения массива
        try {
            String[][] array2 = new String[4][5];
            for (int i=0; i<4; i++) {
                for (int j=0; j<5; j++) {
                    array2[i][j] = Integer.toString(i+j);
                }
            }
            System.out.println(Arrays.deepToString(array2));
            System.out.println(sumArray.sum(array2));
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Выход из программы");
        }
        System.out.println();

        // проверка неправильного значения элемента
        try {
            array[1][2] = "a";
            System.out.println(Arrays.deepToString(array));
            System.out.println(sumArray.sum(array));
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Выход из программы");
        }
        System.out.println();

        // поимка ArrayIndexOutOfBoundsException
        String[][] array3 = new String[4][4];
        try {
            for (int i=0; i<4; i++) {
                for (int j=0; j<5; j++) {
                    array3[i][j] = Integer.toString(i+j);
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: вышли за пределы массива");
            System.out.println("Выход из программы");
        }
    }
}