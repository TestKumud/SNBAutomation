package pageObject;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By Email = By.xpath("//input[@placeholder='Enter your email']");
    private By Password = By.xpath("//input[@placeholder='Enter your password']");
    private By Signin = By.xpath("//button[normalize-space()='Sign In']");
    private By LoginWithOTP = By.xpath("//a[normalize-space()='Login with OTP']");
    private By Contact = By.xpath("//input[@placeholder='Enter 10-digit number']");
    private By OTP = By.xpath("//button[normalize-space()='Send OTP']");

    // Actions
    public void enterEmail(String email) {
        driver.findElement(Email).sendKeys(email);
    }

    public void enterPassword(String pwd) {
        driver.findElement(Password).sendKeys(pwd);
    }

    public void clickSignin() {
        driver.findElement(Signin).click();
    }

    public void clickLoginWithOTP() {
        driver.findElement(LoginWithOTP).click();
    }

    public void enterContact(String contactNumber) {
        driver.findElement(Contact).sendKeys(contactNumber);
    }

    public void clickSendOTP() {
        driver.findElement(OTP).click();
    }
}

/*
 * 
 * 
 */

