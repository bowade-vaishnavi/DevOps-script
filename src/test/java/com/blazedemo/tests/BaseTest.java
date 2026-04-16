package com.blazedemo.tests;

import java.time.Duration;
import org.testng.ITestResult;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.blazedemo.utils.DriverUtils;
import com.blazedemo.utils.LogUtil;
import com.blazedemo.utils.ScreenshotUtil;

public class BaseTest {
WebDriver driver;
	
	@BeforeMethod
	public void driverIntialization() {
		LogUtil.info("Open the browser");
		driver = DriverUtils.getDriver("chrome");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		LogUtil.info("Open the URL");
		driver.get("https://blazedemo.com/");
	}
	
	@AfterMethod
	public void closeBrowser(ITestResult result) {
	    if (ITestResult.FAILURE == result.getStatus()) {
	        System.out.println("Test failed - capturing screenshot");
	        ScreenshotUtil.captureScreenshot(driver, result.getName());
	    }

	    LogUtil.info("Close the browser");
	    DriverUtils.closeDriver();
	}

}
