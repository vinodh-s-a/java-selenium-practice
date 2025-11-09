package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkedInNavigation {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://in.linkedin.com/");
		driver.manage().window().maximize();
		
		WebElement signIn = driver.findElement(By.linkText("Sign in"));
		signIn.click();
		
		WebElement email = driver.findElement(By.id("username"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("123456789");
		
		WebElement logIn = driver.findElement(By.partialLinkText("Sign in"));
		logIn.click();
		
		driver.navigate().back();
		
		WebElement forgotPassword = driver.findElement(By.id("reset-password-button"));
		forgotPassword.click();
		
	}

}
