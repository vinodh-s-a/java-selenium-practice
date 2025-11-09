package com.selenium.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumMiniProject {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://magento.softwaretestingboard.com/");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement signIn = driver.findElement(By.xpath("(//li[@data-label='or'])[1]"));
		signIn.click();
		
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("vinodsaayappan@gmail.com");
		
		WebElement password = driver.findElement(By.xpath("(//input[@id='pass'])[1]"));
		password.sendKeys("vinu@12345678");
		
		WebElement signInButton = driver.findElement(By.xpath("(//button[@id='send2'])[1]"));
		signInButton.click();
		
		WebElement menMenu = driver.findElement(By.xpath("(//a[@aria-haspopup='true'])[4]"));
		Actions act = new Actions(driver);
		act.moveToElement(menMenu).perform();
		
		WebElement topsMenu = driver.findElement(By.xpath("//a[@id='ui-id-17']"));
		act.moveToElement(topsMenu).perform();
		
		WebElement hoodiesMenu = driver.findElement(By.xpath("//a[@id='ui-id-20']  "));
		hoodiesMenu.click();
		
		WebElement sortBy = driver.findElement(By.xpath("(//select[@id='sorter'])[1]"));
		Select s = new Select(sortBy);
		s.selectByValue("price");
		
		WebElement material = driver.findElement(By.xpath("//div[text()='Material']"));
		material.click();
		
		WebElement hemp = driver.findElement(By.xpath("//a[contains(text(),'Hemp')]"));
		hemp.click();
		
		WebElement heroHoodieProduct = driver.findElement(By.xpath("//a[contains(text(),'Hero')]"));
		act.contextClick(heroHoodieProduct);
		
		Set<String> windowHandles = driver.getWindowHandles();
		
		List<String> list = new ArrayList<>(windowHandles);
		String childWindow = list.get(1);
		
		driver.switchTo().window(childWindow);
		
		WebElement hoodieSize = driver.findElement(By.xpath("//div[@id='option-label-size-143-item-166']"));
		hoodieSize.click();
		
		WebElement hoodieColor = driver.findElement(By.xpath("//div[@option-label='Green']"));
		hoodieColor.click();
		
		WebElement qty = driver.findElement(By.xpath("//input[@id='qty']"));
		qty.clear();
		qty.sendKeys("4");
		
		String parentWindow = list.get(0);
		
		driver.switchTo().window(parentWindow);
		
		WebElement clearAll = driver.findElement(By.xpath("//*[text()='Clear All']"));
		clearAll.click();
		
		WebElement size = driver.findElement(By.xpath("//div[contains(text(),'Size')]"));
		size.click();
		
		WebElement largeSize = driver.findElement(By.xpath("(//div[text()='L'])[13]"));
		largeSize.click();
		
		WebElement color = driver.findElement(By.xpath("//div[text()='Color']"));
		color.click();
		
		WebElement redColor = driver.findElement(By.xpath("(//div[@option-label='Red'])[8]"));
		redColor.click();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
