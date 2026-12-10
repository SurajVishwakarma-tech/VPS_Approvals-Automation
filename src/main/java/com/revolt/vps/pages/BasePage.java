package com.revolt.vps.pages;

import com.revolt.vps.utils.ElementActions;
import com.revolt.vps.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

// Base Page Object initializing PageFactory elements and shared interaction utilities.

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actions = new ElementActions(driver, waitUtils);
        PageFactory.initElements(driver, this);
    }

    protected void waitForLoadersToDisappear(List<WebElement> loaders, int timeoutSeconds) {
        if (loaders != null && !loaders.isEmpty()) {
            waitUtils.waitForInvisibility(loaders, timeoutSeconds);
        }
    }
}
