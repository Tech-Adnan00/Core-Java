package com.mathlogic;

public class CountOddAndEven {
	public static void main(String[] args) {
		 int Evencount=0;
		 int Oddcount=0;
		for(int i=1;i<=1000;i++)
		{
	if(i%2==0) 
			{
				Evencount++;
			}
			
			else {
				   Oddcount++;
			     }
		}
		System.out.println(Evencount);
		System.out.println(Oddcount);
	}
}
