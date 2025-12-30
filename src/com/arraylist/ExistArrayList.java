
 // . Check if a specific name exists in the ArrayList
package com.arraylist;

import java.util.Arrays;
import java.util.List;

public class ExistArrayList {
	public void checkIfNameExist(List<String> availableName) {
	    for (String namepresent : availableName) {
			//System.out.println(namepresent);
	    	if (namepresent.contains("Adnan")) {
	    		System.out.println("Exist name ");
			}
		}
	}
 public static void main(String[] args) {
	List<String> name=Arrays.asList("Adnan","Aftab","mehtab","rizwan","wahid");
	ExistArrayList obj=new ExistArrayList();
	obj.checkIfNameExist(name);
}
}
