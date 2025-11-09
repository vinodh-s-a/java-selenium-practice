package com.selenium.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class DropdownDemo {
	
	public static void singleDropdown() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/");
		
		WebElement workSpaceMenu = driver.findElement(By.xpath("(//a[@id='testing'])[1] "));
		workSpaceMenu.click();
		
		WebElement dropDownMenu = driver.findElement(By.xpath("//a[text()=' Drop-Down ']"));
		dropDownMenu.click();
		
		WebElement singleDropdownMenu = driver.findElement(By.xpath("//select[@id='fruits'] "));
		
		Select s = new Select(singleDropdownMenu);
		System.out.println("Is this dropdown multiple? " + s.isMultiple());
		s.selectByVisibleText("Mango");
		s.selectByIndex(3);
		
		List<WebElement> allOptions = s.getOptions();
		for(WebElement eachOption : allOptions)
			System.out.println("All the options: "+eachOption.getText());
		
		WebElement firstSelectedOption = s.getFirstSelectedOption();
		System.out.println("First selected option is: "+firstSelectedOption.getText());
		
		driver.quit();
		
	}
	public static void multipleDropdown() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/dropdowns");
		
		WebElement multipleDropdownMenu = driver.findElement(By.xpath("//select[@id='superheros']"));
		
		Select s = new Select(multipleDropdownMenu);
		s.selectByValue("sm");
		s.selectByValue("sg");
		s.selectByContainsVisibleText("Spider");
		s.selectByValue("bt");
		s.selectByIndex(1);
		s.selectByContainsVisibleText("Doctor");
		
		System.out.println("Is the dropdown multiple? "+ s.isMultiple());
		
		s.deSelectByContainsVisibleText("Doctor");
		
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
		for(WebElement eachOptions : allSelectedOptions)
			System.out.println("All selected options: "+eachOptions.getText());
		
		s.deselectAll();
		
		s.selectByValue("sm");
		
		List<WebElement> allSelectedOptions2 = s.getAllSelectedOptions();
		for(WebElement eachOptions : allSelectedOptions2)
			System.out.println("All selected options: "+eachOptions.getText());
		
		driver.quit();
	}
	
	public static void language() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/dropdowns");
		
		WebElement languageOptions = driver.findElement(By.xpath("//select[@id='lang']"));
		
		Select s = new Select(languageOptions);
		s.selectByVisibleText("C#");
		
		List<WebElement> options = s.getOptions();
		System.out.println("All options are: ");
		for(WebElement eachOptions : options)
			System.out.println(eachOptions.getText());
		
		driver.quit();
	}
	
	public static void country() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/dropdowns");
		
		WebElement countryOptions = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select s = new Select(countryOptions);
		s.selectByValue("India");
		
		WebElement firstSelectedOption = s.getFirstSelectedOption();
		System.out.println("Selected option is: "+firstSelectedOption.getText());
		
		driver.quit();
	}
	public static void main(String[] args) {
		
//		singleDropdown();
//		multipleDropdown();
		language();
		country();
	}

}
