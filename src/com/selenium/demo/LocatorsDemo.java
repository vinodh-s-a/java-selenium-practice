package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		try{
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			
			String title = driver.getTitle();
			System.out.println("Title: "+title);
			
			String currentUrl = driver.getCurrentUrl();
			System.out.println("Url: "+currentUrl);
			
			Thread.sleep(5000);
			
			WebElement email = driver.findElement(By.id("email"));
			email.clear();
			email.sendKeys("vinodhayappan@gmail.com");
			
			WebElement password = driver.findElement(By.name("pass"));
			password.clear();
			password.sendKeys("123456789");
			
			Thread.sleep(3000);
			
			WebElement forgottenPassword = driver.findElement(By.linkText("Forgotten password?"));
			forgottenPassword.click();
			
			driver.navigate().back();
			
			WebElement createNewAccount = driver.findElement(By.linkText("Create new account"));
			createNewAccount.click();
			
			driver.navigate().back();
			
			WebElement login = driver.findElement(By.name("login"));
			login.click();
				
		}catch(Exception e){	
			e.printStackTrace();	
		}finally {
			driver.quit();	
		}
		
	}

}
