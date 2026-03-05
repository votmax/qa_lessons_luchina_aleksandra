package org.example;

public class Animal {
    String name;

    static int count=0;
    int run_max_distance = 1000;
    public void run(int distance) {
        if (distance > run_max_distance) {
            System.out.println(name + " не смог пробежать " + distance + " м.");
        } else {
            System.out.println(name + " пробежал " + distance + " м.");
        }
    }
    int swim_max_distance = 1010;
    public void swim(int distance) {
        if (distance > swim_max_distance) {
            System.out.println(name + " не смог проплыть " + distance + " м.");
        } else {
            System.out.println(name + " проплыл " + distance + " м.");
        }
    }
    public static void show_count(){
        System.out.println("Количество животных " + count);
    }

    public Animal (String name) {
        this.name = name;
        count++;

    }

}
