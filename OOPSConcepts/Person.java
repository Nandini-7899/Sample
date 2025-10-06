package com.OOPSConcepts;

public class Person {

	String name="Livetech";
	int age=25;
	
	public void talk()
	{
		System.out.println("My name is:"+name);
		System.out.println("My age is:"+age);
	}
	
	public static void main(String[] args) {
		
		Person obj=new Person();
		obj.talk();
	}

}
