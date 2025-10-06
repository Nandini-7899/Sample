package com.Exception;

public class ExceptionExample {

	public static void main(String[] args) {
		int a=9;
		int b=0;
		int c;
//	 c=a/b;
//	 System.out.println(c);//9/0=false

		try {
			c=a/b;	
		}
		catch(ArithmeticException ae)
		{
			System.out.println(ae.toString());
		}
		System.out.println("progam executed");
	
//		finally
//		{
//			System.out.println("program terminated");
//		}
	

}}
