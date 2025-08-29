package pageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


	
	public class RegisterNewFarmPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // Constructor
	    public RegisterNewFarmPage(WebDriver driver) {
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
        //private By countryDropdown = By.xpath("//div[@class='react-select-container border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-2 focus:ring-orange-500 focus:border-orange-500 css-b62m3t-container']");
	    //private By countryDropdown = By.name("country");
	    private By countryDropdown = By.xpath("(//div[@class='react-select__input-container css-19bb58m'])[1]");
	   // private By stateDropdown = By.xpath(" //div[@id='react-select-3-placeholder']");
	    // assuming <select>
	    //private By stateDropdown = By.name("state");       // assuming <select>
	    private By cityDropdown = By.name("city");         // assuming <select>
	    private By cancelBtn = By.xpath("//button[normalize-space()='Cancel']");
	    private By updateBtn = By.xpath("//button[normalize-space()='Update Farm']");
	   // private By selectdropdown = By.xpath("//div[contains(@class,'px-3 py-2 hover:bg-orange-50 cursor-pointer transition')]//div[@class='flex items-center']");
	    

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

	 /* // Select Owner (autocomplete input)
	    public void selectOwner(String ownerName) {
	        WebElement input = driver.findElement(ownerInput);
	        input.clear();
	        input.sendKeys(ownerName);
	    }
	    /*
	       // Wait for suggestion & click
	        WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[@role='listbox']//div[normalize-space()='" + ownerName + "']")));
	        suggestion.click();
	    }
	*/
	   /* 
	 // Select Owner (autocomplete input + dropdown list)
	    public void selectOwner(String ownerName) {
	        // Step 1: Type into the Owner input
	        WebElement input = driver.findElement(ownerInput);
	        input.clear();
	        input.sendKeys(ownerName);

	        // Step 2: Wait until the dropdown suggestion with matching text is visible
	        WebElement suggestion = wait.until(ExpectedConditions
	            .visibilityOfElementLocated(
	                By.xpath("//div[@role='listbox']//div[normalize-space()='" + ownerName + "']")));

	        // Step 3: Click the matching suggestion to select it
	        suggestion.click();
	    }
	    
	    public void selectDropdownFromUser() {
	    	driver.findElement(selectdropdown).click();
	    }
	   
	   */ 
	    
	 // Select Owner (autocomplete input + dropdown list)
	    public void selectOwner(String ownerName) {
	        // Step 1: Type into the Owner input
	        WebElement input = driver.findElement(ownerInput);
	        input.clear();
	        input.sendKeys(ownerName);

	        // Step 2: Wait until dropdown suggestions are visible
	        WebElement dropdown = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[@id='react-select-2-placeholder'][1]")));

	        // Step 3: Get all options inside dropdown
	        List<WebElement> options = dropdown.findElements(By.xpath("//p[@class='font-medium text-gray-800 text-sm'][1]"));

	        boolean found = false;
	        for (WebElement opt : options) {
	            String text = opt.getText().trim();
	            System.out.println("Dropdown option: " + text);

	            // ✅ Exact match only (case-insensitive)
	            if (text.equalsIgnoreCase(ownerName)) {
	                opt.click();
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            throw new RuntimeException("Owner '" + ownerName + "' not found in dropdown!");
	        }
	    }

	    
	    
	    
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

	    // Select Country(using Select dropdowns)
	    //div[@class='react-select__input-container css-19bb58m']
	        public void selectCountry(String countryName) {
	            // Step 1: Click on country input/dropdown
	            WebElement input = driver.findElement(countryDropdown); 
	            input.clear();
	            input.click();
	            input.sendKeys(countryName);

	            // Step 2: Wait until dropdown suggestions are visible
	            WebElement dropdown = wait.until(ExpectedConditions
	                    .visibilityOfElementLocated(By.xpath("//div[@role='listbox']")));

	            // Step 3: Get all options inside dropdown
	            List<WebElement> options = dropdown.findElements(By.xpath(".//p[@class='font-medium text-gray-800 text-sm']"));

	            boolean found = false;
	            for (WebElement opt : options) {
	                String text = opt.getText().trim();
	                System.out.println("Dropdown option: " + text);

	                // ✅ Exact match only
	                if (text.equalsIgnoreCase(countryName)) {
	                    opt.click();
	                    System.out.println("✅ Selected Country: " + countryName);
	                    found = true;
	                    break;
	                }
	            }

	            if (!found) {
	                throw new RuntimeException("❌ Select Country '" + countryName + "' not found in dropdown!");
	            }
	        }

	    

	  /*  public void selectState(String stateName) {
	        WebElement dropdown = driver.findElement(stateDropdown);
	        new Select(dropdown).selectByVisibleText(stateName);
	    }
	    
	    */
	        
	    public void selectState(String stateName) {
	        // Step 1: Type into the state input
	        WebElement input = driver.findElement(By.xpath("//input[@name='stateSearch']"));
	        input.clear();
	        input.sendKeys(stateName);

	        // Step 2: Wait until suggestions appear
	        WebElement dropdown = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[@role='listbox']")));

	        // Step 3: Loop through options
	        List<WebElement> options = dropdown.findElements(By.xpath(".//p[@class='font-medium text-gray-800 text-sm']"));

	        boolean found = false;
	        for (WebElement opt : options) {
	            String text = opt.getText().trim();
	            System.out.println("State option: " + text);

	            if (text.equalsIgnoreCase(stateName)) { // ✅ exact match
	                opt.click();
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            throw new RuntimeException("State '" + stateName + "' not found in dropdown!");
	        }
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




