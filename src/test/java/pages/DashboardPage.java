package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * DashboardPage - Page Object for OrangeHRM Dashboard.
 *
 * OrangeHRM 2.5 loads the top navigation outside iframe.
 * The left side menu loads inside iframe id="rightMenu".
 *
 * Top menu links (PIM, Leave, Admin) are outside iframe — direct click.
 * Welcome/logout is in the top bar — outside iframe.
 */
public class DashboardPage {

    WebDriver driver;

    // ==================== Locators ====================

    // Top navigation links — outside iframe
    @FindBy(id = "pim")
    private WebElement pimMenu;

    @FindBy(id = "leave")
    private WebElement leaveMenu;

    @FindBy(id = "admin")
    private WebElement adminMenu;

    @FindBy(id = "time")
    private WebElement timeMenu;

    // Welcome message in top bar e.g. "Welcome Admin"
    @FindBy(id = "welcome")
    private WebElement welcomeMessage;

    // Logout link — appears after clicking welcome
    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    // ==================== Constructor ====================

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== Action Methods ====================

    public String getWelcomeMessageText() {
        return welcomeMessage.getText();
    }

    public boolean isWelcomeMessageDisplayed() {
        try {
            return welcomeMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickPIMMenu() {
        pimMenu.click();
    }

    public void clickLeaveMenu() {
        leaveMenu.click();
    }

    public void clickAdminMenu() {
        adminMenu.click();
    }

    /**
     * Logout: click welcome text to show dropdown, then click Logout.
     */
    public void logout() {
        welcomeMessage.click();
        logoutLink.click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
