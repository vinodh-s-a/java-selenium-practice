package com.selenium.demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class JavaScriptExecutorDemo {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement soaElement = driver.findElement(By.linkText("Sell on Amazon"));
		//find element by scrolling down and click
		js.executeScript("arguments[0].scrollIntoView();", soaElement);
		js.executeScript("arguments[0].click();", soaElement);
		
		//refresh
		js.executeScript("history.go(0)");
		
		//getTitle
		String title =  js.executeScript("return document.title;").toString(); 
		System.out.println("Title: "+title);
		
		//getUrl
		String url = js.executeScript("return document.URL;").toString();
		System.out.println(url);
		
		//navigate
		js.executeScript("window.location = 'https://www.flipkart.com/'");
		
		//entireWebsiteText
		String entireWebsiteText = js.executeScript("return document.documentElement.innerText;").toString();
		System.out.println(entireWebsiteText);
		
		WebElement mostSearched = driver.findElement(By.linkText("Ganesh Chaturthi Sale"));
		//find element by scrolling down and get its text
		js.executeScript("arguments[0].scrollIntoView();", mostSearched);
		String text = js.executeScript("return arguments[0].innerHTML", mostSearched).toString();
		System.out.println(text);
		
		//click
		js.executeScript("arguments[0].click();", mostSearched);
		
		//passing value
//		js.executeScript("document.getElementByName('q').value='sale';");
		WebElement searchBox = driver.findElement(By.name("q"));
		js.executeScript("arguments[0].value = 'sale';", searchBox);
		
		
	
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\vinod\\eclipse-workspace\\GT\\Java\\SeleniumLearnings\\Images\\PassingValue.png");
		FileHandler.copy(source, destination);
		
		driver.quit();
	}

}
