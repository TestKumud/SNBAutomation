/*package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

	WebDriver driver;
	
    private ExtentSparkReporter sparkReporter;
    private ExtentReports extent;
    private ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        // Initialize the spark reporter
    	/*
        
     
        
     // Create reports folder dynamically in your project directory
        String reportPath = System.getProperty("user.dir") + "/reports";
        new File(reportPath).mkdirs();

        // Generate dynamic file name with timestamp
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportFile = reportPath + "/AutomationReport_" + timeStamp + ".html";

        *
    	
    	// Create reports folder dynamically in your project directory
        String reportPath = System.getProperty("user.dir") + "/reports";
        new File(reportPath).mkdirs();

        // Generate dynamic file name with timestamp
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportFile = reportPath + "/AutomationReport_" + timeStamp + ".html";

        // ✅ Initialize sparkReporter here
        sparkReporter = new ExtentSparkReporter(reportFile);
        
        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        // Attach the reporter to the extent reports object
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Add system information
        extent.setSystemInfo("ComputerName", "localHost");
        extent.setSystemInfo("TesterName", "KumudSingh");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", "Windows10");
        extent.setSystemInfo("BrowserName", "Chrome");
    }
    
    

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getName()); // create test
        test = extentTest; // assign to thread local (if needed)
        extentTest.log(Status.PASS, "✅ Test case passed: " + result.getName());

        // Screenshot on PASS
        if (driver != null) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getName());
            try {
                extentTest.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    

    @Override
    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.FAIL, "Test case failed: " + result.getName());
        test.log(Status.FAIL, "Failure cause: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.SKIP, "Test case skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // Flush the reports to the file
        if (extent != null) {
            extent.flush();
        }
    }
}

*/


package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

  // ✅ make sure you have a BaseTest with public static WebDriver driver
import base.baseClass;

public class ExtentReportManager implements ITestListener {

    private ExtentSparkReporter sparkReporter;
    private ExtentReports extent;
    private ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        // Create reports folder
        String reportPath = System.getProperty("user.dir") + "/reports";
        new File(reportPath).mkdirs();

        // Generate dynamic report name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportFile = reportPath + "/AutomationReport_" + timeStamp + ".html";

        // Initialize spark reporter
        sparkReporter = new ExtentSparkReporter(reportFile);
        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        // Attach reporter to Extent
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Add system info
        extent.setSystemInfo("ComputerName", "localHost");
        extent.setSystemInfo("TesterName", "KumudSingh");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", "Windows10");
        extent.setSystemInfo("BrowserName", "Chrome");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.PASS, "✅ Test case passed: " + result.getName());
/*
        if (baseClass.driver != null) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(baseClass.driver, result.getName());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        */
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.FAIL, "❌ Test case failed: " + result.getName());
        test.log(Status.FAIL, result.getThrowable());

        if (baseClass.driver != null) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(baseClass.driver, result.getName());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.SKIP, "⚠️ Test case skipped: " + result.getName());

    }
       /*try {
			if (baseClass.driver != null) {
			    String screenshotPath = ScreenshotUtil.takeScreenshot(baseClass.driver, result.getName());
			    try {
			        test.addScreenCaptureFromPath(screenshotPath);
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		}
       
    }
*/
    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }
}

