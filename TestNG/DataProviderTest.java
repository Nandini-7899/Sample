package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

	@DataProvider(name="loginData")
	public Object[][] getdata(){
		
		return new Object[][] {
			
			{"JOSHI","Livetech"},
			{"Livetech","Nandu@7899"},
			{"Livetech","Testing"},
			{"JOSHI","Nandu@7899"},
			
			
			
		};
	}
	
	
	
	@Test(dataProvider="loginData")
	public void LoginTest(String username, String password)
	{
		
		System.out.println("Username:"+username+","+"Password is:"+password);
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.findElement(By.id("txtUsername")).sendKeys(username);
		driver.findElement(By.id("txtPassword")).sendKeys(password);
		driver.findElement(By.id("btnLogin")).click();
		
		
		
		
		
		
		
		
		
	}
}
