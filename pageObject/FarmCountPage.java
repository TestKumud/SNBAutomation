package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FarmCountPage {
	
	WebDriver driver;

    // Constructor
    public FarmCountPage(WebDriver driver) {
        this.driver = driver;
    }
    
    //Locators
    
    
    
    //private By dashboardoverview = By.xpath("//div[@class='bg-white/50 rounded-xl p-2 md:p-4 shadow']");
    private By Farmcountcard = By.xpath("//div[@class='bg-gradient-to-br from-pink-50 to-pink-200 rounded-xl p-3 md:p-4 shadow flex flex-col cursor-pointer']");
    private By AddFarm  = By.xpath("//body/div/div/div/div/div/main/div/div/button[1]");
    private By SearchFarms  = By.xpath("//input[@placeholder='Search farms...']");
    private By DeleteFarm  = By.xpath("//body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/main[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[2]");
    private By EditFarm = By.xpath("//body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/main[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[1]");
    //private By SelectFarmCheckbox = By.xpath("//th[contains(@class,'p-3 w-12 border-r border-gray-200 text-center')]");
    private By NextBtn = By.xpath("//button[normalize-space()='Next']");
    private By PreviousBtn = By.xpath("//button[normalize-space()='Previous']");
  
  
    //ActionMethods
    
   /* public void GetDashboadOverview()
    {
    	driver.findElement(dashboardoverview)
    }
   */ 
    public void SelectFarmCard()
    {
    	driver.findElement(Farmcountcard).click();
    	System.out.println("Farm count page is open sucessfully");
    }
    
    public void CreateFarm()
    {
    	driver.findElement(AddFarm).click();
    	System.out.println("Nevigated to Register New Farm Page");
    }
    
    public void SearchFarm()
    {
    	driver.findElement(SearchFarms).sendKeys("Raja Babu");
    	System.out.println("Search Suceesfully");
    }
  
    public void EditFarmDetails()
    {
    	driver.findElement(EditFarm).click();
    	System.out.println("Sucessfully able to Edit Farm details");
    }
    
    public void DeleteFarmAccount()
    {
    	driver.findElement(DeleteFarm).click();
    	System.out.println("Successfully delete Farm ");
    }
    
    public void SwitchToNextPage()
    {
    	driver.findElement(NextBtn).click();
    }
    
    public void SwitchToPrevoius()
    {
    	driver.findElement(PreviousBtn).click();
    }
    
  
    
    
  
    
    
    

}
