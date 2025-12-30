package com.mathlogic;

import java.util.Scanner;

public class LoginSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter username");
		String username = sc.nextLine();

		System.out.println("Enter the password");
		String password = sc.nextLine();

		boolean hasLetter = false;
		boolean hasDigit = false;
		boolean hasSpecial = false;

		for (int i = 0; i < password.length(); i++) {
			char ch = password.charAt(i);

			if (Character.isLetter(ch)) {
				hasLetter = true; 
			} else if (Character.isDigit(ch)) {
				hasDigit = true; 
			} else {
				hasSpecial = true; 
			}
		}

		if (username.equals("Adnan") && password.equals("Adnan@786")) {
			System.out.println("Admin login Succesful");
			System.out.println("Open dashboard");
		}

		else if (username.equals("Shivam") && password.equals("Shivam@786")) {
			System.out.println("USer login ");

		} else {
			System.out.println("Access denied  Invalids");
		}

	}

}
