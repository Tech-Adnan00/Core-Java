package com.module;

import java.util.Base64;

class Detail {
    private String name;
    private String password;

    public Detail(String name, String password) {
        this.name = name;
        this.password = password;
    }

    // name aur password ko encode krega ka method                           
    public void encode() {
        name = Base64.getEncoder().encodeToString(name.getBytes());
        password = Base64.getEncoder().encodeToString(password.getBytes());
    }

    //  name and password ko decode krne ka method 
    public void decode() {
        name = new String(Base64.getDecoder().decode(name));
        password = new String(Base64.getDecoder().decode(password));
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Password: " + password);
    }
}

public class Encryption {
    public static void main(String[] args) {
      
        Detail det = new Detail("adnan", "Adnan@786");
        
        det.encode();
        System.out.println("Encoded Data");
        det.display();

        
        
        det.decode();
        System.out.println("\nDecoded Data");
        det.display();
    }
}

