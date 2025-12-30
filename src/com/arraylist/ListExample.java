package com.arraylist;

import java.util.ArrayList;
import java.util.List;

public class ListExample {
	public void exist(List<String> neededlist) {
		for(String name:neededlist) {
			 if (name.contains("Abdul")) {
				System.out.println("name is exist ");
				return;
			     }
			 else {
				 System.out.println("not exist in list ");
				 return;
			     }
			 }
		   
	     }
public static void main(String[] args) {
	 List<String> name= new ArrayList<>();
	 name.add("Adnan");
	 name.add("shivam");
	 name.add("rayyan");
	 ListExample example=new ListExample();
	 example.exist(name);
}
}
