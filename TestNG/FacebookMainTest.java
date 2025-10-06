package com.TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class FacebookMainTest extends FacebookBaseTest {

	
	@Test
	public void FacebookLoginTest()
	{
	driver.findElement(By.id("email")).sendKeys("Livetech");
	
	driver.findElement(By.id("pass")).sendKeys("Livetech123@gmail.com");
	driver.findElement(By.name("login")).click();
	}
	
	
}
