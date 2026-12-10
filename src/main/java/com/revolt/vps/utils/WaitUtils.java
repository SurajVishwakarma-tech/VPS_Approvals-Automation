package com.revolt.vps.utils;

import com.revolt.vps.config.VpsAutomationConfig;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

// Explicit wait and synchronization helpers built around {@link WebDriverWait}.
public class WaitUtils {

    private final WebDriver driver;
    private final int defaultTimeoutSeconds;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.defaultTimeoutSeconds = VpsAutomationConfig.getInt("explicit.wait.seconds", 15);
    }

    public WebDriverWait createWait(int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebDriverWait createWait() {
        return createWait(defaultTimeoutSeconds);
    }

    public WebElement waitForVisible(WebElement element) {
        return createWait(defaultTimeoutSeconds)
                .ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickable(WebElement element) {
        return createWait(defaultTimeoutSeconds)
                .ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitForInvisibility(List<WebElement> elements) {
        return waitForInvisibility(elements, defaultTimeoutSeconds);
    }

    public boolean waitForInvisibility(List<WebElement> elements, int timeoutSeconds) {
        try {
            return createWait(timeoutSeconds).until(d -> {
                for (WebElement element : elements) {
                    try {
                        if (element.isDisplayed()) {
                            return false;
                        }
                    } catch (NoSuchElementException | StaleElementReferenceException ignored) {
                        // Element is no longer present or attached
                    }
                }
                return true;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void pauseSeconds(int seconds) {
        if (seconds <= 0) {
            return;
        }
        try {
            Thread.sleep(Duration.ofSeconds(seconds).toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Wait interrupted while pausing for " + seconds + "s.", e);
        }
    }
}
