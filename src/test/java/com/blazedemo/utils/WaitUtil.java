package com.blazedemo.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {
	WebDriverWait wait;

	public  WaitUtil(WebDriver driver) {

		 wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	}

	public Boolean waitForElementVisibility(WebElement element) {

		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			return true;
		} 
		catch (Exception e) {

			LogUtil.error("Exception :" + e.getLocalizedMessage());
			return false;
		}

		

	}

}
