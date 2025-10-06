package com.ClassExample;

public class Student {
	
	//datatype variablename=variablevalue;
	int sid;
	String sname;
	String scourse;
	int sfee;
	public void methodName1()
	{
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
	}
	public void methodName2()
	{
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
	}

	public static void main(String[] args) {
		
		Student obj=new Student();
		obj.sid=101;
		obj.sname="nandini";
		obj.scourse="java";
		obj.sfee=5000;
		obj.methodName1();
		Student obj1=new Student();
		obj1.sid=102;
		obj1.sname="nani";
		obj1.scourse="java course";
		obj1.sfee=50000;
		obj1.methodName2();
		

	}
	
	
	

}
