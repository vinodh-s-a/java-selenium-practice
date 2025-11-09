package com.selenium.demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {
	public static void alert() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/");
		
		WebElement workSpaceMenu = driver.findElement(By.xpath("//a[contains(text(),'Work-')]"));
		workSpaceMenu.click();
		
		WebElement alertmenu = driver.findElement(By.xpath("//a[text()=' Dialog '] "));
		alertmenu.click();
		
		//simple alert
		WebElement simpleAlert = driver.findElement(By.xpath("//button[text()='Simple Alert'] "));
		simpleAlert.click();
		
		Alert alert = driver.switchTo().alert();
		System.out.println("Simple alert popup text: "+alert.getText());
		alert.accept();
		
		//confirm alert
		WebElement confirmAlert = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]  "));
		confirmAlert.click();
		
		System.out.println("Confirm alert popup text: "+alert.getText());
		alert.dismiss();
		
		//prompt alert
		WebElement promptAlert = driver.findElement(By.xpath("//button[text()='Prompt Alert']"));
		promptAlert.click();
		
		alert.sendKeys("Vinodh S A");
		alert.accept();
		
		WebElement modernAlert = driver.findElement(By.xpath("//button[text()='Modern Alert']"));
		modernAlert.click();
		
		WebElement closeButton = driver.findElement(By.xpath("//button[@aria-label=\"close\"]"));
		closeButton.click();
		
		driver.quit();
	}
	public static void main(String[] args) {
		alert();
	}

}
