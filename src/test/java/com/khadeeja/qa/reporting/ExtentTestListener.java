package com.khadeeja.qa.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.khadeeja.qa.base.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentTestListener implements ITestListener {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        try {
            Files.createDirectories(Path.of("target", "extent-reports"));
        } catch (Exception ignored) {
        }
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-reports/extent-report.html");
        spark.config().setDocumentTitle("Selenium Java TestNG Report");
        spark.config().setReportName("Swag Labs E2E Automation Report");
        spark.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Framework", "Selenium 4 + Java 17 + TestNG");
        extent.setSystemInfo("Browser", "Chrome (Headless)");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTest extentTest = extent.createTest(
                result.getMethod().getMethodName(),
                description != null ? description : ""
        );
        TEST.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String screenshotRelPath = BaseTest.captureScreenshot(result.getMethod().getMethodName());
        TEST.get().log(Status.PASS, "Test passed");
        if (screenshotRelPath != null) {
            TEST.get().addScreenCaptureFromPath(screenshotRelPath, "Final State Screenshot");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotRelPath = BaseTest.captureScreenshot(result.getMethod().getMethodName());
        TEST.get().fail(result.getThrowable());
        if (screenshotRelPath != null) {
            TEST.get().addScreenCaptureFromPath(screenshotRelPath, "Failure Screenshot");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
        TEST.remove();
    }
}
