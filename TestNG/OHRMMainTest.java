package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class OHRMMainTest extends OHRMBaseTest {

	
	
	@Test
	public void OHRMTest()
	{
		driver.findElement(By.id("txtUsername")).sendKeys("JOSHI");
		driver.findElement(By.id("txtPassword")).sendKeys("Nandu@7899");
		driver.findElement(By.id("btnLogin")).click();
	}
	@Test
	public void LogOut()
	{
		driver.findElement(By.id("txtUsername")).sendKeys("JOSHI");
		driver.findElement(By.id("txtPassword")).sendKeys("Nandu@7899");
		driver.findElement(By.id("btnLogin")).click();
		driver.findElement(By.id("welcome")).click();
		//driver.findElement(By.linkText("Logout")).click();
		By logOutProperty=By.linkText("Logout");
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(logOutProperty));
//		WebElement logout=driver.findElement(logOutProperty);
//		logout.click();
		FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver);
		wait.until(ExpectedConditions.visibilityOfElementLocated(logOutProperty));
		WebElement logout=driver.findElement(logOutProperty);
		logout.click();
		
	}
}
