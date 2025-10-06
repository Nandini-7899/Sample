package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("alert1")).click();
		
		Alert alertText=driver.switchTo().alert();
		Thread.sleep(5000);
		//alertText.accept();
		//alertText.dismiss();
		String obj=alertText.getText();
		System.out.println(obj);
		alertText.sendKeys("Livetech");

	}

}
