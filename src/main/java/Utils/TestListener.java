package Utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Base.BaseTest;
import Utils.ExtendReport;
import Utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtendReport.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        try {
            BaseTest baseTest = (BaseTest) result.getInstance();
            WebDriver driver = baseTest.driver;

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(driver,
                            result.getMethod().getMethodName());

            test.addScreenCaptureFromPath(screenshotPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
