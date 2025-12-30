package com.string;

public class WordwiseReverseString {
    public static void main(String[] args) {

        String adnan = "My Name is Adnan";

        // String ko words me tod do
        String[] words = adnan.split(" ");

        // Words ko reverse order me print karo
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}
