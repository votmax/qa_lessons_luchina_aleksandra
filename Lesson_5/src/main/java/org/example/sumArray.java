package org.example;

public class sumArray{
    public static int sum(String[][] array)  throws MyArraySizeException,MyArrayDataException {
        int sum = 0;
        int size = 4;
        if (array.length != size) throw new MyArraySizeException();
        for (int i = 0; i<size; i++) {
            if (array[i].length != size) throw new MyArraySizeException();
        }

        for (int i=0; i<size; i++) {
            for (int j=0; j<size; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i,j);
                }
            }
        }
        return sum;
    }
}
