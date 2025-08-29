package test;
/*
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
*/
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import base.baseClass;
import pageObject.LoginwithOTPPage;

@Listeners(utilities.ExtentReportManager.class)

public class LoginwithOTPTest extends baseClass 
{

	@Test
	
	public void LoginwithOTP() throws InterruptedException
	
	{
		
		
		
	LoginwithOTPPage lp=new LoginwithOTPPage(driver);
	lp.clickLoginWithOTP();
	Thread.sleep(3000);
	lp.enterNumber();
	Thread.sleep(3000);
	lp.getOTP();
	Thread.sleep(3000);
	lp.verifyandcontinue();
	
	/*//For validation of register user 
    // 1. Wait until user email element is visible
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement enterNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter 10-digit number']")));

    // 2. // If it's inside input box, use:
    String actualValue = enterNumber.getAttribute("value");
    // If it's inside input box, use:
    

    
    // 3. Assertion
    Assert.assertEquals(actualValue, "7080987891", "User not found. Please check your mobile number.!");
   */
	/*
	
	//1. Wait until user email element is visible
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement enterNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter 10-digit number']")));

	
	// 2. Get the actual mobile number text
    String actualMobileNumber = enterNumber.getText().trim();

    // 3. Expected mobile number (hardcoded for validation)
    String expectedMobileNumber = "9876543210";   // <-- put your number here

    // 4. Hard assertion
    Assert.assertEquals(actualMobileNumber, expectedMobileNumber,
            "Mobile number does not match after login!");
	*/
	
	}
}
