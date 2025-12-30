package com.string;

public class EqualMethod {
    public static void main(String[] args) {

       

        // String Literals (String Pool)
        String s1 = "Java";
        String s2 = "Java";
        String s5 = "Java";
        String s6 = "Java";
        String s7 = "Java";
        String s8 = "Java";

        // new keyword (Heap Memory)
        String s3 = new String("Java");
        String s4 = new String("Java");

        System.out.println("---- Java String : Using == operator ----");
        System.out.println("s1 == s2 : " + (s1 == s2));   // true
        System.out.println("s1 == s5 : " + (s1 == s5));   // true
        System.out.println("s2 == s6 : " + (s2 == s6));   // true
        System.out.println("s5 == s7 : " + (s5 == s7));   // true
        System.out.println("s7 == s8 : " + (s7 == s8));   // true

        System.out.println("s1 == s3 : " + (s1 == s3));   // false
        System.out.println("s3 == s4 : " + (s3 == s4));   // false

        System.out.println("\n---- Java String : Using equals() ----");
        System.out.println("s1.equals(s2) : " + s1.equals(s2)); // true
        System.out.println("s1.equals(s5) : " + s1.equals(s5)); // true
        System.out.println("s2.equals(s6) : " + s2.equals(s6)); // true
        System.out.println("s5.equals(s7) : " + s5.equals(s7)); // true
        System.out.println("s7.equals(s8) : " + s7.equals(s8)); // true

        System.out.println("s1.equals(s3) : " + s1.equals(s3)); // true
        System.out.println("s3.equals(s4) : " + s3.equals(s4)); // true


        /* ===============================
           PART 2: Adnan String Example
           =============================== */

        System.out.println("\n------------------------------");

        String a1 = "Adnan";
        String a2 = "Adnan";
        String a3 = new String("Adnan");
        String a4 = "adnan";

        System.out.println("---- Adnan String : equals() ----");
        System.out.println("a1 equals a2 : " + a1.equals(a2)); // true
        System.out.println("a1 equals a3 : " + a1.equals(a3)); // true
        System.out.println("a1 equals a4 : " + a1.equals(a4)); // false

        System.out.println("\n---- equalsIgnoreCase() ----");
        System.out.println("a1 equalsIgnoreCase a4 : " + a1.equalsIgnoreCase(a4)); // true
    }
}
