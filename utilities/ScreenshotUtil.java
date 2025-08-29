

package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        // Add timestamp for uniqueness
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Create folder inside /reports/screenshots
        String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/";
        new File(screenshotDir).mkdirs();

        // Full file path
        String filePath = screenshotDir + screenshotName + "_" + timeStamp + ".png";

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File(filePath));
            return filePath; // return file path so ExtentReport can attach
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
