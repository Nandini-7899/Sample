package com.Arrays;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		//datatype arrayname[][]=new datatype[][];
		
		String array1[][]=new String[2][2];//00,01,10,11,20,02,22,12,21 - 0,1,2,3
		
		array1[0][0]="Hyderabad";
		array1[0][1]="Ameerpet";
		array1[1][0]="Livetech";
		array1[1][1]="Manual Testing";
		
		System.out.println(array1[0][0]);
		System.out.println(array1[0][1]);
		System.out.println(array1[1][0]);
		System.out.println(array1[1][1]);
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.println(array1[i][j]);
			}
		}
		
	}

}
