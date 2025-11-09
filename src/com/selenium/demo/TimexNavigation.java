package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimexNavigation {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		try {
		driver.get("https://shop.timexindia.com/");
		driver.manage().window().maximize();
		
		WebElement watchMenu = driver.findElement(By.linkText("Watches"));
		watchMenu.click();
		
		WebElement analogMenu = driver.findElement(By.linkText("Analog"));
		analogMenu.click();
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
