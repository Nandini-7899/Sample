package com.UserDefinedMethods;

public class UDMExamples {
	public void methodName2()
	{
		System.out.println("Testing");
	}
	public void methodName3()
	{
		System.out.println("Manual");
	}

	public static void main(String[] args) {
		
		UDMExamples obj=new UDMExamples();
		obj.methodName1();
		obj.methodName2();
		obj.methodName3();
		obj.methodName4();
		obj.methodName4();
		obj.methodName2();
		obj.methodName1();
		JavaAccessModifiers obj1=new JavaAccessModifiers();
		obj1.addition();
		obj1.division();
		obj1.multiplication();
		obj1.substraction();
	}

	public void methodName1()
	{
		System.out.println("Automation");
	}
	public void methodName4()
	{
	System.out.println("Java");
	}
	
}
