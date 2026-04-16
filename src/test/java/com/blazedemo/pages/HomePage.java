package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.blazedemo.utils.LogUtil;
import com.blazedemo.utils.WaitUtil;

public class HomePage {
	
	WebDriver driver;
	WaitUtil waitUtil;
	// select cities , click "flight booking"
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtil = new WaitUtil(driver);
		
	}
	
	
	//String actHeader = driver.findElement(By.tagName("h1")).getText();
	

	//elements
	
	@FindBy (xpath = "//h1[text()='Welcome to the Simple Travel Agency!']")
	WebElement headerElement;
	
	
	// actions
	public String getHeaderText() {
		
		String actHeaderText = "";
		Boolean flag = waitUtil.waitForElementVisibility(headerElement);
		
		if(flag == true) {
			actHeaderText = headerElement.getText();
		}
		 
		return actHeaderText;
	}
	
	public String getTitle() {
		return driver.getTitle();
	}
	
	public String getURL() {
		return driver.getCurrentUrl();
	}
	
	
	@FindBy (xpath=("//select[@name=\"fromPort\"]"))
	WebElement departureCityDropdown;
	
	public boolean selectDepartureCity(String city) {

	    boolean flag = waitUtil.waitForElementVisibility(departureCityDropdown);

	    if(flag) {

	        new Select(departureCityDropdown).selectByValue(city);

	        LogUtil.info("Selected departure city: " + city);

	        return true;
	    }

	    LogUtil.error("Departure dropdown not visible");

	    return false;
	}
	
	@FindBy (xpath=("//select[@name=\"toPort\"]"))
		WebElement destinationCityDropdown;
	
	public boolean selectDestinationCity(String city) {

	    boolean flag = waitUtil.waitForElementVisibility(destinationCityDropdown);

	    if(flag) {

	        Select destinationDropdown = new Select(destinationCityDropdown);
	        destinationDropdown.selectByValue(city);

	        LogUtil.info("Destination city selected: " + city);

	        return true;
	    }
	    else {

	        LogUtil.error("Destination city dropdown not visible");

	        return false;
	    }
	}
	
	@FindBy (xpath=("//input[@value='Find Flights']"))
		WebElement findFlightButton;
	
	public boolean clickFindFlightBtn() {

	    boolean flag = waitUtil.waitForElementVisibility(findFlightButton);

	    if(flag) {

	        findFlightButton.click();

	        LogUtil.info("Clicked on Find Flights button");

	        return true;
	    }
	    else {

	        LogUtil.error("Find Flights button is not visible");

	        return false;
	    }
	}
}
