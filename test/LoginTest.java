package test;





import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import base.baseClass;
import pageObject.LoginPage;


@Listeners(utilities.ExtentReportManager.class)
public class LoginTest extends baseClass{

    @Test(groups= {"Sanity"})
    public void login() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);

        // Data passed from test, not hardcoded in PageObject
        lp.enterEmail("kumudsinghyaam1@gmail.com");
        Thread.sleep(3000);
        lp.enterPassword("Yaam@123");
        Thread.sleep(3000);
        lp.clickSignin();
        
       
        
        
        //For validation of register user 
        // 1. Wait until user email element is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement userEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your email']")));

        // 2. // If it's inside input box, use:
        String actualValue = userEmail.getAttribute("value");
        // If it's inside input box, use:
        

        
        // 3. Assertion
        Assert.assertEquals(actualValue, "kumudsinghyaam@gmail.com", "No account found with this email address. Please check your email.!");
       
        
     // 1. Wait until user password element is visible
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement userpassword = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your password']")));

        // 2.it's inside input box
        String actualValue1 = userpassword.getAttribute("value");
      
        

        
        // 3. Assertion
        Assert.assertEquals(actualValue1, "Yaam@123", "The password you entered is incorrect. Please try again.!");
        
        
   
    }
}

	
	
	
	
	


