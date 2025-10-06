package com.MultipleWindowsAndTabs;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowsAndTabs {

	public static void main(String[] args) {
        ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.urbanladder.com/");
		driver.manage().window().maximize();
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.facebook.com");
		
		
		
		driver.close();

	}

}
