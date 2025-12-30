package com.string;

public class StingTrimSplit {

	public static void main(String[] args) {
String str="  python programming language ";
       str=str.trim();
       String a[]=str.split(" ",2);
       for (int i = 0; i< a.length; i++) {
			System.out.println(a[i]);
		}
       
             // or
//       for(String ch:a) {
//    	   System.out.println(ch);
//       }   
    
   }
}


