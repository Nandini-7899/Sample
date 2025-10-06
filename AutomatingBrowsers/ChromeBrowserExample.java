package com.AutomatingBrowsers;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserExample {

	public static void main(String[] args) throws InterruptedException {
		
		//To launch the browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\BrowserDriverFiles\\chromedriver.exe");
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		//Thread.sleep(5000);
		driver.manage().window().maximize();
		
		String code=driver.getPageSource();
		System.out.println(code);
		
		String title=driver.getTitle();
		System.out.println("The title of the web page is:"+title);
		
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		driver.navigate().forward();
		Thread.sleep(5000);
		driver.navigate().refresh();
		
		//driver.close();
		
		driver.quit();

	}

}
