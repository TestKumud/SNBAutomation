package test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.baseClass;
import pageObject.EditFarmDetailsPage;


@Listeners(utilities.ExtentReportManager.class)

public class  RegisterNewFarmTest extends baseClass{
	@Test(priority=0)
    public void registernewfarm() throws InterruptedException {
	
	EditFarmDetailsPage ep= new EditFarmDetailsPage(driver);
	
	
	ep.enterFarmName("ABC Farm");
	ep.enterFarmArea("8");
	ep.enterTotalAnimal("2");
	ep.selectOwner("Test User");
	Thread.sleep(3000);
	ep.enterPinCode("123456");
	ep.enterAddress("abc asdfg hgfd");
	ep.selectCountry("India");
	ep.selectState("Delhi");
	ep.selectCity("New Delhi");
	ep.clickUpdateBtn();
	
	/*
	ep.farmName();
	ep.farmArea();
	ep.totalAnimal();
	ep.ownerInput();
	ep.pinCode();
	ep.address();
	ep.countryDropdown();
	ep.stateDropdown();
	ep.cityDropdown();
	ep.updateBtn();
	*/
	
	}

}

