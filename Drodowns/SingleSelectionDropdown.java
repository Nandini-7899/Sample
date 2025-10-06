package com.Drodowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement course=driver.findElement(By.id("course"));
		
		Select courseName=new Select(course);
		
		List<WebElement>courseNameOptions=courseName.getOptions();
		
//		int courseNameOptionCount=courseNameOptions.size();
//		System.out.println(courseNameOptionCount);

		System.out.println(courseNameOptions.size());
		
		for(int i=0;i<courseNameOptions.size();i++)
		{
			System.out.println(courseNameOptions.get(i).getText());
		}
		
		for(WebElement option:courseNameOptions)
		{
			System.out.println("The Options is:"+option.getText());
			
		}
		courseName.selectByIndex(0);
		Thread.sleep(5000);
		
		courseName.selectByValue("js");
		Thread.sleep(5000);
		courseName.selectByVisibleText("Dot Net");
		
		WebElement optionCount=courseName.getFirstSelectedOption();
		System.out.println(optionCount.getText());
		
		List<WebElement>alloptions=courseName.getAllSelectedOptions();
		for(WebElement index:alloptions)
		{
			System.out.println(index.getText());
		}
		
		
		//courseName.deselectByIndex(0);
		//courseName.deselectByValue("js");
		//courseName.deselectByVisibleText("Dot Net");
		courseName.deselectAll();
	}

}
