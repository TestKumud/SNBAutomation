/*package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditFarmDetailsPage {
	
	WebDriver driver;

    // Constructor
    public EditFarmDetailsPage(WebDriver driver) {
        this.driver = driver;
    }
    
    
    //Locators
    private By Hamburgermenuicon=By.xpath("//*[name()='path' and contains(@stroke-linecap,'round')]");
 
    private By FarmName=By.xpath("//input[@placeholder='Green Valley Farm']");
    private By FarmArea=By.xpath("//input[@placeholder='e.g., 25.5']");
    private By TotalAnimal=By.xpath("//input[@placeholder='e.g., 150']");
    private By Owner=By.xpath("//div[@class='flex items-center w-full border rounded-lg px-3 py-2 text-sm transition focus-within:ring-2 border-gray-300 focus-within:border-orange-500 focus-within:ring-orange-200']");
    private By PinCode=By.xpath("//input[@placeholder='e.g., 400001']");
    private By Address=By.xpath("//textarea[@placeholder='123 Farm Road, Agricultural Zone']");
    private By Country=By.xpath("//body/div[@id='root']/div[@class='h-screen w-full bg-/div[@class='flex flex-1 overflow-hidden']/div[@class='flex-1 flex flex-col min-w-0']/div[@class='flex-1 overflow-y-auto']/main[@class='min-h-/div[@class='max-w-7xl mx-auto sm:p-4 bg-white rounded-xl shadow-md']/div[@class='bg-white rounded-lg w-full p-2']/form[@class='space-y-4']/div[@class='grid grid-cols-1 md:grid-cols-3 gap-4']/div[7]/div[1]/div[1]/div[1]");
    private By State=By.xpath("//div[8]//div[1]//div[1]//div[1]//div[2]");
    private By City=By.xpath("///body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/main[1]/div[1]/div[2]/form[1]/div[1]/div[9]/div[1]/div[1]/div[1]");
    private By CancleBtn=By.xpath("//button[normalize-space()='Cancel']");
    private By UpdateBtn=By.xpath("//button[normalize-space()='Update Farm']");
    

  
    
   //Action Methods
    public void openMenuIcon()
    {
    	driver.findElement(Hamburgermenuicon).click();
    	
    }
    
    public void enterFarmName()
    {
    	driver.findElement(FarmName).clear();
    	driver.findElement(FarmName).sendKeys("Smarth");
    }
    
    public void enterFarmArea()
    {
    driver.findElement(FarmArea).clear();
    driver.findElement(FarmArea).sendKeys("2.5 ");
    }
    
    public void enterTotalAnimal()
    {
    	driver.findElement(TotalAnimal).clear();
    	driver.findElement(TotalAnimal).sendKeys("5");
    }
    
    public void selectOwner()
    {
    	driver.findElement(Owner).click();
    }
    
    public void enterPinCode()
    {
    	driver.findElement(PinCode).clear();
    	driver.findElement(PinCode).sendKeys("1100998");
    }
    
    public void enterAddress()
    {
    	driver.findElement(Address).clear();
    	driver.findElement(Address).sendKeys("ABC Tower,Delhi");
    }
    
    public void selectCountry()
    {
    	driver.findElement(Country).click();
    }
    public void selectState ()
    {
    	driver.findElement(State).click();
    }
    public void selcetCity()
    {
    	driver.findElement(City).click();
    }
    public void clickCancleBtn()
    {
    	driver.findElement(CancleBtn).click();
    }
    public void clickUpdateBtn()
    {
    	driver.findElement(UpdateBtn).click();
    }
    
    
    
    
    
}
*/

package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class EditFarmDetailsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public EditFarmDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By hamburgerMenuIcon = By.xpath("//*[name()='path' and contains(@stroke-linecap,'round')]");
    private By farmName = By.xpath("//input[@placeholder='Green Valley Farm']");
    private By farmArea = By.xpath("//input[@placeholder='e.g., 25.5']");
    private By totalAnimal = By.xpath("//input[@placeholder='e.g., 150']");
    private By ownerInput = By.xpath("//input[@name='ownerSearch']");   // better locator for Owner
    private By pinCode = By.xpath("//input[@placeholder='e.g., 400001']");
    private By address = By.xpath("//textarea[@placeholder='123 Farm Road, Agricultural Zone']");
    private By countryDropdown = By.name("country");   // assuming <select>
    private By stateDropdown = By.name("state");       // assuming <select>
    private By cityDropdown = By.name("city");         // assuming <select>
    private By cancelBtn = By.xpath("//button[normalize-space()='Cancel']");
    private By updateBtn = By.xpath("//button[normalize-space()='Update Farm']");

    // Action Methods
    public void openMenuIcon() {
        driver.findElement(hamburgerMenuIcon).click();
    }

    public void enterFarmName(String name) {
        WebElement element = driver.findElement(farmName);
        element.clear();
        element.sendKeys(name);
    }

    public void enterFarmArea(String area) {
        WebElement element = driver.findElement(farmArea);
        element.clear();
        element.sendKeys(area);
    }

    public void enterTotalAnimal(String animals) {
        WebElement element = driver.findElement(totalAnimal);
        element.clear();
        element.sendKeys(animals);
    }

  // Select Owner (autocomplete input)
    public void selectOwner(String ownerName) {
        WebElement input = driver.findElement(ownerInput);
        input.clear();
        input.sendKeys(ownerName);
    }
       /* // Wait for suggestion & click
        WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='listbox']//div[normalize-space()='" + ownerName + "']")));
        suggestion.click();
    }
*/
    public void enterPinCode(String pin) {
        WebElement element = driver.findElement(pinCode);
        element.clear();
        element.sendKeys(pin);
    }

    public void enterAddress(String addr) {
        WebElement element = driver.findElement(address);
        element.clear();
        element.sendKeys(addr);
    }

    // Country, State, City (using Select dropdowns)
    public void selectCountry(String countryName) {
        WebElement dropdown = driver.findElement(countryDropdown);
        new Select(dropdown).selectByVisibleText(countryName);
    }

    public void selectState(String stateName) {
        WebElement dropdown = driver.findElement(stateDropdown);
        new Select(dropdown).selectByVisibleText(stateName);
    }

    public void selectCity(String cityName) {
        WebElement dropdown = driver.findElement(cityDropdown);
        new Select(dropdown).selectByVisibleText(cityName);
    }

    public void clickCancelBtn() {
        driver.findElement(cancelBtn).click();
    }

    public void clickUpdateBtn() {
        driver.findElement(updateBtn).click();
    }
}

