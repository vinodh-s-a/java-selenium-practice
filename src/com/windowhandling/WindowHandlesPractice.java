package com.windowhandling;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesPractice {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://letcode.in/window");
		
		WebElement multipleWindowsButton = driver.findElement(By.xpath("//button[contains(text(),'windows')]"));
		multipleWindowsButton.click();
		
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);
		
		List<String> list = new ArrayList<String>(windowHandles);
		
//		String parentWindow = list.get(0);
//		String childWindow1 = list.get(1);
//		String childWindow2 = list.get(2);
		
//		System.out.println(driver.switchTo().window(parentWindow).getTitle());
//		System.out.println(driver.switchTo().window(childWindow1).getTitle());
//		System.out.println(driver.switchTo().window(childWindow2).getTitle());
		
//		Thread.sleep(3000);	
//		driver.switchTo().window(childWindow1);

		Thread.sleep(3000);
		driver.switchTo().window(list.get(1));
		
		Thread.sleep(3000);
		WebElement simpleAlertButton = driver.findElement(By.xpath("//button[text()='Simple Alert']"));
		simpleAlertButton.click();
		
		
	}

}
