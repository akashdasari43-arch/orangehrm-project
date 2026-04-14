package tests;

import base.BaseClass;
import pages.DashboardPage;
import pages.LeavePage;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LeaveTest - Test class for OrangeHRM Leave Management module.
 *
 * Test Scenarios:
 *  TC_Leave_01 - Verify navigation to Leave module
 *  TC_Leave_02 - Verify Apply Leave page loads correctly
 *  TC_Leave_03 - Apply for leave with valid data
 *  TC_Leave_04 - Verify validation when Leave Type not selected
 *  TC_Leave_05 - Verify Leave List page loads
 *  TC_Leave_06 - Verify My Leave page loads
 */
public class LeaveTest extends BaseClass {

    private void loginAsAdmin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApplication(
            prop.getProperty("adminUsername"),
            prop.getProperty("adminPassword")
        );
    }

    // ==================== TC_Leave_01 ====================
    @Test(priority = 1, description = "Verify navigation to Leave module from Dashboard")
    public void tc_Leave_01_NavigateToLeave() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("leave") || currentURL.contains("Leave"),
            "TC_Leave_01 FAILED: Did not navigate to Leave module. URL: " + currentURL);
    }

    // ==================== TC_Leave_02 ====================
    @Test(priority = 2, description = "Verify Apply Leave page loads after clicking Apply link")
    public void tc_Leave_02_ApplyLeavePage() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        LeavePage leavePage = new LeavePage(driver);
        leavePage.clickApplyLeave();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("applyLeave") || currentURL.contains("apply"),
            "TC_Leave_02 FAILED: Apply Leave page did not load. URL: " + currentURL);
    }

    // ==================== TC_Leave_03 ====================
    @Test(priority = 3, description = "Apply for leave with valid data")
    public void tc_Leave_03_ApplyLeaveValidData() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        LeavePage leavePage = new LeavePage(driver);

        // Fill and submit Apply Leave form
        // Note: Adjust leave type name to match what is in your OrangeHRM setup
        leavePage.applyForLeave(
            "Annual",          // Leave Type — change if yours differs
            "2025-12-01",      // From Date
            "2025-12-02",      // To Date
            "Personal work"    // Comment
        );

        // After submission, check for status message or URL change
        boolean isSubmitted = leavePage.isStatusMessageDisplayed()
            || driver.getCurrentUrl().contains("viewLeave");

        Assert.assertTrue(isSubmitted,
            "TC_Leave_03 FAILED: Leave application not submitted");
    }

    // ==================== TC_Leave_04 ====================
    @Test(priority = 4, description = "Verify validation when Leave Type is not selected")
    public void tc_Leave_04_NoLeaveTypeSelected() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        LeavePage leavePage = new LeavePage(driver);
        leavePage.clickApplyLeave();

        // Enter dates but skip Leave Type selection
        leavePage.enterFromDate("2025-12-05");
        leavePage.enterToDate("2025-12-05");
        leavePage.clickApplyButton();

        // Page should not navigate away — form validation should prevent it
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("applyLeave") || currentURL.contains("apply"),
            "TC_Leave_04 FAILED: Form should not submit without leave type");
    }

    // ==================== TC_Leave_05 ====================
    @Test(priority = 5, description = "Verify Leave List page loads correctly")
    public void tc_Leave_05_LeaveListPage() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        LeavePage leavePage = new LeavePage(driver);
        leavePage.clickLeaveList();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("leaveList") || currentURL.contains("leave"),
            "TC_Leave_05 FAILED: Leave List page did not load. URL: " + currentURL);
    }

    // ==================== TC_Leave_06 ====================
    @Test(priority = 6, description = "Verify My Leave page loads correctly")
    public void tc_Leave_06_MyLeavePage() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();

        LeavePage leavePage = new LeavePage(driver);
        leavePage.clickMyLeave();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("myLeave") || currentURL.contains("leave"),
            "TC_Leave_06 FAILED: My Leave page did not load. URL: " + currentURL);
    }
}
