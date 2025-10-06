package com.DecisionMakingStatements;

public class IfExample {

	public static void main(String[] args) {
		
//		int a=20;
//		int b=10;
//		int c=15;
		
		//If 
//		if(a>b)
//		{
//			System.out.println("true");
//		}
		
		//If Else
		
//		if(a<b)
//		{
//			System.out.println("true");
//		}
//		else
//		{
//			System.out.println("false");
//		}
		
		//if else if
		
//		if((a>b)&&(a>c))
//		{
//			System.out.println("The value of a is greater than b and c");
//		}
//		else
//			if(b>c)
//			{
//				System.out.println("The value of b is greater than a and c");
//			}
//			else
//			{
//				System.out.println("The value of c is greater than a and b");
//			}
		
		//Nested If
		
//		if(a>b)//20>10
//		{
//			System.out.println("manual");
//			if(b>c)//10>15//t
//			{
//				System.out.println("Automation");
//			}
		//}
		
		//switch
		
		int weekday=9;
		switch(weekday)
		{
		case 1:
			System.out.println("sunday");
			break;
		case 2:
			System.out.println("monday");
			break;
		case 3:
			System.out.println("Tueday");
			break;
		case 4:
			System.out.println("wednesday");
			break;
		case 5:
			System.out.println("thursday");
			break;
		case 6:
			System.out.println("friday");
			break;
		case 7:
			System.out.println("saturday");
			break;
		case 8:
			default:
			System.out.println("the above is not matching");
			break;
		}

	}

}
