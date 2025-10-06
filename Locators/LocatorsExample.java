package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.id("email")).sendKeys("livetech");
		
		//driver.findElement(By.name("email")).sendKeys("Nandini");
		
//		WebElement name=driver.findElement(By.name("email"));
//		name.sendKeys("naveena");
		
//		String userName="Testing";
//		By user=By.name("email");
//		WebElement user1=driver.findElement(user);
//		user1.sendKeys(userName);

		WebElement pass=driver.findElement(By.className("inputtext"));
		pass.sendKeys("Manual");
		
		List<WebElement>links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
//		WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
//		forgot.click();
		
//		WebElement forgot=driver.findElement(By.partialLinkText("Forgotten"));
//		forgot.click();
		
//		WebElement password=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[2]/div/input"));
//		password.sendKeys("Automation");
		
//		WebElement passWord=driver.findElement(By.xpath("//*[@id=\"pass\"]"));
//		passWord.sendKeys("Testing Tools");
		
//		WebElement pass1=driver.findElement(By.xpath("//input[@id='pass']"));
//		pass1.sendKeys("Institute");
		
//		WebElement pass2=driver.findElement(By.cssSelector("#pass"));
//		pass2.sendKeys("Live");
		WebElement pass1=driver.findElement(By.cssSelector("input[id='pass']"));
	pass1.sendKeys("Institute");
	
	driver.findElement(By.name("login")).click();
	}

}
