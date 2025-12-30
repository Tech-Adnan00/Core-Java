// remove a name from ArrayList
package com.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReplaceArrayList {
	
	public void deleteElement(List<String> name) {
		if (name.contains("Sumathi")) {
			name.remove("Sumathi");
		}
		
		System.out.println("new name list");
		for (String newname : name) {
			System.out.println(newname);
		}
	}
	
	public static void main(String[] args) {
//		ArrayList<String> name=new ArrayList<String>();
//		name.add("Adnan");
//		name.add("Afil");
//		name.add("kunal");
		
		List <String> name =new ArrayList<String>(Arrays.asList("Sumathi",
				"Malathi", "Karthick", "Rajendiran", "Tamilselvi")) ; 
		
		ReplaceArrayList  obj=new ReplaceArrayList();
		obj.deleteElement(name);
		
	}

}
