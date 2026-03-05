package org.example;

public class Main {
    public static void main(String[] args) {
        Cat[] cats = new Cat[3];


        cats[0] = new Cat("Бабадук");
        cats[0].run(10000);
        cats[0].swim(9);

        cats[1] = new Cat("Бабочка");
        cats[1].run(100);
        cats[1].swim(18);

        cats[2] = new Cat("Бомбочка");
        cats[2].run(1);
        cats[2].swim(199);



        Dog d = new Dog("Дабадук");
        d.run(100);
        d.swim(9);

        Dog m = new Dog("Дадук");
        m.run(10);
        m.swim(1);


        Animal.show_count();
        Cat.show_count();
        Dog.show_count();

        Miska C = new Miska(10);
        C.fill(5);
        for (int i=0; i<3; i++) {
            cats[i].eat_food(C);
        }



    }
}