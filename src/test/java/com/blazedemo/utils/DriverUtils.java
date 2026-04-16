package com.blazedemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverUtils {
	
	static WebDriver driver = null;
	
	public static WebDriver getDriver(String browser) {
		if(driver == null) {
			if(browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			else {
				System.out.println("please provide the correct browser name!");
			}
		}
		return driver;
	}
	
	
	public static void closeDriver() {
		if(driver!=null) {
			driver.quit();
			driver = null;
		}
	}
	

}
