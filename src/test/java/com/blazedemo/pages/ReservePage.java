package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.blazedemo.utils.LogUtil;
import com.blazedemo.utils.WaitUtil;

public class ReservePage {
	WebDriver driver;
	WaitUtil waitUtil;
	
	public ReservePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtil= new WaitUtil(driver);
	}
	//Choose a flight
	
	@FindBy (xpath= ("/html/body/div[2]/h3"))
		WebElement headerElement;
	
public String getHeaderText() {
		
		String actHeaderText = "";
		Boolean flag = waitUtil.waitForElementVisibility(headerElement);
		
		if(flag == true) {
			actHeaderText = headerElement.getText();
		}
		 
		return actHeaderText;
	}
	
	@FindBy (xpath=("//table/tbody/tr[3]/td"))
	WebElement chooseFlight;
	
	public boolean clickChooseFlight() {

	    boolean flag = waitUtil.waitForElementVisibility(chooseFlight);

	    if(flag) {

	        chooseFlight.click();

	        LogUtil.info("Clicked on Choose Flight button");

	        return true;
	    }
	    else {

	        LogUtil.error("Choose Flight button not visible");

	        return false;
	    }
	}
}
