package org.example;

public class Dog extends Animal {
    int run_max_distance = 500;
    int swim_max_distance = 10;
    static int count=0;

    public Dog (String name) {
        super(name);
        super.run_max_distance = this.run_max_distance;
        super.swim_max_distance = this.swim_max_distance;
        count++;
    }
    public static void show_count() {
        System.out.println("Количество собак " + count);
    }
}
