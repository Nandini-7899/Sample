package com.OOPSConcepts;

public class MethodOverriding1 {
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		MethodOverriding1 obj=new MethodOverriding1();
		obj.add(30, 40);
		MethodOverriding obj1=new MethodOverriding();
		obj1.add(50, 90);
	}

}
