package com.LoopingStatements;

public class LoopsExample {

	public static void main(String[] args) {
		
		
		//For loop
		
//		for(int i=0;i<=5;i++)//0<=5//i+1=0+1
//		{
//			System.out.println(i);//0,1,2,3,4,5
//		}
		
//		for(int j=1;j<=5;j=j+2)
//		{
//			System.out.println(j);//1,3,5
//		}
		
//		for(int k=2;k<10;k=k+1)
//		{
//			System.out.println(k);//2,3,4,5,6,7,8,9,10
//		}
		
		//while loop
//		int k=2;
//		while(k>10)
//		{
//			System.out.println(k);
//			k=k+1;
//		}
		
		//Do while loop
		
//		int k=2;
//		do {
//			System.out.println(k);
//			k=k+1;
//			
//		}
//		while(k>10);

		//for each loop
		
		for(int week=1;week<=3;week++)
		{
			System.out.println("week:"+week);
			for(int day=1;day<=7;day++)
			{
				System.out.println("day:"+day);
			}
		}
	}

}
