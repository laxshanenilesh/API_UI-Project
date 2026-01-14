package Utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String testName) throws IOException {

        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String folderPath = System.getProperty("user.dir") + "/FailureScreenshot";

        // 🔴 VERY IMPORTANT: auto-create folder
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String path = folderPath + "/" + testName + "_" + time + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(src, new File(path));

        return path;
    }
}
