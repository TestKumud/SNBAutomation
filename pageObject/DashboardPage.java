package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
	
	WebDriver driver;

    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }
    
    
    //Locators
    
    
    
    private By Dashboard = By.xpath("//span[@class='whitespace-nowrap'][normalize-space()='Dashboard']");
    
    
    //Action method
    
    public void getDashboard()
    {
    	driver.findElement(Dashboard).click();
    }
  

}
