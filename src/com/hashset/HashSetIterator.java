package com.hashset;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetIterator {
    public static void main(String[] args) {
		HashSet<String>  hash =new HashSet<String>();
		hash.add("kunal");
		hash.add("Adnan");
		hash.add("sameer");
		System.out.println(hash);
		
//		for(String name:hash) {
//			System.out.println(name);
//		}
		for (Iterator<String> sc=hash.iterator();sc.hasNext();) {
		   System.out.println(sc.next());	
		}
		
//		 System.out.println("Iterator of hashset");
//		Iterator<String> iterator = hash.iterator();
//		while (iterator.hasNext()) {
//			String string = (String) iterator.next();
//			System.out.println(string);
//		}
		
		
	}
}
