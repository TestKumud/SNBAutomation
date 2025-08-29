package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.baseClass;
import pageObject.DashboardPage;

import pageObject.FarmCountPage;
import pageObject.LoginPage;
import pageObject.RegisterNewFarmPage;
@Listeners(utilities.ExtentReportManager.class)
public class SanityTest extends baseClass {

	@Test(priority=0)
    public void login() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);

        // Data passed from test, not hardcoded in PageObject
        lp.enterEmail("kumudsinghyaam@gmail.com");
        Thread.sleep(3000);
        lp.enterPassword("Yaam@123");
        Thread.sleep(3000);
        lp.clickSignin();
        
	}
	
	@Test(priority=1,groups= {"Sanity"},dependsOnMethods= {"login"})
	public void Dashboard()
	{
		
		DashboardPage dp=new DashboardPage(driver);
		dp.getDashboard();
		
		
		//For validation of register user 
        // 1. Wait until Dashboard is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://snb.genicminds.com/dashboard"));
        
        
     // --- Validate URL ---
        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = "https://snb.genicminds.com/dashboard";
        Assert.assertEquals(actualUrl, expectedUrl, "❌ Login failed or incorrect landing page!");

        System.out.println("✅ Successfully logged in, landed on: " + actualUrl);
        
        

       
		
		
	}
	

	
	@Test(priority=2,groups= {"Sanity"},dependsOnMethods= {"login"})
	
	public void Farm () throws InterruptedException
	{
		FarmCountPage fp=new FarmCountPage(driver);
		fp.SelectFarmCard();
		Thread.sleep(2000);
		//fp.SearchFarm();
		Thread.sleep(3000);
		//fp.EditFarmDetails();
		Thread.sleep(2000);
	    fp.CreateFarm();
		//Thread.sleep(3000);
		
	}
	
	
	
	/*@Test(priority=3)
    public void editfarm() throws InterruptedException {
	
	EditFarmDetailsPage ep= new EditFarmDetailsPage(driver);
	
	
	ep.enterFarmName("ABC Farm");
	ep.enterFarmArea("8");
	ep.enterTotalAnimal("2");
	ep.selectOwner("Test User");
	ep.enterPinCode("123456");
	ep.enterAddress("abc asdfg hgfd");
	ep.selectCountry("India");
	ep.selectState("Delhi");
	ep.selectCity("New Delhi");
	ep.clickUpdateBtn();
	}
*/
	@Test(priority=3)
    public void registernewfarm() throws InterruptedException {
	
		RegisterNewFarmPage rp= new RegisterNewFarmPage(driver);
	
	
	rp.enterFarmName("ABC Farm");
	rp.enterFarmArea("8");
	rp.enterTotalAnimal("2");
	Thread.sleep(3000);
	rp.selectOwner("Test User");
	rp.enterPinCode("123456");
	rp.enterAddress("abc asdfg hgfd");
	rp.selectCountry("India");
	rp.selectState("Delhi");
	rp.selectCity("New Delhi");
	rp.clickUpdateBtn();
	
	
	
	}


}
