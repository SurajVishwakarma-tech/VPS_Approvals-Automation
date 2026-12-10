package com.revolt.vps.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

// Page Object for the Revolt VPS Login page (locators and page actions only).
public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@name = 'email']")
    private WebElement userIdInput;

    @FindBy(xpath = "//input[@name = 'password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
        waitUtils.waitForVisible(userIdInput);
    }

    public void enterUserId(String userId) {
        actions.type(userIdInput, userId);
    }

    public void enterPassword(String password) {
        actions.type(passwordInput, password);
    }

    public DashboardPage clickLogin() {
        actions.click(loginButton);
        return new DashboardPage(driver);
    }
}
