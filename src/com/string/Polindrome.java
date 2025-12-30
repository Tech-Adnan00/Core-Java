package com.string;

import java.util.Scanner;

public class Polindrome {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the string");
	String name=sc.nextLine();
   String	rev="";
   for(int i=name.length()-1;i>=0;i--) {
	   rev=rev+name.charAt(i);
   }
   if (rev.equalsIgnoreCase(name)) {
	   System.out.println("Palindrome String");

      }
   else {
	   System.out.println("Not Palindrome String");
}
	sc.close();
}

}

