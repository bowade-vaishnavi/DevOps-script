package com.blazedemo.tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;
import com.blazedemo.utils.DriverUtils;
import com.blazedemo.utils.LogUtil;

import org.testng.annotations.DataProvider;
public class FlightBookingTest extends BaseTest {
	
	
	@DataProvider(name="passengerData")
	public Object[][] getPassengerData() {

	    return new Object[][] {

	        {"Demo User1", "ABC Road Pune", "Pune", "MH", "411001",
	         "Visa", "4111111111111111", "12", "2026", "Demo User1"},

	        {"Demo User2", "XYZ Road Mumbai", "Mumbai", "MH", "400001",
	         "American Express", "378282246310005", "10", "2027", "Demo User2"},

	        {"Demo User3", "Test Road Delhi", "Delhi", "DL", "110001",
	         "Diner's Club", "30569309025904", "08", "2028", "Demo User3"}
	    };
	}
	
	@Test(dataProvider="passengerData",groups = {"functional"})
	public void TC03_end2endeFlowTestCase(String name, String address, String city,
	        String state, String zip, String cardType,
	        String cardNumber, String month, String year, String nameOnCard) {
		
		LogUtil.info("Verify the Home page header");
		HomePage homePage = new HomePage(driver);
		String actHeaderText = homePage.getHeaderText();
		Assert.assertEquals(actHeaderText, "Welcome to the Simple Travel Agency!");
		
		LogUtil.info("Verify the Home page title");
		String actTitle = homePage.getTitle();
		Assert.assertEquals(actTitle.trim(), "BlazeDemo");
		
		LogUtil.info("Verify the Home page URL");
		String currURL = homePage.getURL();
		Assert.assertEquals(currURL, "https://blazedemo.com/");
		
		LogUtil.info("Choose your departure city");
		homePage.selectDepartureCity("Boston");
		
		LogUtil.info("Choose your destination city");
		homePage.selectDestinationCity("New York");
		
		homePage.clickFindFlightBtn();
		
		//--------------------------------------------------------------------------------------------------------
		ReservePage reservePage = new ReservePage(driver);
		LogUtil.info("Verify the confirmation page header text");
		String actReservePageHeader = reservePage.getHeaderText();
		Assert.assertEquals(actReservePageHeader,"Flights from Boston to New York:");
		reservePage.clickChooseFlight();
		
		
		//---------------------------------------------------------------------------------------------------------------
		LogUtil.info("Verify the purchase page URL");
		
		PurchasePage purchasePage = new PurchasePage(driver);
		
		String PurchasePageURL = purchasePage.getCurrentUrl();
		Assert.assertEquals(PurchasePageURL, "https://blazedemo.com/purchase.php");
		
		LogUtil.info("Fill passenger information using DataProvider");

		purchasePage.fillPassengerDetails(
		        name,
		        address,
		        city,
		        state,
		        zip,
		        cardType,
		        cardNumber,
		        month,
		        year,
		        nameOnCard
		);
		purchasePage.clickPurchaseFlight();
		
		//----------------------------------------------------------------------------------------------------------------------------------------
		LogUtil.info("Verify the confirmation page header text");
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String ConfirmationPageURL = confirmationPage.getCurrentUrl();
		Assert.assertEquals(ConfirmationPageURL, "https://blazedemo.com/confirmation.php");
		
	} 
	
	@Test(groups = {"Negative"})
	public void TC05_blankCreditCard_TestCase() {
		HomePage homePage = new HomePage(driver);
		
		LogUtil.info("Choose your departure city");
		homePage.selectDepartureCity("Boston");
		
		LogUtil.info("Choose your destination city");
		homePage.selectDestinationCity("New York");
		
		homePage.clickFindFlightBtn();
		
		ReservePage reservePage = new ReservePage(driver);
		reservePage.clickChooseFlight();
		
		PurchasePage purchasePage = new PurchasePage(driver);
		
		purchasePage.fillPassengerDetails(
		        "Test user",
		        "sdfg road",
		        "pune",
		        "MH",
		        "124587",
		        "Diner's Club",
		        "",
		        "09",
		        "2029",
		        "Test User"
		);
		purchasePage.clickPurchaseFlight();
		
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String ConfirmationPageURL = confirmationPage.getCurrentUrl();
		Assert.assertNotEquals(ConfirmationPageURL, "https://blazedemo.com/confirmation.php","Booking should NOT proceed with blank credit card");
		
	}
	
	@Test(groups = {"Negative"})
	public void TC06_non_numericCardDetails() {
		
		HomePage homePage = new HomePage(driver);
		LogUtil.info("Choose your departure city");
		homePage.selectDepartureCity("Boston");
		
		LogUtil.info("Choose your destination city");
		homePage.selectDestinationCity("New York");
		
		homePage.clickFindFlightBtn();
		
		ReservePage reservePage = new ReservePage(driver);
		reservePage.clickChooseFlight();
		
		PurchasePage purchasePage = new PurchasePage(driver);
		
		purchasePage.fillPassengerDetails(
				"Test user",
		        "sdfg road",
		        "pune",
		        "MH",
		        "124587",
		        "Diner's Club",
		        "ABCFDE12547",
		        "09",
		        "2029",
		        "Test User"
				);
		
		purchasePage.clickPurchaseFlight();
		
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		
		String ConfirmationPageURL = confirmationPage.getCurrentUrl();
		Assert.assertNotEquals(ConfirmationPageURL,"https://blazedemo.com/confirmation.php","Booking should NOT proceed with non-numeric credit card details" );
		
	}
	
	@Test(groups = {"Negative"})
	public void TC08_RequiredFieldsBlank() {

	    HomePage homePage = new HomePage(driver);
	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("New York");
	    homePage.clickFindFlightBtn();

	    ReservePage reservePage = new ReservePage(driver);
	    reservePage.clickChooseFlight();

	    PurchasePage purchasePage = new PurchasePage(driver);

	    purchasePage.fillPassengerDetails(
	            "",        
	            "",
	            "",
	            "",
	            "",
	            "Visa",
	            "",
	            "12",
	            "2030",
	            ""
	    );

	    purchasePage.clickPurchaseFlight();

	    String currentURL = driver.getCurrentUrl();
	    Assert.assertNotEquals(currentURL, "https://blazedemo.com/confirmation.php","Booking should NOT proceed with blank fields");
	}
	
	@Test(groups = {"Negative"})
	public void TC07_SameDepartureAndDestination() {

	    HomePage homePage = new HomePage(driver);

	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("Boston");  

	    homePage.clickFindFlightBtn();

	    String currentURL = driver.getCurrentUrl();

	    
	    Assert.assertNotEquals(currentURL, "https://blazedemo.com/reserve.php", "Booking should not proceed when departure and destination are same");
	}
	
	@Test(groups = {"smoke"})
	public void TC01_verifyHomePageLoads() {

	    HomePage homePage = new HomePage(driver);

	    Assert.assertEquals(homePage.getTitle(), "BlazeDemo");
	    Assert.assertTrue(homePage.getHeaderText()
	            .contains("Welcome to the Simple Travel Agency!"));
	}
	
	@Test(groups = {"functional"})
	public void TC02_searchFlightsWithValidCities() {

	    HomePage homePage = new HomePage(driver);
	    homePage.selectDepartureCity("Boston");
	    homePage.selectDestinationCity("New York");
	    homePage.clickFindFlightBtn();

	    ReservePage reservePage = new ReservePage(driver);

	    Assert.assertTrue(reservePage.getHeaderText()
	            .contains("Flights from Boston to New York"));
	}
}
