package org.example;

public class Main {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();
        book.add("Петров", "11-22-33");
        book.add("Водкин", "33-44-55");
        book.add("Петров", "55-66-777");
        System.out.println(book.get("Петров"));
        System.out.println(book.get("Водкин"));
    }
}