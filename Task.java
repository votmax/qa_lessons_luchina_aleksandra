import java.util.Arrays;
public class Task {

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }
    
    public static void checkSumSign() {
        int a = 3, b = 4;
        if ((a + b) >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }


    public static void printColor() {
        int value = 7;
        if (value <= 0) {
             System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else if (value > 100) {
            System.out.println("Зеленый");
        }
    }

     public static void compareNumbers() {
        int a = 3, b = 4;
        if (a >= b)  {
             System.out.println("a >= b");
        } else if (a < b) {
             System.out.println("a < b");
              }
    }


    public static boolean com(int a, int b) {
        if (((a + b) > 9) && ((a + b) <= 20))  {
        return  true;
        } else  { return false;
        }
    }


    public static String come(int a) {
        if (a >= 0)  {
            return  "положительное";
        } else  {
            return "отрицательное";
        }
    }


    public static  boolean comes(int a) {
        if (a <= -1)  {
            return  true;
        } else  {
            return false;
        }
    }


    public static  void comez(int a, String red) {
        for (int i = 0; i<a; i++) {
        System.out.println(red);
        }
    }


    public static boolean iop (int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }

    public static void ioop () {
        int  [] nums = {0,0,0,0,1,0,1,0,1};
        for (int i=0; i<nums.length; i++) {
            if (nums[i] ==1) {nums[i]=0;} 
            else  {nums[i]=1;}
        }
        System.out.println(Arrays.toString(nums));
    }

    
    public static void pool() {
        int  [] nums = new int[100];
        for (int i=0; i<100; i++) {
            nums[i] = i+1;} 
            
        
        System.out.println(Arrays.toString(nums));
    }


    public static void pop() {
        int  [] nums = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i=0; i<nums.length; i++) {
            if (nums[i] <6) {nums[i]=nums[i]*2;} 
         
        }
        System.out.println(Arrays.toString(nums));
    }



    public static void top() {
        int  [] [] nums = new int [10] [10];
        for (int i=0; i<10; i++) {
            for (int f=0; f<10; f++) {
                nums [i] [f] = i+f;}
        }
        for (int i=0; i<10; i++) {
            for (int f=0; f<10; f++) {
                if (i==f || i==9-f) {nums[i][f]=1;}
            }
            
        }
        for (int i=0; i<10; i++) {
            System.out.println(Arrays.toString(nums[i]));
        }
    }



     public static int[] kok(int len, int initialValue) {
        int  [] nums = new int[len];
        for (int i=0; i<len; i++) {
            nums[i] = initialValue;}
        return nums; 
            
    }


    public static void main(String[] args) {
        printThreeWords(); 
        System.out.println();
        checkSumSign();
        System.out.println();
        printColor();
        System.out.println();
        compareNumbers();
        System.out.println(com(7, 10));
        System.out.println();
        System.out.println(come(10));
        System.out.println();
        System.out.println(comes(-7));
         System.out.println();
        comez(3, "asti");
        System.out.println();
        System.out.println(iop(2024)); 
        System.out.println(iop(1900)); 
        System.out.println(iop(2000)); 
        System.out.println();
        ioop();
        System.out.println();
        pool();
        System.out.println();
        pop();
        System.out.println();
        top();
        System.out.println(Arrays.toString(kok(5, 5)));
     }
}