package org.example;

public class Miska {
    int max_size = 50;
    int current_food = 0;
    public void fill(int food) {
        if (current_food+food > max_size) {
            this.current_food = this.max_size;
            System.out.println("Миска максимально заполнена " + this.max_size);
        } else {
            this.current_food = this.current_food+food;
            System.out.println("Миска наполнена на " + this.current_food);
        }
    }
    public boolean eat(int food) {
        if (current_food-food >= 0) {
            this.current_food = this.current_food-food;
            System.out.println("Количество еды в миске " + this.current_food);
            return true;
        }
        return false;
    }
    public Miska(int current_food){
      if (current_food>this.max_size){
          current_food = this.max_size;
          System.out.println("Миска максимально заполнена " + this.max_size);
      }
      else {
          this.current_food = current_food;
      }
    }
}
