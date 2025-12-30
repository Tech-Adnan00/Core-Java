package com.serialization;

import java.io.*;
import java.util.Base64;

class User implements Serializable {
    String name;
    String password;

    public User(String name, String password) {
        this.name = name;
        this.password = password;
    }
}

public class OnlySerialization {
    public static void main(String[] args) {
        try {
            
            User user = new User("adnan", "Adnan@786");

           
            String encodedName = Base64.getEncoder().encodeToString(user.name.getBytes());
            String encodedPassword = Base64.getEncoder().encodeToString(user.password.getBytes());

            System.out.println("Encoded Data:");
            System.out.println("Name: " + encodedName);
            System.out.println("Password: " + encodedPassword);
//   Decode
            
            
            String decodedName = new String(Base64.getDecoder().decode(encodedName));
            String decodedPassword = new String(Base64.getDecoder().decode(encodedPassword));

            System.out.println("\nDecoded Data:");
            System.out.println("Name: " + decodedName);
            System.out.println("Password: " + decodedPassword);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

