package com.selenium.demo;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement searchOption = driver.findElement(By.id("twotabsearchtextbox"));
		
		boolean displayed = searchOption.isDisplayed();
		System.out.println(displayed);
		
		boolean selected = searchOption.isSelected();
		System.out.println(selected);
		
		boolean enabled = searchOption.isEnabled();
		
		if(enabled == true) {
			searchOption.sendKeys("spigen case for iphone 12");
		}
		else {
			System.out.println("Element is not enabled");
		}
		
		WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
		searchButton.click();
		
		WebElement logo = driver.findElement(By.name("submit.addToCart"));
		String text = logo.getText();
		System.out.println(text);
		
		String text2 = driver.findElement(By.linkText("Customer Service")).getText();
		System.out.println(text2);
		
		String attribute = driver.findElement(By.id("twotabsearchtextbox")).getAttribute("value");
		System.out.println(attribute);
		
		
		String attribute2 = driver.findElement(By.id("twotabsearchtextbox")).getAttribute("placeholder");
		System.out.println(attribute2);
		
		driver.quit();												
	}

}
