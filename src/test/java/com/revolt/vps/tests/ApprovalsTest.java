package com.revolt.vps.tests;

import com.revolt.vps.base.BaseTest;
import com.revolt.vps.config.VpsAutomationConfig;
import com.revolt.vps.pages.ApprovalDetailsPage;
import com.revolt.vps.pages.DashboardPage;
import com.revolt.vps.pages.LoginPage;
import com.revolt.vps.pages.MyApprovalsPage;
import com.revolt.vps.utils.WaitUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TestNG test executing the Revolt VPS My Approvals end-to-end flow.
 */
public class ApprovalsTest extends BaseTest {

    @Test(description = "Approve all pending requests in My Approvals")
    public void approveAllPendingRequestsTest() {
        String baseUrl = VpsAutomationConfig.get("base.url");
        String userId = VpsAutomationConfig.get("user.id");
        String password = VpsAutomationConfig.get("user.password");
        String remarks = VpsAutomationConfig.getOrDefault("approval.remarks", "Approved");
        int myApprovalsWaitSeconds = VpsAutomationConfig.getInt("my.approvals.wait.seconds", 10);
        int approvalRepeatDelaySeconds = VpsAutomationConfig.getInt("approval.repeat.delay.seconds", 6);

        // Step 1: Launch URL and login
        LoginPage loginPage = new LoginPage(getDriver());
        System.out.println("Opening URL: " + baseUrl);
        loginPage.open(baseUrl);
        loginPage.enterUserId(userId);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();

        // Step 2: Click My Approvals and wait 10s
        System.out.println("Clicking My Approvals and waiting " + myApprovalsWaitSeconds + "s...");
        MyApprovalsPage myApprovalsPage = dashboardPage.clickMyApprovals(myApprovalsWaitSeconds);

        // Step 3: Repeat approval steps until no pending requests remain
        int approvedCount = 0;
        int remainingCount = myApprovalsPage.getPendingApprovalCount();
        System.out.println("Initial pending approval count: " + remainingCount);

        while (remainingCount > 0) {
            int iteration = approvedCount + 1;
            System.out.println("Processing approval #" + iteration + " (remaining: " + remainingCount + ")");

            String previousRowText = myApprovalsPage.getFirstViewDetailsRowText();
            ApprovalDetailsPage detailsPage = myApprovalsPage.clickFirstViewDetails();
            detailsPage.scrollToApproveButton();
            Assert.assertTrue(detailsPage.isApproveButtonAvailable(),
                    "Expected 'Approve' button to be visible and enabled.");
            detailsPage.clickApproveButton();
            detailsPage.enterRemarks(remarks);
            myApprovalsPage = detailsPage.clickConfirmButton();

            new WaitUtils(getDriver()).pauseSeconds(approvalRepeatDelaySeconds);
            myApprovalsPage.waitForListToRefresh(previousRowText);
            int updatedCount = myApprovalsPage.getPendingApprovalCount();
            System.out.println("Completed approval #" + iteration + ". Remaining count: " + updatedCount);

            String updatedFirstRowText = myApprovalsPage.getFirstViewDetailsRowText();
            if (previousRowText.equals(updatedFirstRowText)) {
                Assert.fail("The first pending request did not change after approval #" + iteration + ".");
            }
            if (updatedCount > remainingCount) {
                Assert.fail("The visible pending-row count increased after approval #" + iteration
                        + " (before=" + remainingCount + ", after=" + updatedCount + ").");
            }

            approvedCount++;
            remainingCount = updatedCount;
        }

        Assert.assertEquals(remainingCount, 0, "Expected pending approval count to be 0.");
        Assert.assertEquals(myApprovalsPage.getPendingApprovalCount(), 0,
                "Expected no visible pending approval rows.");
        System.out.println("All pending approvals completed. Total approved: " + approvedCount);
    }
}
