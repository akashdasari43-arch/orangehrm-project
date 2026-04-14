package tests;

import base.BaseClass;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * LoginTest - Test class covering all Login/Logout scenarios.
 *
 * Test Scenarios:
 *  TC_Login_01 - Valid admin login
 *  TC_Login_02 - Invalid username
 *  TC_Login_03 - Invalid password
 *  TC_Login_04 - Empty username
 *  TC_Login_05 - Empty password
 *  TC_Login_06 - Both fields empty
 *  TC_Login_07 - Data-driven login with Excel (multiple users)
 *  TC_Login_08 - Successful logout after login
 *  TC_Login_09 - Verify page title on login page
 */
public class LoginTest extends BaseClass {

    // ==================== TC_Login_01 ====================
    @Test(priority = 1, description = "Verify successful login with valid admin credentials")
    public void tc_Login_01_ValidAdminLogin() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.loginToApplication(
            prop.getProperty("adminUsername"),
            prop.getProperty("adminPassword")
        );

        // After login, welcome message must be visible on dashboard
        boolean isWelcomeDisplayed = dashboardPage.isWelcomeMessageDisplayed();
        Assert.assertTrue(isWelcomeDisplayed,
            "TC_Login_01 FAILED: Welcome message not displayed after valid login");
    }

    // ==================== TC_Login_02 ====================
    @Test(priority = 2, description = "Verify error message on invalid username")
    public void tc_Login_02_InvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginToApplication("invalidUser123", "admin");

        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed,
            "TC_Login_02 FAILED: Error message not shown for invalid username");
    }

    // ==================== TC_Login_03 ====================
    @Test(priority = 3, description = "Verify error message on invalid password")
    public void tc_Login_03_InvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginToApplication("admin", "wrongPassword999");

        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed,
            "TC_Login_03 FAILED: Error message not shown for invalid password");
    }

    // ==================== TC_Login_04 ====================
    @Test(priority = 4, description = "Verify error when username field is empty")
    public void tc_Login_04_EmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginToApplication("", "admin");

        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed,
            "TC_Login_04 FAILED: Error message not shown for empty username");
    }

    // ==================== TC_Login_05 ====================
    @Test(priority = 5, description = "Verify error when password field is empty")
    public void tc_Login_05_EmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginToApplication("admin", "");

        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed,
            "TC_Login_05 FAILED: Error message not shown for empty password");
    }

    // ==================== TC_Login_06 ====================
    @Test(priority = 6, description = "Verify error when both username and password are empty")
    public void tc_Login_06_BothFieldsEmpty() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginToApplication("", "");

        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assert.assertTrue(isErrorDisplayed,
            "TC_Login_06 FAILED: Error message not shown when both fields empty");
    }

    // ==================== TC_Login_07 ====================
    // Data-Driven Test — reads multiple rows from Excel
    @Test(priority = 7, dataProvider = "loginDataProvider",
          description = "Data-driven login test using Excel test data")
    public void tc_Login_07_DataDrivenLogin(String username, String password,
                                             String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.loginToApplication(username, password);

        if (expectedResult.equalsIgnoreCase("pass")) {
            Assert.assertTrue(dashboardPage.isWelcomeMessageDisplayed(),
                "TC_Login_07 FAILED: Expected login success for user: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "TC_Login_07 FAILED: Expected login failure for user: " + username);
        }
    }

    /**
     * DataProvider reads login test data from Excel sheet "LoginData".
     * Excel columns: Username | Password | ExpectedResult
     * Row 0 = Header, Row 1 onwards = data rows
     */
    @DataProvider(name = "loginDataProvider")
    public Object[][] getLoginData() throws Exception {
        int rowCount = ExcelUtils.getRowCount("LoginData");
        Object[][] data = new Object[rowCount][3];

        for (int i = 0; i < rowCount; i++) {
            data[i][0] = ExcelUtils.getCellData("LoginData", i + 1, 0); // Username
            data[i][1] = ExcelUtils.getCellData("LoginData", i + 1, 1); // Password
            data[i][2] = ExcelUtils.getCellData("LoginData", i + 1, 2); // ExpectedResult
        }
        return data;
    }

    // ==================== TC_Login_08 ====================
    @Test(priority = 8, description = "Verify successful logout after login")
    public void tc_Login_08_Logout() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        // First login
        loginPage.loginToApplication(
            prop.getProperty("adminUsername"),
            prop.getProperty("adminPassword")
        );

        // Then logout
        dashboardPage.logout();

        // After logout, login button should be visible again
        boolean isLoginPageVisible = loginPage.isLoginButtonDisplayed();
        Assert.assertTrue(isLoginPageVisible,
            "TC_Login_08 FAILED: Login page not shown after logout");
    }

    // ==================== TC_Login_09 ====================
    @Test(priority = 9, description = "Verify page title on login page")
    public void tc_Login_09_PageTitle() {
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("OrangeHRM"),
            "TC_Login_09 FAILED: Page title does not contain 'OrangeHRM'. Got: " + actualTitle);
    }
}
