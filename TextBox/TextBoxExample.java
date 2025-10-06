package com.TextBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBoxExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("email")).sendKeys("Livetech");
//		WebElement password=driver.findElement(By.id("pass"));
//		password.sendKeys("Live");
		
		WebElement password=driver.findElement(By.id("pass"));
		Thread.sleep(5000);
		password.clear();
		password.sendKeys("Manual");
		
	}

}
