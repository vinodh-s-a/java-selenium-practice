package com.selenium.demo;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
	
	public static void webControlMethods() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.casio.com/in/");
		
		driver.manage().window().maximize();
		
		@Nullable
		String firstWebsiteTitle = driver.getTitle();
		System.out.println("Website title: "+firstWebsiteTitle);
		
		@Nullable
		String firstWebsiteUrl = driver.getCurrentUrl();
		System.out.println("Website url: " +firstWebsiteUrl);
		
		driver.navigate().to("https://shop.timexindia.com/");
		
		@Nullable
		String secondWebsiteTitle = driver.getTitle();
		System.out.println("Website title after navigating to new site: "+secondWebsiteTitle);
		
		@Nullable
		String secondWebsiteUrl = driver.getCurrentUrl();
		System.out.println("Website url after navigating to new site: "+secondWebsiteUrl);
		
		driver.navigate().back();
		
//		driver.navigate().forward();
		
		@Nullable
		String firstWebsiteUrl2 = driver.getCurrentUrl();
		System.out.println("Website url after navigating back to first site: "+firstWebsiteUrl2);
		
		driver.navigate().refresh();
		
		driver.close();	
	}
	
	public static void main(String[] args) {
		webControlMethods();
	}

}
