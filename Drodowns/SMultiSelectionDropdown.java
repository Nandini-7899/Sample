package com.Drodowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SMultiSelectionDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement ide=driver.findElement(By.id("ide"));
		
		Select ideName=new Select(ide);
		
		List<WebElement>ideNameOptions=ideName.getOptions();
		
//		int courseNameOptionCount=courseNameOptions.size();
//		System.out.println(courseNameOptionCount);

		System.out.println(ideNameOptions.size());
		
		for(int i=0;i<ideNameOptions.size();i++)
		{
			System.out.println(ideNameOptions.get(i).getText());
		}
		
		for(WebElement option:ideNameOptions)
		{
			System.out.println("The Options is:"+option.getText());
			
		}
		ideName.selectByIndex(0);
		Thread.sleep(5000);
		
		ideName.selectByValue("nb");
		Thread.sleep(5000);
		ideName.selectByVisibleText("IntelliJ IDEA");
		
		WebElement optionCount=ideName.getFirstSelectedOption();
		System.out.println(optionCount.getText());
		
		List<WebElement>alloptions=ideName.getAllSelectedOptions();
		for(WebElement index:alloptions)
		{
			System.out.println(index.getText());
		}
		
		Thread.sleep(5000);
//		ideName.deselectByIndex(0);
//		ideName.deselectByValue("nb");
//		ideName.deselectByVisibleText("IntelliJ IDEA");
		ideName.deselectAll();
	}

}
