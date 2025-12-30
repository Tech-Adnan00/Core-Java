package com.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArraylistExample {

    // Method jo names add karke List return karta hai
    public List<String> addName() {

        ArrayList<String> namelist = new ArrayList<>();

        namelist.add("Adnan");
        namelist.add("Moiez");
        namelist.add("Aftab");
        namelist.add("Mohammad Adnan");

        return namelist;
    }

    public static void main(String[] args) {

        ArraylistExample obj = new ArraylistExample();

        List<String> Name = obj.addName();

        Iterator<String> iterator = Name.iterator();

        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
    }
}
