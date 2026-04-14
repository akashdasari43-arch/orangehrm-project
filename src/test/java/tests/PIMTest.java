package tests;

import base.BaseClass;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * PIMTest - Test class for PIM (Personnel Information Management) module.
 *
 * Test Scenarios:
 *  TC_PIM_01 - Verify navigation to PIM module
 *  TC_PIM_02 - Add new employee with valid data
 *  TC_PIM_03 - Add employee with data-driven Excel input
 *  TC_PIM_04 - Verify mandatory field validation (empty First Name)
 *  TC_PIM_05 - Verify mandatory field validation (empty Last Name)
 *  TC_PIM_06 - Add employee with login details enabled
 */
public class PIMTest extends BaseClass {

    // Helper method: login before each PIM test
    private void loginAsAdmin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApplication(
            prop.getProperty("adminUsername"),
            prop.getProperty("adminPassword")
        );
    }

    // ==================== TC_PIM_01 ====================
    @Test(priority = 1, description = "Verify navigation to PIM module from Dashboard")
    public void tc_PIM_01_NavigateToPIM() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("pim") || currentURL.contains("PIM"),
            "TC_PIM_01 FAILED: Did not navigate to PIM module. URL: " + currentURL);
    }

    // ==================== TC_PIM_02 ====================
    @Test(priority = 2, description = "Add new employee with valid first name, last name and ID")
    public void tc_PIM_02_AddNewEmployee() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        AddEmployeePage addEmpPage = new AddEmployeePage(driver);
        addEmpPage.clickAddEmployee();

        addEmpPage.addNewEmployee("Akash", "Dasari", "EMP001");

        // Verify success — either success message or URL change to edit page
        boolean isSaved = addEmpPage.isSuccessMessageDisplayed()
            || driver.getCurrentUrl().contains("editEmployee");

        Assert.assertTrue(isSaved,
            "TC_PIM_02 FAILED: Employee not saved successfully");
    }

    // ==================== TC_PIM_03 ====================
    @Test(priority = 3, dataProvider = "employeeDataProvider",
          description = "Add employee using data-driven Excel inputs")
    public void tc_PIM_03_AddEmployeeDataDriven(String firstName,
                                                  String lastName,
                                                  String empId) {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        AddEmployeePage addEmpPage = new AddEmployeePage(driver);
        addEmpPage.clickAddEmployee();
        addEmpPage.addNewEmployee(firstName, lastName, empId);

        boolean isSaved = addEmpPage.isSuccessMessageDisplayed()
            || driver.getCurrentUrl().contains("editEmployee");

        Assert.assertTrue(isSaved,
            "TC_PIM_03 FAILED: Employee not saved for: " + firstName + " " + lastName);
    }

    @DataProvider(name = "employeeDataProvider")
    public Object[][] getEmployeeData() throws Exception {
        int rowCount = ExcelUtils.getRowCount("EmployeeData");
        Object[][] data = new Object[rowCount][3];

        for (int i = 0; i < rowCount; i++) {
            data[i][0] = ExcelUtils.getCellData("EmployeeData", i + 1, 0); // FirstName
            data[i][1] = ExcelUtils.getCellData("EmployeeData", i + 1, 1); // LastName
            data[i][2] = ExcelUtils.getCellData("EmployeeData", i + 1, 2); // EmpID
        }
        return data;
    }

    // ==================== TC_PIM_04 ====================
    @Test(priority = 4, description = "Verify validation when First Name is left empty")
    public void tc_PIM_04_EmptyFirstName() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        AddEmployeePage addEmpPage = new AddEmployeePage(driver);
        addEmpPage.clickAddEmployee();

        // Leave first name blank, fill only last name
        addEmpPage.enterLastName("TestLastName");
        addEmpPage.clickSave();

        // Page should stay on Add Employee (not navigate away)
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("addEmployee"),
            "TC_PIM_04 FAILED: Form should not save with empty First Name");
    }

    // ==================== TC_PIM_05 ====================
    @Test(priority = 5, description = "Verify validation when Last Name is left empty")
    public void tc_PIM_05_EmptyLastName() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        AddEmployeePage addEmpPage = new AddEmployeePage(driver);
        addEmpPage.clickAddEmployee();

        // Fill only first name, leave last name blank
        addEmpPage.enterFirstName("TestFirstName");
        addEmpPage.clickSave();

        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("addEmployee"),
            "TC_PIM_05 FAILED: Form should not save with empty Last Name");
    }

    // ==================== TC_PIM_06 ====================
    @Test(priority = 6, description = "Add employee with Create Login Details enabled")
    public void tc_PIM_06_AddEmployeeWithLoginDetails() {
        loginAsAdmin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();

        AddEmployeePage addEmpPage = new AddEmployeePage(driver);
        addEmpPage.clickAddEmployee();

        addEmpPage.enterFirstName("LoginTest");
        addEmpPage.enterLastName("Employee");
        addEmpPage.enterEmployeeId("EMP099");

        // Enable login details section
        addEmpPage.enableCreateLoginDetails();
        addEmpPage.enterLoginUsername("logintest_emp");
        addEmpPage.enterLoginPassword("Test@1234");
        addEmpPage.enterConfirmPassword("Test@1234");

        addEmpPage.clickSave();

        boolean isSaved = addEmpPage.isSuccessMessageDisplayed()
            || driver.getCurrentUrl().contains("editEmployee");

        Assert.assertTrue(isSaved,
            "TC_PIM_06 FAILED: Employee with login details not saved");
    }
}
