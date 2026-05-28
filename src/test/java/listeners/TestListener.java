package listeners;

import base.BaseTest;
import com.aventstack.extentreports.*;
import org.testng.*;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getReportInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            BaseTest base = (BaseTest) result.getInstance();

            String screenshotPath =
                    ScreenshotUtils.takeScreenshot(base.driver, result.getName());

            test.fail(result.getThrowable());
            test.addScreenCaptureFromPath("../" + screenshotPath);

        } catch (Exception e) {
            test.fail("Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}