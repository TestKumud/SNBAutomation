package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgetPasswordPage {
	  WebDriver driver;

	    // Constructor
	    public ForgetPasswordPage(WebDriver driver) 
	    {
	        this.driver = driver;
	    }
	    
	    //Forget password Locators
	  //a[normalize-space()='Forgot password?']
	    
	    By ForgetPassword= By.xpath("//a[normalize-space()='Forgot password?']");
	    By EmailAddress= By.xpath("//input[@placeholder='your.email@example.com']");
	    By GetOTP= By.xpath("//button[normalize-space()='Send OTP']");
	    By NewPassword = By.xpath("//input[@placeholder='Enter new password (min 8 characters)']");
	    By ConfirmPassword = By.xpath("//input[@placeholder='Confirm new password']");
	    By ResetPassword = By.xpath("//button[normalize-space()='Reset Password']");
	    
	    
	    
	    
	    
	    
	  //input[@placeholder='Enter new password (min 8 characters)']
	    
	  //input[@placeholder='Confirm new password']
	    
	    //Action Methods
	    
	    public void forgetPassword()
	    {
	    	driver.findElement(ForgetPassword).click();
	    }
	    
	    public void enterEmailAddress()
	    {
	    	driver.findElement(EmailAddress).sendKeys("kumudsinghyaam@gmail.com");
	    }
	    
	    public void getOTP()
	    {
	    	driver.findElement(GetOTP).click();
	    }
	    
	    public void enterNewPassword()
	    {
	    	driver.findElement(NewPassword).sendKeys("Test@123");
	    	
	    }
	    
	    public void confirmPassword()
	    {
	    	driver.findElement(ConfirmPassword).sendKeys("Test@123");
	    }
	    
	    public void resetPassword()
	    {
	    	driver.findElement(ResetPassword).click();
	    }
	    
	
	    
	    
	
	    

}
