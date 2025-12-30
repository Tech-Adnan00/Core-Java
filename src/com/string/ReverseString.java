package com.string;

public class ReverseString {
    public static void main(String[] args) {

        String adnan = "My Name is Adnan ";

        String rev = "";

        for (int i = adnan.length() - 1; i >= 0; i--) {
            rev = rev + adnan.charAt(i);
        }

        System.out.println("Original String : " + adnan);
        System.out.println("Reversed String : " + rev);
    }
}
