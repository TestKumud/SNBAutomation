package test;



import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.baseClass;
import pageObject.ForgetPasswordPage;



@Listeners(utilities.ExtentReportManager.class)
public class ForgetPasswordTest extends baseClass{
	
	@Test
	
	public void ForgetPassword() throws InterruptedException
	{
		
		
		
		ForgetPasswordPage fp=new ForgetPasswordPage(driver);
		
		fp.forgetPassword();
		Thread.sleep(5000);
		fp.enterEmailAddress();
		Thread.sleep(5000);
		fp.getOTP();
		Thread.sleep(8000);
		fp.enterNewPassword();
		Thread.sleep(5000);
		fp.confirmPassword();
		Thread.sleep(5000);
		fp.resetPassword();
		Thread.sleep(5000);
		
		
	}
	

}
