package com.Arrays;

public class ObjectArrayExample {

	public static void main(String[] args) {
		
		//Object ArrayName[]=new Object[];
		Object array1[]=new Object[4];
		
		array1[0]=20;
		array1[1]=20.6;
		array1[2]='L';
		array1[3]="Automation";
		
		for(int i=0;i<array1.length;i++)
		{
			System.out.println(array1[i]);
		}
		
		for(Object index:array1)
		{
			System.out.println(index);
		}

	}

}
