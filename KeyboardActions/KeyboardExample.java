package com.KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardExample {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();

		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
driver.findElement(By.id("userName")).sendKeys("Livetech");

driver.findElement(By.id("userEmail")).sendKeys("livetech123@gmail.com");

driver.findElement(By.id("currentAddress")).sendKeys("Ameerpet,Livetech");
JavascriptExecutor js=(JavascriptExecutor)driver;
//Thread.sleep(5000);
js.executeScript("window.scrollBy(0,400)", " ");

Actions action=new Actions(driver);
action.keyDown(Keys.CONTROL);
action.sendKeys("a");
action.keyUp(Keys.CONTROL);
action.perform();
action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();

WebElement permanentAddress=driver.findElement(By.id("permanentAddress"));
action.sendKeys(Keys.TAB).perform();
action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

	}

}
