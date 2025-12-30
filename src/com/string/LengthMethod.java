package com.string;

import java.util.Scanner;

public class LengthMethod {
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String name = sc.nextLine();   

		
		if (name.length()==0) {
			System.out.println("String is empty");
		}
		else if (name.length()>11){
			System.out.println("place is long :"+name.length());
	
			}
		else  {
			System.out.println("name lenght : "+name.length());
		}	
		
		
		
		
		
	}

}
