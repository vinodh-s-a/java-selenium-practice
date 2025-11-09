package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/frame");
		
		driver.switchTo().frame(0);
//		driver.switchTo().frame("firstFr");
		
		WebElement firstName = driver.findElement(By.xpath("//input[@placeholder='Enter name']"));
		firstName.sendKeys("Vinodh");
		
		WebElement lastName = driver.findElement(By.xpath("//input[@name='lname']"));
		lastName.sendKeys("S A");
		
		driver.switchTo().frame(1);
//		WebElement innerFrame = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
//		driver.switchTo().frame(innerFrame);
		
		WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("vinodhayappan@gmail.com");
		
		driver.switchTo().defaultContent();
//		driver.switchTo().parentFrame();
//		driver.switchTo().parentFrame();
		
		WebElement coursesMenu = driver.findElement(By.xpath("(//a[contains(text(),'Courses')])[1]"));
		coursesMenu.click();
	}

}
