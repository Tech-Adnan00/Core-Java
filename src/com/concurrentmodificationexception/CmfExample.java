package com.concurrentmodificationexception;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class CmfExample {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        for (String s : list) {
            if (s.equals("B")) {
                list.remove(s); 
            }
        }

        System.out.println(list);
    }
}
