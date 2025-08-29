package base;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import org.testng.annotations.BeforeClass;

import utilities.Listeners;

public class baseClass extends Listeners{
	
	
	static {
		
		//exendreport
		
		
		
		
	}
	
		public static WebDriver driver;
		@BeforeClass
		public void setup()
		{
			 
					driver= new ChromeDriver();
					//driver.get("https://snb.genicminds.com/");
					driver.get("https://snb.genicminds.com");
					driver.manage().window().maximize();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				 
		}
		
		/*@AfterClass
		public void tearDown() 
		{
		driver.quit();	
		}
*/
		

}



