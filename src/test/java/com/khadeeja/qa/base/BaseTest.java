package com.khadeeja.qa.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    protected WebDriver driver;

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments(
                "--headless=new",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--window-size=1920,1080",
                "--disable-notifications"
        );
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        DRIVER.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver current = DRIVER.get();
        if (current != null) {
            current.quit();
            DRIVER.remove();
        }
    }

    public static String captureScreenshot(String testName) {
        WebDriver current = DRIVER.get();
        if (current == null) {
            return null;
        }
        try {
            File src = ((TakesScreenshot) current).getScreenshotAs(OutputType.FILE);
            Path destDir = Path.of("target", "screenshots");
            Files.createDirectories(destDir);
            Path destFile = destDir.resolve(testName + ".png");
            Files.copy(src.toPath(), destFile, StandardCopyOption.REPLACE_EXISTING);
            return "../screenshots/" + testName + ".png";
        } catch (Exception e) {
            System.err.println("Could not capture screenshot for " + testName + ": " + e.getMessage());
            return null;
        }
    }
}
