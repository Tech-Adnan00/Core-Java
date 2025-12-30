
package com.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Map1 {
      public static <E> void main(String[] args) {
		HashMap<Integer, String>hash=new HashMap<Integer, String>();
		 hash.put(1,"Adnan");
		 hash.put(2,"Sharuk");
		 hash.put(4, "Shivam");
		 hash.put(1, "Altamas");
		 hash.put(3, "Altamas");
		 
		 System.out.println(hash);
		 
		 System.out.println(hash.size());
		 System.out.println(hash.isEmpty());
		 System.out.println(hash.containsKey(5));
		 System.out.println(hash.containsValue("Adnan"));
		 System.out.println(hash.get(1));
		 
		 
		 Set<Integer> sk=hash.keySet();
		Iterator<Integer>itr=sk.iterator();
		  while (itr.hasNext()) {
		  System.out.println(itr.next()); 
		}
		 
		  
		   Collection<String> v= hash.values();
		   Iterator<String>itr1=(Iterator<String>)v.iterator();
		   while (itr1.hasNext()) {
		  System.out.println(itr1.next()); 
		}
		 
		  Set<Map.Entry<Integer,String>> ent=hash.entrySet();
		       Iterator<Map.Entry<Integer, String>> itr2=ent.iterator();
		       while(itr2.hasNext() ){
		    	     Map.Entry<Integer, String>ett=itr2.next();
		    	     System.out.println(ett);
		    	     
		    	     System.out.println(ett.getKey());
		    	     System.out.println(ett.getValue());
		    	 
		       }
		       
		 
	}
}
