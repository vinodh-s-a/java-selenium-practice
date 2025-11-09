package com.selenium.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TitanNavigation {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		try {
			
		driver.get("https://www.titan.co.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement menMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Men')]"))
        );
		
		Thread.sleep(2000);
		
		Actions actions = new Actions(driver);
        actions.moveToElement(menMenu).perform();
        
        Thread.sleep(2000);
        	
        WebElement newArrivals = wait.until(
        		ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'New Arrivals')]"))
        );
        
        Thread.sleep(2000); 
        
        newArrivals.click();
            
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		}catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			driver.quit();
		}
	}

}
