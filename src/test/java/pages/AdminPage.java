package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * AdminPage - Page Object for OrangeHRM Admin > User Management.
 *
 * Covers: Add System User form and User List page.
 * Admin module allows system administrators to create and
 * manage user accounts and roles.
 */
public class AdminPage {

    WebDriver driver;

    // ==================== Locators ====================

    // User Management link inside Admin menu
    @FindBy(linkText = "User Management")
    private WebElement userManagementLink;

    // "Add" button on Users list page
    @FindBy(id = "btnAdd")
    private WebElement addButton;

    // Add System User form fields
    @FindBy(id = "systemUser_userType")
    private WebElement userRoleDropdown;

    @FindBy(id = "systemUser_employeeName_empName")
    private WebElement employeeNameField;

    @FindBy(id = "systemUser_userName")
    private WebElement usernameField;

    @FindBy(id = "systemUser_status")
    private WebElement statusDropdown;

    @FindBy(id = "systemUser_password")
    private WebElement passwordField;

    @FindBy(id = "systemUser_confirmPassword")
    private WebElement confirmPasswordField;

    // Save button on Add User form
    @FindBy(id = "btnSave")
    private WebElement saveButton;

    // Search field on Users list
    @FindBy(id = "searchSystemUser_userName")
    private WebElement searchUsernameField;

    // Search button on Users list
    @FindBy(id = "searchBtn")
    private WebElement searchButton;

    // Success/error message
    @FindBy(id = "message")
    private WebElement statusMessage;

    // ==================== Constructor ====================

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== Action Methods ====================

    public void clickUserManagement() {
        userManagementLink.click();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void selectUserRole(String role) {
        org.openqa.selenium.support.ui.Select select =
            new org.openqa.selenium.support.ui.Select(userRoleDropdown);
        select.selectByVisibleText(role);
    }

    public void enterEmployeeName(String empName) {
        employeeNameField.clear();
        employeeNameField.sendKeys(empName);
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void selectStatus(String status) {
        org.openqa.selenium.support.ui.Select select =
            new org.openqa.selenium.support.ui.Select(statusDropdown);
        select.selectByVisibleText(status);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(confirmPassword);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void enterSearchUsername(String username) {
        searchUsernameField.clear();
        searchUsernameField.sendKeys(username);
    }

    public void clickSearch() {
        searchButton.click();
    }

    public String getStatusMessage() {
        return statusMessage.getText();
    }

    public boolean isStatusMessageDisplayed() {
        try {
            return statusMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
