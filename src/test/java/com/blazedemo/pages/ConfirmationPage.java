package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.blazedemo.utils.LogUtil;
import com.blazedemo.utils.WaitUtil;

public class ConfirmationPage {

	WebDriver driver;
	WaitUtil waitUtil;
	
	public ConfirmationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtil= new WaitUtil(driver);
	}
	
	public String getCurrentUrl() {
		 String url = "";

		    try {
		        url = driver.getCurrentUrl();
		        LogUtil.info("Current Page URL: " + url);
		    }
		    catch(Exception e) {
		        LogUtil.error("Unable to get current URL: " + e.getMessage());
		    }

		    return url;
		}
		
	}

