package com.string;
public class StringLogic {
   public static void main(String[] args) {
	  String name="  Adnan";
	  String city="Mumbai";
	  
	  System.out.println("Name="+name);
	  System.out.println("City="+city);
	  System.out.println("\n");
	// 1.length case 
	  System.out.println("1.length and Case change method \n");
	  System.out.println("length of name:" +name.length());
	  System.out.println("Uppercase:" +name.toUpperCase());
	  System.out.println("lowercase:"+city.toLowerCase());
	  System.out.println("trim:"+name.trim());
	  System.out.println("\n");
	  
	  
	  // 2.character Accessr
	  System.out.println("2.Characer index method \n");
	  
	  System.out.println("char at index"+name.charAt(3));
	  
	  System.out.println("equal to name:"+name.equals(name));
	  System.out.println("substtring  (0 to 3)"+name.substring(0,3));
	  String fullinfo=name.concat("from").concat(city);
	  System.out.println(fullinfo);
}
}
