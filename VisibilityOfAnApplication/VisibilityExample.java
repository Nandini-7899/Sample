package com.VisibilityOfAnApplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();

		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();

		WebElement obj=driver.findElement(By.id("username"));
		boolean displayed=obj.isDisplayed();
		System.out.println(displayed);
		obj.sendKeys("Livetech");

		WebElement obj1=driver.findElement(By.id("password"));
		boolean enabled=obj1.isEnabled();
		System.out.println(enabled);
		obj1.sendKeys("Manual");

		WebElement obj2=	driver.findElement(By.id("rememberUn"));
		boolean selected=obj2.isSelected();
		System.out.println(selected);
		obj2.click();

		boolean select=obj2.isSelected();
		System.out.println(select);
	}

}
