package com.selenium.demo;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class BrowserLaunch {
	
	public static void ecommerce() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	
	public static void bank() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.onlinesbi.sbi/");
	}
	
	public static void wristWatch() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.casio.com/in/");
	}
	
	public static void main(String[] args) {
		ecommerce();
		bank();
//		wristWatch();
		
	}

}
