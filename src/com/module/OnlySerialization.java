package com.module;

import java.io.*;
import java.util.Base64;

class User implements Serializable {

   
    String password;

    public User( String password) {
       
        this.password = password;
    }
}

public class OnlySerialization {
    public static void main(String[] args) {
        try {
            
            User user = new User( "Adnan786");

            // Serialization
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(user);
            oos.close();

            String serializedData = Base64.getEncoder().encodeToString(bos.toByteArray());

            System.out.println("Serialized (Encrypted) Data: ");
            System.out.println(serializedData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
