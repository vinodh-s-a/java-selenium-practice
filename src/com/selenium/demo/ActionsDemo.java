package com.selenium.demo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {
	public static void mouseActions() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		
		WebElement doubleClickMeButton = driver.findElement(By.xpath("//button[contains(text(),'Double')]"));
		WebElement rightClickMeButton = driver.findElement(By.xpath("//button[contains(text(),'Right')] "));
		WebElement clickMeButton = driver.findElement(By.xpath("//button[(text()='Click Me')] "));
		
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("arguments[0].scrollIntoView();", doubleClickMeButton);
		
		Actions act = new Actions(driver);
		//doubleClick
		act.doubleClick(doubleClickMeButton).build().perform();
		//rightClick
		act.contextClick(rightClickMeButton).build().perform();
		//click
		act.click(clickMeButton).build().perform();
		
		driver.navigate().to("https://jqueryui.com/droppable/");
		//switching into frame
		driver.switchTo().frame(0);
		//dragAndDrop
		WebElement dragMeElement = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement dropMeElement = driver.findElement(By.xpath("//div[@id='droppable']"));
	
		act.dragAndDrop(dragMeElement, dropMeElement).perform();
		
		driver.navigate().to("https://www.flipkart.com/");
//		WebElement close = driver.findElement(By.xpath("//span[text()='✕']"));
//		close.click();
		
		WebElement beautyMenu = driver.findElement(By.xpath("//span[contains(text(),'Beauty')]"));
		//hovering
		act.moveToElement(beautyMenu).perform();
		WebElement booksMenu = driver.findElement(By.xpath("(//a[text()='Books'])[2]"));
		booksMenu.click();
	}
	
	
	public static void keyboardActions() throws AWTException {
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/");
		WebElement searchBox = driver.findElement(By.xpath("//input[contains(@title,'Search')]"));
//		searchBox.sendKeys("iphone17");
		searchBox.click();
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_I);
		r.keyPress(KeyEvent.VK_P);
		r.keyPress(KeyEvent.VK_H);
		r.keyPress(KeyEvent.VK_O);
		r.keyPress(KeyEvent.VK_N);
		r.keyPress(KeyEvent.VK_E);
		r.keyPress(KeyEvent.VK_SPACE);
		r.keyPress(KeyEvent.VK_1);
		r.keyPress(KeyEvent.VK_7);
		r.keyPress(KeyEvent.VK_ENTER);
	
	}
	
	public static void main(String[] args) throws AWTException {	
		mouseActions();
//		keyboardActions();
	}

}










