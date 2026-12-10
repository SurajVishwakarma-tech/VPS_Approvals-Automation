package com.revolt.vps.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

// Captures Base64 screenshots for ExtentReports attachment.
public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static String captureBase64(WebDriver driver) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return null;
        }
        return screenshotDriver.getScreenshotAs(OutputType.BASE64);
    }
}
