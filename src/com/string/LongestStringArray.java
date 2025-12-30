package com.string;

public class LongestStringArray {
  public static void main(String[] args) {
	String[] name= {"Adnan","Moiez","Abu bakar","Shivam yadav"};
	String longest=name[0];
	
	for (int i = 0; i < name.length; i++) {
		  if (name[i].length() > longest.length()) {
              longest = name[i];
          }
      }
  System.out.println("Longest String: " + longest );
  System.out.println(" (Length: " + longest.length() + ")");
}
}
