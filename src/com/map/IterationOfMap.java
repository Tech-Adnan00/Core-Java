package com.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set; 
public class IterationOfMap {
	public static void main(String[] args) {
		HashMap<Integer, String> hash=new HashMap<Integer, String>();
		hash.put(1, "adnan");
		hash.put(2, "adnan khan ");
		System.out.println(hash);
		
		   Set<Integer> st = hash.keySet();
		  Iterator<Integer> itr =st.iterator();
		  System.out.println("itration of key");
		   while(itr.hasNext()) {
			   System.err.println(itr.next());
		   }
		  
		   
	    Collection<String> values = hash.values();
	    Iterator<String> iterator = values.iterator();
	    while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	       
	    Set<Entry<Integer, String>> entrySet = hash.entrySet();
	    Iterator<Entry<Integer, String>> iterator2 = entrySet.iterator();
	    while (iterator2.hasNext()) {
	Map.Entry<Integer, String> entry = (Map.Entry<Integer, String>) iterator2
					.next();
System.out.println(entry);
	
	
		}	
	}
}

