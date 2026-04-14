package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * LoginPage - Page Object class for OrangeHRM Login page.
 *
 * Contains:
 *  - All WebElement locators on the login screen
 *  - Reusable action methods that tests will call
 *
 * No assertions or test logic here — only element interactions.
 * This is the core rule of the Page Object Model.
 */
public class LoginPage {

    WebDriver driver;

    // ==================== Locators ====================

    // CORRECT locators for OrangeHRM 2.5 local install
    @FindBy(name = "txtUserName")
    private WebElement usernameField;

    @FindBy(name = "txtPassword")
    private WebElement passwordField;

    @FindBy(name = "Submit")
    private WebElement loginButton;

    // Error message shown on wrong credentials
    @FindBy(id = "spanMessage")
    private WebElement errorMessage;

    @FindBy(linkText = "Forgot your password?")
    private WebElement forgotPasswordLink;

    // ==================== Constructor ====================

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== Action Methods ====================

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    /**
     * Single method that combines entering credentials + clicking login.
     * Used in all positive login test scenarios.
     */
    public void loginToApplication(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Returns the text of the error message shown on bad login.
     * Used in negative test assertions.
     */
    public String getErrorMessage() {
        return errorMessage.getText();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickForgotPassword() {
        forgotPasswordLink.click();
    }

    public boolean isLoginButtonDisplayed() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
