package com.Constructor;

public class ExplicitConstructorExample {
public int i;
	public static void main(String[] args) {
		ExplicitConstructorExample obj=new ExplicitConstructorExample();
		//System.out.println(obj.i);
				
	}
	
	
	public  ExplicitConstructorExample()
	{
		i=20;
		System.out.println(i);
	}
	
	public ExplicitConstructorExample(int a)
	{
		i=a;
		System.out.println(a);
	}

}
