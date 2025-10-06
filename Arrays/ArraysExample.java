package com.Arrays;

public class ArraysExample {

	public static void main(String[] args) {
		
	//Datatype variablename[]=new datatype[size];
		
		int array1[]=new int[4];
		
		array1[0]=10;
		array1[1]=60;
		array1[2]=80;
		array1[3]=70;
		
		
		System.out.println(array1[0]);
		System.out.println(array1[1]);
		System.out.println(array1[2]);
		System.out.println(array1[3]);
	
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(array1[i]);
		}
		
	}

}
