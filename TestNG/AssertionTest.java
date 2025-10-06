package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest {
@Test
	public void testAssertion()
	{
		
	int Actual = 0;
	int Expected=5;
	//Assert.assertEquals(Actual, Expected, "Both are equal");
	
	//Assert.assertTrue(Actual>2 , "Condiotion is true");
	
	//Assert.assertFalse(Actual>3, "Condition should be true");
	
	Assert.assertNull(Actual, "Object is not null");
	}
}
