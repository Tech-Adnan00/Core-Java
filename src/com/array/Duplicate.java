package com.array;

public class Duplicate {
  public static void main(String[] args) {
	 int[] arr= {1,2,3,1,3,4,3,1};
	 
	 for (int i = 0; i < arr.length; i++) {           //i=1
		for (int j = i+1; j < arr.length; j++){     //j=2
			 if (arr[i]==arr[j]) {   
				                                  //  1==2  false increase value of j. 
				System.out.println(arr[i]);      // now j is 3. it compare again with condition
	                                            //i==3 again condition false 
				                               // increase the vaalue of j++ j=1
				                              // compare with cond..i==j condition is true
				break;                       // it goes inside the condition print 		                               // then it break or terminate
				
			}
		}
	}
}
}
