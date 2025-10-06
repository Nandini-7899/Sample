package com.MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.urbanladder.com/");
		driver.manage().window().maximize();
		
		WebElement explore=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/span"));
		//explore.click();
		Actions action=new Actions(driver);
		action.moveToElement(explore).build().perform();
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/div/div/ul/li[1]/ul/li[1]/a/span")).click();
	driver.navigate().back();
	
	}

}
