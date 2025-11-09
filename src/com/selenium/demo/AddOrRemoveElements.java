package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddOrRemoveElements {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		WebElement addOrRemoveElementsOption = driver.findElement(By.partialLinkText("Add"));
		addOrRemoveElementsOption.click();
		
		WebElement addElementButton = driver.findElement(By.xpath("//button[.='Add Element']"));
		addElementButton.click();
		addElementButton.click();
		
		WebElement deleteButton = driver.findElement(By.xpath("//button[.='Delete']"));
		deleteButton.click();
		
		driver.quit();
		
		
		
		
	}

}
