package com.hashtable;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashTableItrator {
 public static void main(String[] args) {
	
	 Hashtable<Integer,String > table=new Hashtable<>();
	 
	 table.put(1, "Adnan");
	 table.put(2, "kunal");
	 table.put(3, "moiez");
	 System.out.println(table);
	           Set<Entry<Integer, String>> entrySet = table.entrySet();
	           Iterator<Entry<Integer, String>> iterator = entrySet.iterator();
	           
	           while(iterator.hasNext()) {
	        	   System.out.println(iterator.next());
	           }
	           
	           Collection<String> values = table.values();
	                                
	                  
	 
	
	 
}
}
