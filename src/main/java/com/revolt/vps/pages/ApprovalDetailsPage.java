package com.revolt.vps.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ApprovalDetailsPage extends BasePage {

    @FindBy(xpath = "//button[text() = 'Approve']")
    private WebElement approveButton;

    @FindBy(xpath = "//textarea[@placeholder = 'Provide your remarks for approveing...']")
    private WebElement remarksField;

    @FindBy(xpath = "//button[text()= 'Confirm']")
    private WebElement confirmButton;

    @FindBy(css = ".spinner, .loader, .loading, [class*='spinner'], [class*='loading']")
    private List<WebElement> loadingSpinners;

    public ApprovalDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void scrollToApproveButton() {
        actions.scrollToBottom();
        waitUtils.waitForVisible(approveButton);
        actions.scrollIntoViewCenter(approveButton);
    }

    public boolean isApproveButtonAvailable() {
        return actions.isDisplayedSafe(approveButton) && approveButton.isEnabled();
    }

    public void clickApproveButton() {
        actions.click(approveButton);
    }

    public void enterRemarks(String remarks) {
        actions.type(remarksField, remarks);
    }

    public MyApprovalsPage clickConfirmButton() {
        actions.click(confirmButton);
        waitUtils.waitForInvisibility(List.of(confirmButton));
        waitUtils.waitForInvisibility(loadingSpinners);
        return new MyApprovalsPage(driver);
    }
}
