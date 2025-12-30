package com.array;
//
//
////public class SearchingArray {
////	public static void main(String[] args) {
////		int[] arr= {10,20,30,40,50};
////		int search=70;
////		boolean found=false;
////		for (int i = 0; i < arr.length; i++) {
////			 if (arr[i]==search){
////				System.out.println("element is found "+search);
////				found=true ;
////				break ;
////			}
////		}
////		if (!found) {
////			System.out.println("element not found"+search );
////		}
////	}
////
////}
//
//
////class SearchingArray{
////	public static void main(String[] args) {
////		int[] arr= {10,20,30,304,443,980};
////		int max=arr[0];
////	for (int i = 0; i < arr.length; i++) {
////		 if (arr[i]>max) {
////			max=arr[i];
////			
////		}
////	}
////	System.out.println(max);
////	}
////}
//
//
//class SearchingArray{
//	public static void main(String[] args) {
//		int[] arr= {10,2,3,53,468,54};
//		int min =arr[0];
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i]<min) {
//				min=arr[i];
//			
//		}
//		}
//			
//			
//			System.out.println(min);
//	}
//}SearchingArray
//
//
//class SearchingArray{
//	public static void main(String[] args) {
//		int arr[]= {1,2,3,4,5,6,67,8,9,15};
//	
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i]%2==0) {
//				System.out.println(arr[i]+"even");	
//			}
//			else if(arr[i]%2!=00) {
//				System.out.println(arr[i]+"odd");
//			}
//		}		
//	}
//}

//class SearchingArray{
//	public static void main(String[] args) {
//		int[] arr= {10,20,30,40,50,60,70,80};
//		
//		int sum=0;
//		for (int i = 0;  i< arr.length;i ++) {
//			sum=sum+arr[i];
//			
//		}
//		System.out.println(sum);
//	}
//}   




class SearchingArray{
	 static void shor(int arr[])
	 {
		 int temp=0;
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr.length-1; j++) {
				if (arr[j]>arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("show in short formm ");
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	 }
		
		

	
 

 
	 public static void main(String[] args) {
			int[] arr= {1,23,3,9,4,2,20};
//			SearchingArray obj=new SearchingArray();
//			obj.shor(arr);
			SearchingArray.shor(arr);
			
	 }
	  
}
			
 