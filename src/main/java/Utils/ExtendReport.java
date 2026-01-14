package Utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReport {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String basePath = System.getProperty("user.dir") + "/Reporter";

            // 🔴 VERY IMPORTANT: auto-create folder
            File dir = new File(basePath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String timestamp =
                    new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());

            String reportPath =
                    basePath + "/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(reportPath);

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("OS", "Windows");
            extent.setSystemInfo("Environment", "SIT");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Executed By", "Nilesh");

            reporter.config().setDocumentTitle("UI Automation Report");
            reporter.config().setReportName("End to End UI + API Test Report");
        }
        return extent;
    }
}
