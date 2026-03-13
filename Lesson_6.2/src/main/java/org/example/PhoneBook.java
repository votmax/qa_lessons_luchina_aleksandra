package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class PhoneBook {
    HashMap<String, ArrayList<String>> book = new HashMap<>();

    public ArrayList<String> get(String lastname) {
        return book.get(lastname);
    }
    public void add(String lastname, String phone) {
        ArrayList<String> phones = this.get(lastname);
        if (phones != null) {
            phones.add(phone);
        } else {
            book.put(lastname,new ArrayList<String>(Arrays.asList(phone)));
        }
    }
}
