package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * LeavePage - Page Object for OrangeHRM Leave Management module.
 *
 * Covers: Apply Leave form and Leave List page.
 * Leave module allows employees to apply for leave
 * and managers to view/approve leave requests.
 */
public class LeavePage {

    WebDriver driver;

    // ==================== Locators ====================

    // "Apply" link inside Leave module
    @FindBy(linkText = "Apply")
    private WebElement applyLeaveLink;

    // Leave Type dropdown on Apply Leave form
    @FindBy(id = "leaveType")
    private WebElement leaveTypeDropdown;

    // From Date and To Date fields
    @FindBy(id = "fromDate")
    private WebElement fromDateField;

    @FindBy(id = "toDate")
    private WebElement toDateField;

    // Comments/reason field
    @FindBy(id = "txtComment")
    private WebElement commentField;

    // Submit button on Apply Leave form
    @FindBy(id = "btnApply")
    private WebElement applyButton;

    // Success/error message after submitting
    @FindBy(id = "message")
    private WebElement statusMessage;

    // Leave List link inside Leave module
    @FindBy(linkText = "Leave List")
    private WebElement leaveListLink;

    // My Leave link to see own leave history
    @FindBy(linkText = "My Leave")
    private WebElement myLeaveLink;

    // ==================== Constructor ====================

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== Action Methods ====================

    public void clickApplyLeave() {
        applyLeaveLink.click();
    }

    public void clickLeaveList() {
        leaveListLink.click();
    }

    public void clickMyLeave() {
        myLeaveLink.click();
    }

    public void selectLeaveType(String leaveType) {
        // Using Select class for dropdown
        org.openqa.selenium.support.ui.Select select =
            new org.openqa.selenium.support.ui.Select(leaveTypeDropdown);
        select.selectByVisibleText(leaveType);
    }

    public void enterFromDate(String fromDate) {
        fromDateField.clear();
        fromDateField.sendKeys(fromDate);
    }

    public void enterToDate(String toDate) {
        toDateField.clear();
        toDateField.sendKeys(toDate);
    }

    public void enterComment(String comment) {
        commentField.clear();
        commentField.sendKeys(comment);
    }

    public void clickApplyButton() {
        applyButton.click();
    }

    /**
     * Complete method to fill and submit the Apply Leave form.
     */
    public void applyForLeave(String leaveType, String fromDate,
                               String toDate, String comment) {
        clickApplyLeave();
        selectLeaveType(leaveType);
        enterFromDate(fromDate);
        enterToDate(toDate);
        enterComment(comment);
        clickApplyButton();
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
