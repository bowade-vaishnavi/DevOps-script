package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.blazedemo.utils.LogUtil;
import com.blazedemo.utils.WaitUtil;

public class PurchasePage {
	WebDriver driver;
	WaitUtil waitUtil;
	
	public  PurchasePage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtil = new WaitUtil(driver);
		
		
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
	
	@FindBy(xpath ="//input[@id='inputName']")
	WebElement nameTextbox;
	

	@FindBy(xpath="//input[@id='address']")
	WebElement addressTextbox;

	@FindBy(xpath="//input[@id='city']")
	WebElement cityTextbox;

	@FindBy(xpath="//input[@id='state']")
	WebElement stateTextbox;

	@FindBy(xpath="//input[@id='zipCode']")
	WebElement zipTextbox;

	@FindBy(xpath="//input[@id='creditCardNumber']")
	WebElement cardNumberTextbox;

	@FindBy(xpath="//input[@id='creditCardMonth']")
	WebElement cardMonthTextbox;

	@FindBy(xpath="//input[@id='creditCardYear']")
	WebElement cardYearTextbox;

	@FindBy(xpath="//input[@id='nameOnCard']")
	WebElement nameOnCardTextbox;

	
	@FindBy(xpath="//input[@id='rememberMe']")
	WebElement rememberCheckbox;
	public boolean clickRememberMeCheckbox() {

	    if(waitUtil.waitForElementVisibility(rememberCheckbox)) {

	        if(!rememberCheckbox.isSelected()) {
	            rememberCheckbox.click();
	            LogUtil.info("Remember Me checkbox selected");
	        }

	        return true;
	    }

	    LogUtil.error("Remember Me checkbox not visible");
	    return false;
	}
	
	
	//element
	@FindBy(xpath="//select[@id='cardType']")
	WebElement cardTypeDropdown;
	//action


	public boolean fillPassengerDetails(String name, String address, String city,
	        String state, String zip, String cardType,
	        String cardNumber, String month, String year, String nameOnCard) {

	    if(waitUtil.waitForElementVisibility(nameTextbox)) {

	        nameTextbox.clear();
	        nameTextbox.sendKeys(name);

	        addressTextbox.clear();
	        addressTextbox.sendKeys(address);

	        cityTextbox.clear();
	        cityTextbox.sendKeys(city);

	        stateTextbox.clear();
	        stateTextbox.sendKeys(state);

	        zipTextbox.clear();
	        zipTextbox.sendKeys(zip);

	        // select card type
	        Select cardDropdown = new Select(cardTypeDropdown);
	        cardDropdown.selectByVisibleText(cardType);

	        cardNumberTextbox.clear();
	        cardNumberTextbox.sendKeys(cardNumber);

	        cardMonthTextbox.clear();
	        cardMonthTextbox.sendKeys(month);

	        cardYearTextbox.clear();
	        cardYearTextbox.sendKeys(year);

	        nameOnCardTextbox.clear();
	        nameOnCardTextbox.sendKeys(nameOnCard);
	        
	        clickRememberMeCheckbox();

	        

	        return true;
	    }

	    return false;
	}
	
	@FindBy(xpath="//input[@value='Purchase Flight']")
	WebElement purchaseButton;
	public boolean clickPurchaseFlight() {

	    if(waitUtil.waitForElementVisibility(purchaseButton)) {

	        purchaseButton.click();
	        LogUtil.info("Clicked on Purchase Flight button");

	        return true;
	    }

	    LogUtil.error("Purchase Flight button not visible");
	    return false;
	}
	
	
	//Enter passenger C payment info.

}
