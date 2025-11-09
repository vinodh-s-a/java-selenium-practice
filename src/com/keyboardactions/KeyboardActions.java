package com.keyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		
		WebElement userName = driver.findElement(By.id("email"));
		
		Actions act = new Actions(driver);
		act.moveToElement(userName)
		.click()
		.keyDown(userName, Keys.SHIFT)
		.sendKeys(userName, "Vinodh S A")
		.keyUp(userName, Keys.SHIFT)
		.build()
		.perform();
		
		
		
		
		
		
	}

}
