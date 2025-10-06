package com.TestNG;

import org.testng.annotations.Test;

public class GroupingTest {
@Test(groups="sanity")
	public void Test1()
	{
		System.out.println("sanity test is successfull");
	}
@Test(groups="regression")
public void Test2()
{
	System.out.println("regression test is successfull");
}

@Test(groups="sanity,regression")
public void Test3()
{
	System.out.println("Both sanity and regression test is successfull");
}	
	
}
