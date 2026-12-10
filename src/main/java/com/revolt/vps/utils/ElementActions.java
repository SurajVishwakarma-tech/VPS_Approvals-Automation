package com.revolt.vps.utils;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

//Reusable, resilient browser interaction helpers for Page Objects.
public class ElementActions {

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public ElementActions(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public void click(WebElement element) {
        WebElement clickable = waitUtils.waitForClickable(element);
        try {
            clickable.click();
        } catch (ElementClickInterceptedException e) {
            scrollIntoViewCenter(clickable);
            jsClick(clickable);
        }
    }

    public void type(WebElement element, String text) {
        WebElement visible = waitUtils.waitForVisible(element);
        scrollIntoViewCenter(visible);
        visible.clear();
        visible.sendKeys(text);
    }

    public void scrollIntoViewCenter(WebElement element) {
        WebElement visible = waitUtils.waitForVisible(element);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", visible);
    }

    public void scrollDownByPixels(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, arguments[0]);", pixels);
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public boolean isDisplayedSafe(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }
}
