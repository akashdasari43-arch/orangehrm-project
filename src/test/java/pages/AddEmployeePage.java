package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * AddEmployeePage - Page Object for PIM > Add Employee screen.
 *
 * IMPORTANT for OrangeHRM 2.5:
 * The PIM left menu loads inside an iframe with id="rightMenu".
 * clickAddEmployee() handles the iframe switch automatically.
 */
public class AddEmployeePage {

    WebDriver driver;

    // ==================== Locators (confirmed for OrangeHRM 2.5) ====================

    @FindBy(id = "txtEmpFirstName")
    private WebElement firstNameField;

    @FindBy(id = "txtEmpMiddleName")
    private WebElement middleNameField;

    @FindBy(id = "txtEmpLastName")
    private WebElement lastNameField;

    @FindBy(id = "txtEmployeeId")
    private WebElement employeeIdField;

    @FindBy(id = "chkLogin")
    private WebElement createLoginCheckbox;

    @FindBy(id = "user_name")
    private WebElement usernameField;

    @FindBy(id = "user_password")
    private WebElement passwordField;

    @FindBy(id = "re_password")
    private WebElement confirmPasswordField;

    @FindBy(id = "btnEdit")
    private WebElement saveButton;

    @FindBy(id = "message")
    private WebElement successMessage;

    @FindBy(xpath = "//span[text()='Add Employee']")
    private WebElement addEmployeeLink;

    // ==================== Constructor ====================

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== Action Methods ====================

    /**
     * OrangeHRM 2.5 loads PIM nav inside iframe id="rightMenu".
     * We switch in, click Add Employee, then switch back out.
     */
    public void clickAddEmployee() {
        driver.switchTo().frame("rightMenu");
        addEmployeeLink.click();
        driver.switchTo().defaultContent();
    }

    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterMiddleName(String middleName) {
        middleNameField.clear();
        middleNameField.sendKeys(middleName);
    }

    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void enterEmployeeId(String empId) {
        employeeIdField.clear();
        employeeIdField.sendKeys(empId);
    }

    public void enableCreateLoginDetails() {
        if (!createLoginCheckbox.isSelected()) {
            createLoginCheckbox.click();
        }
    }

    public void enterLoginUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterLoginPassword(String password) {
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

    public void addNewEmployee(String firstName, String lastName, String empId) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmployeeId(empId);
        clickSave();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessageText() {
        return successMessage.getText();
    }
}
