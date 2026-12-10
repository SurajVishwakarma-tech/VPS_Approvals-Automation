package com.revolt.vps.base;

import com.revolt.vps.driver.DriverFactory;
import com.revolt.vps.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base TestNG test class managing per-test WebDriver initialization and teardown.
 */
public abstract class BaseTest {

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUpDriver() {
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver() {
        try {
            DriverManager.getDriver().quit();
            System.out.println("Browser closed.");
        } catch (IllegalStateException ignored) {
            // Driver was never initialized
        } finally {
            DriverManager.unload();
        }
    }
}
