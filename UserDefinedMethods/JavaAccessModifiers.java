package com.UserDefinedMethods;

public class JavaAccessModifiers {

	public void addition() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println("The value of c is:"+c);
	}
	public void substraction()
	{
		int a=10;
		int b=20;
		int c=a-b;
		System.out.println("The value of c is:"+c);	
	}
	
	public static void main(String[] args) {
		JavaAccessModifiers obj=new JavaAccessModifiers();
		obj.addition();
		obj.substraction();
		obj.multiplication();
		obj.division();
		
	}
	void multiplication()
	{
		int a=10;
		int b=20;
		int c=a*b;
		System.out.println("The value of c is:"+c);
	}
	protected void division()
	{
		int a=10;
		int b=20;
		int c=a/b;
		System.out.println("The value of c is:"+c);
	}
}
