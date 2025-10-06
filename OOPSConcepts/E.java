package com.OOPSConcepts;

public class E extends D {

	public void selIDE()
	{
		System.out.println("Selenium WebDriver");
		System.out.println(x+y);
	}

	public static void main(String[] args) {

		E obj =new E();
		obj.selRC();
		obj.selWebDriver();
		obj.selIDE();
	}

}
