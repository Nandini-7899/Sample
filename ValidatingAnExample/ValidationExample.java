package com.ValidatingAnExample;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		String Expected_Title="online Shopping Site for mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		System.out.println(Expected_Title);
		
		
		String Actual_Title=driver.getTitle();
		System.out.println(Actual_Title);
		
		if(Actual_Title.equals(Expected_Title))
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
		
		if(Actual_Title.equalsIgnoreCase(Expected_Title))
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
		if(Actual_Title.contains(Expected_Title))
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
	}

}
