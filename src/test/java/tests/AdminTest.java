package tests;

import base.BaseClass;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * AdminTest - Test class for OrangeHRM Admin > User Management module.
 *
 * Test Scenarios:
 *  TC_Admin_01 - Verify navigation to Admin module
 *  TC_Admin_02 - Verify User Management page loads
 *  TC_Admin_03 - Verify Add User form loads
 *  TC_Admin_04 - Add new system user with valid data
 *  TC_Admin_05 - Verify search functionality on Users list
 *  TC_Admin_06 - Verify validation when username is empty on Add User form
 */
public class AdminTest extends BaseClass {

    private void loginAsAdmin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApplication(
            prop.getProperty("adminUsername"),
            prop.getProperty("adminPassword")
        );
    }

    // ==================== TC_Admin_01 ====================
    @Test(priority = 1, description = "Verify navigation to Admin module from Dashboard")
    public void tc_Admin_01_NavigateToAdmin() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("admin") || currentURL.contains("Admin"),
            "TC_Admin_01 FAILED: Did not navigate to Admin module. URL: " + currentURL);
    }

    // ==================== TC_Admin_02 ====================
    @Test(priority = 2, description = "Verify User Management page loads in Admin module")
    public void tc_Admin_02_UserManagementPage() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickUserManagement();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("viewSystemUsers") || currentURL.contains("user"),
            "TC_Admin_02 FAILED: User Management page did not load. URL: " + currentURL);
    }

    // ==================== TC_Admin_03 ====================
    @Test(priority = 3, description = "Verify Add User form opens on clicking Add button")
    public void tc_Admin_03_AddUserFormOpens() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickUserManagement();
        adminPage.clickAddButton();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("saveSystemUser") || currentURL.contains("add"),
            "TC_Admin_03 FAILED: Add User form did not open. URL: " + currentURL);
    }

    // ==================== TC_Admin_04 ====================
    @Test(priority = 4, description = "Add new system user with valid data")
    public void tc_Admin_04_AddNewSystemUser() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickUserManagement();
        adminPage.clickAddButton();

        // Fill Add System User form
        // Note: Employee name must already exist in PIM before assigning here
        adminPage.selectUserRole("Admin");
        adminPage.enterEmployeeName("Admin");      // Type and wait for autocomplete
        adminPage.enterUsername("testadmin_001");
        adminPage.selectStatus("Enabled");
        adminPage.enterPassword("Test@1234");
        adminPage.enterConfirmPassword("Test@1234");
        adminPage.clickSave();

        boolean isSaved = adminPage.isStatusMessageDisplayed()
            || driver.getCurrentUrl().contains("viewSystemUsers");

        Assert.assertTrue(isSaved,
            "TC_Admin_04 FAILED: System user was not created successfully");
    }

    // ==================== TC_Admin_05 ====================
    @Test(priority = 5, description = "Verify search functionality on User Management list")
    public void tc_Admin_05_SearchUser() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickUserManagement();

        // Search for the admin user
        adminPage.enterSearchUsername("admin");
        adminPage.clickSearch();

        // After search, URL should stay on user list page
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("viewSystemUsers") || currentURL.contains("user"),
            "TC_Admin_05 FAILED: Search did not work. URL: " + currentURL);
    }

    // ==================== TC_Admin_06 ====================
    @Test(priority = 6, description = "Verify validation when Username is empty on Add User form")
    public void tc_Admin_06_EmptyUsernameValidation() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickUserManagement();
        adminPage.clickAddButton();

        // Fill everything except username
        adminPage.selectUserRole("Admin");
        adminPage.enterPassword("Test@1234");
        adminPage.enterConfirmPassword("Test@1234");
        adminPage.clickSave();

        // Should stay on Add User form
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("saveSystemUser") || currentURL.contains("add"),
            "TC_Admin_06 FAILED: Form should not save with empty username");
    }
}
