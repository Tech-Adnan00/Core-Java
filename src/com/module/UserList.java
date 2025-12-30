package com.module;

import java.util.ArrayList;
import java.util.Scanner;

class DuplicateElementException extends Exception{
	public DuplicateElementException(String message) {
		super(message);
	}
}

public class UserList {
	private ArrayList<String>user=new ArrayList<String>();
	
	public void addUser(String name) throws DuplicateElementException {
		if (user.contains(name)) {
			throw new DuplicateElementException(" Exception user already Exist");
		}
		user.add(name);
		System.out.println("User Added   : "+name);
	}
public static void main(String[] args) {
	 UserList userList = new UserList();
	 Scanner sc= new Scanner(System.in);
	 System.out.println("Enter the user length");
	 int n=sc.nextInt();
	 sc.nextLine();
	 for (int i = 0; i <n; i++) {
		  System.out.println("Enter the name ");
		  String person=sc.nextLine();
	
     try {
         userList.addUser(person);
        ; 
     } catch (DuplicateElementException e) {
         System.out.println( e.getMessage());
     }
	 }
	 
}
}
