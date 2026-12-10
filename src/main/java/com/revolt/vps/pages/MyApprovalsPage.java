package com.revolt.vps.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

// Page Object for the "My Approvals" listing page (locators and page actions only).
public class MyApprovalsPage extends BasePage {

    private static final String VIEW_DETAILS_XPATH =
            "//table//tbody/tr[.//td[normalize-space()='Pending']]/td[last()]//button";

    public static final By VIEW_DETAILS_BY = By.xpath(VIEW_DETAILS_XPATH);

    @FindBy(css = ".spinner, .loader, .loading, [class*='spinner'], [class*='loading']")
    private List<WebElement> loadingSpinners;

    public MyApprovalsPage(WebDriver driver) {
        super(driver);
    }

    public int getPendingApprovalCount() {
        waitForLoadersToDisappear(loadingSpinners, 5);
        int visibleCount = 0;
        for (WebElement button : driver.findElements(VIEW_DETAILS_BY)) {
            if (actions.isDisplayedSafe(button)) {
                visibleCount++;
            }
        }
        return visibleCount;
    }

    public String getFirstViewDetailsRowText() {
        WebElement button = getFirstVisibleViewDetailsButton();
        return button == null ? null : button.findElement(By.xpath("./ancestor::tr[1]")).getText().trim();
    }

    public ApprovalDetailsPage clickFirstViewDetails() {
        WebElement button = getFirstVisibleViewDetailsButton();
        if (button != null) {
            actions.scrollIntoViewCenter(button);
            actions.click(button);
            waitForLoadersToDisappear(loadingSpinners, 5);
            return new ApprovalDetailsPage(driver);
        }
        throw new IllegalStateException("No visible 'View Details' button found.");
    }

    public void waitForListToRefresh(String previousRowText) {
        waitUtils.waitForInvisibility(loadingSpinners);
        waitUtils.createWait().until(d -> {
            List<WebElement> buttons = d.findElements(VIEW_DETAILS_BY);
            if (buttons.isEmpty()) {
                return true;
            }
            try {
                String firstRowText = buttons.get(0).findElement(By.xpath("./ancestor::tr[1]")).getText().trim();
                return !firstRowText.equals(previousRowText);
            } catch (StaleElementReferenceException ignored) {
                return false;
            }
        });
    }

    private WebElement getFirstVisibleViewDetailsButton() {
        for (WebElement button : driver.findElements(VIEW_DETAILS_BY)) {
            if (actions.isDisplayedSafe(button)) {
                return button;
            }
        }
        return null;
    }
}
