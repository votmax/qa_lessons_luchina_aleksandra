package org.example;

public class Cat extends Animal {
    int run_max_distance = 200;
    int swim_max_distance = 0;
    static int count=0;
    boolean satiety;
    int capacity = 10;

    public void eat_food(Miska m) {
        satiety=m.eat(capacity);
        System.out.println("Сытость " + name + " =  " + satiety);

    }

    public Cat (String name) {
        super(name);
        super.run_max_distance = this.run_max_distance;
        super.swim_max_distance = this.swim_max_distance;
        count++;
        this.satiety = false;
    }
    public static void show_count() {
        System.out.println("Количество кошек " + count);
    }

}
