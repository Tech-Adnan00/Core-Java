package com.module;

class Data {
     String name;
     String password;

    
    public Data(String name, String password) {
        this.name = name;
        this.password = password;
    }
    
    public void encode() {
        name = shiftString(name, 1);
        password = shiftString(password, 1);
    }

    public void decode() {
       name = shiftString(name, -1);
        password = shiftString(password, -1);
    }

    String shiftString(String str, int shift) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            sb.append((char)(c + shift));
        }
        return sb.toString();
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Password: " + password);
    }
}

public class Passwordchange {
    public static void main(String[] args) {
        Data user = new Data("adnan", "Adnan@786");

       
        user.encode();
        System.out.println("Encoded Data:");
        user.display();

       
        user.decode();
        System.out.println("\nDecoded Data:");
        user.display();
    }
}

