package com.selenium.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingDemo {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/window");
		
		//getting parent window id
		String parentWindow = driver.getWindowHandle();
		System.out.println("Parent Window ID :"+parentWindow);
		
		//clicking homepage button
		WebElement homeButton = driver.findElement(By.id("home"));
		homeButton.click();
		
		//getting all active windows id
		Set<String> allActiveWindows = driver.getWindowHandles();
		System.out.println("All Active Windows ID: "+allActiveWindows);
		
		//converting set into list
		List<String> list = new ArrayList<String>(allActiveWindows);
		String childWindow = list.get(1);
		
		//getting child window title
		String childWindowTitle = driver.switchTo().window(childWindow).getTitle();
		System.out.println("Child Window Title: "+childWindowTitle);
		
		//closing child window
		driver.close();
		
		//switching back to parent window
		driver.switchTo().window(parentWindow);
		
		//clicking multiple window button
		WebElement multipleWindowsButton = driver.findElement(By.xpath("//button[text()='Muiltiple windows']"));
		multipleWindowsButton.click();
		
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);
		
		List<String> list2 = new ArrayList<String>(windowHandles);
		String parentWindow1 = list2.get(0);
		String childWindow1 = list2.get(1);
		String childWindow2 = list2.get(2);
		
		String parentWindow1Title = driver.switchTo().window(parentWindow1).getTitle();
		System.out.println("Parent Window Title:"+parentWindow1Title);
		
		String childWindow1Title = driver.switchTo().window(childWindow1).getTitle();
		System.out.println("Child Window 1 Title:"+childWindow1Title);
		
		String childWindow2Title = driver.switchTo().window(childWindow2).getTitle();
		System.out.println("Child Window 2 Title:"+childWindow2Title);
		
		driver.quit();
		
		
	}

}
