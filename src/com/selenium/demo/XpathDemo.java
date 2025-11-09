package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myg.in/");
		driver.manage().window().maximize();
		
		//x-path using index
		WebElement myGSearchOption = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
		myGSearchOption.sendKeys("pixel 9");
		
		//using basic x-path
		WebElement myGSearchButton = driver.findElement(By.xpath("//button[@title='Search'] "));
		myGSearchButton.click();
		
		Thread.sleep(1000);
		
		driver.navigate().to("https://www.flipkart.com/");
		
		//x-path using contains
		WebElement flipkartSearchOption = driver.findElement(By.xpath("//input[contains(@placeholder,'for')]"));
		flipkartSearchOption.sendKeys("pixel 9");
		
		//using basic x-path
		WebElement flipkartSearchButton = driver.findElement(By.xpath("//button[@type='submit']"));
		flipkartSearchButton.click();
		
		Thread.sleep(1000);
		
		//x-path using contains, text and index
		WebElement pixel9Porcelain256Gb = driver.findElement(By.xpath("(//div[contains(text(),'Porcelain')] )[1] "));
		pixel9Porcelain256Gb.click();
		
		Thread.sleep(1000);
		
		//x-path using text and index
		String getPrice = driver.findElement(By.xpath("(//div[text()='₹64,999'])[1]")).getText();
		System.out.println("Price of Google Pixel 9 (Porcelain, 256 GB): "+getPrice);
		
		driver.quit();	
	}

}
