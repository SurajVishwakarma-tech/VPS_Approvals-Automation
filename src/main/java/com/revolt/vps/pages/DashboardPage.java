package com.revolt.vps.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
// Page Object for the Revolt VPS Dashboard / Navigation menu (locators and page actions only).
public class DashboardPage extends BasePage {

    @FindBy(xpath = "//span[text() = 'My Approvals']")
    private WebElement myApprovalsOption;

    @FindBy(css = ".spinner, .loader, .loading, [class*='spinner'], [class*='loading']")
    private List<WebElement> loadingSpinners;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public MyApprovalsPage clickMyApprovals(int waitSeconds) {
        waitUtils.waitForClickable(myApprovalsOption);
        actions.click(myApprovalsOption);
        waitUtils.pauseSeconds(waitSeconds);
        waitForLoadersToDisappear(loadingSpinners, 10);
        return new MyApprovalsPage(driver);
    }
}
