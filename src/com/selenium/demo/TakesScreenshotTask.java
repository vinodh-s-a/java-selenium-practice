package com.selenium.demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenshotTask {
	public static void main(String[] args) throws IOException, InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	
		WebElement mobilesOption = driver.findElement(By.linkText("Mobiles"));
		
		String mobilesOptionText = mobilesOption.getText();
		System.out.println(mobilesOptionText);
		
		mobilesOption.click();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\vinod\\eclipse-workspace\\GT\\Java\\SeleniumLearnings\\Images\\AmazonMobilesPage.png");
		FileHandler.copy(source, destination);
		
		driver.navigate().back();
		
		WebElement signInDropDown = driver.findElement(By.xpath("//button[@aria-label='Expand Account and Lists']"));
		signInDropDown.click();
		
		WebElement signInButton = driver.findElement(By.xpath("//span[@class='nav-action-inner'] "));
		
		String signInButtonText = signInButton.getText();
		System.out.println(signInButtonText);
		
		signInButton.click();
		
		TakesScreenshot ts1 = (TakesScreenshot) driver;
		File source1 = ts1.getScreenshotAs(OutputType.FILE);
		File destination1 = new File("C:\\Users\\vinod\\eclipse-workspace\\GT\\Java\\SeleniumLearnings\\Images\\AmazonSignInPage.png");
		FileHandler.copy(source1, destination1);
		
		WebElement email = driver.findElement(By.id("ap_email_login"));
		email.sendKeys("8608884580");
		
		WebElement continueButton = driver.findElement(By.xpath("//input[@class='a-button-input']"));
		continueButton.click();
		
		WebElement password = driver.findElement(By.id("ap_password"));
		password.sendKeys("123456789");
		
		TakesScreenshot ts2 = (TakesScreenshot) driver;
		File source2 = ts2.getScreenshotAs(OutputType.FILE);
		File destination2 = new File("C:\\Users\\vinod\\eclipse-workspace\\GT\\Java\\SeleniumLearnings\\Images\\AmazonPassword.png");
		FileHandler.copy(source2, destination2);
		
		driver.navigate().to("https://www.flipkart.com/");
		
		Thread.sleep(1000);
		
		WebElement minutesElementText = driver.findElement(By.xpath("//span[text()='Minutes'] "));
		System.out.println(minutesElementText.getText());
		
		WebElement furnitureElementText = driver.findElement(By.xpath("//span[text()='Furniture']"));
		System.out.println(furnitureElementText.getText());
		
		WebElement groceryElementText = driver.findElement(By.xpath("//span[text()='Grocery']"));
		System.out.println(groceryElementText.getText());
		
		Thread.sleep(1000);
		
		minutesElementText.click();
		
		Thread.sleep(5000);
		
		TakesScreenshot ts3 = (TakesScreenshot) driver;
		File source3 = ts3.getScreenshotAs(OutputType.FILE);
		File destination3 = new File("C:\\Users\\vinod\\eclipse-workspace\\GT\\Java\\SeleniumLearnings\\Images\\FlipkartMintuesPage.png");
		FileHandler.copy(source3, destination3);
		
		driver.quit();
		}

}
