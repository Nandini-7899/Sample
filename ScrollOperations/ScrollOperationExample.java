package com.ScrollOperations;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollOperationExample {

	public static void main(String[] args) throws InterruptedException {
ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
//		Thread.sleep(5000);
//		js.executeScript("window.scrollBy(0,1000)", " ");
		
//		WebElement contextProperty=driver.findElement(By.linkText("Dynamic Controls"));
//		js.executeScript("arguments[0].scrollIntoView();", contextProperty);
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	}

}
