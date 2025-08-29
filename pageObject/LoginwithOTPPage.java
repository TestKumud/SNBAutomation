package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginwithOTPPage {
	WebDriver driver;

    // Constructor
    public LoginwithOTPPage(WebDriver driver) {
        this.driver = driver;
    }
    
    
    //Locators
    
    private By otplogin = By.xpath("//a[normalize-space()='Login with OTP']");
    private By numberField = By.xpath("//input[@placeholder='Enter 10-digit number']");
    private By sendOTPBtn = By.xpath("//button[normalize-space()='Send OTP']");
    private By verifyBtn = By.xpath("//button[normalize-space()='Verify & Continue']");
    private By otpInputField = By.xpath("//input[@placeholder='Enter OTP']"); 
    private By resendOTPBtn  = By.xpath("//button[normalize-space()='Resend OTP']"); 
    private By changenumberField = By.xpath("//button[contains(text(),'← Change mobile number')]");
    
    
  //button[normalize-space()='Send OTP']
    
  //a[normalize-space()='Login with OTP']
  
    //ActionMethods
    public void clickLoginWithOTP()
    {
    	
    	driver.findElement(otplogin).click();
    }
    public void enterNumber()
    {
    	driver.findElement(numberField).sendKeys("7080987890");
    }
    
    public void getOTP()
    {
    	driver.findElement(sendOTPBtn).click();
    }
    
    public void verifyandcontinue() 
    {
    driver.findElement(verifyBtn).click();	
    }
    
    public void verifyOTP()
    {
    driver.findElement(otpInputField).sendKeys("1234");	
    }
    
    public void resendOTP()
    {
    	driver.findElement(resendOTPBtn).click();
    }
    
   public void changeNumber()
   {
	   driver.findElement(changenumberField).click();
   }
   public boolean isSendOTPButtonDisplayed() {
	// TODO Auto-generated method stub
	return false;
   }
    
   
}
