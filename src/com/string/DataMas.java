package com.string;

public class DataMas {
	public static void main(String[] args) {
		String number="1234567891123455467";
		String str[]=number.split("");
		for (int i = 0;  i< str.length; i++) {
			if(i<str.length-4) {
				System.out.print("X");
			}
			else {
				System.out.print(str[i]);
	    	}
		}
	}
}
