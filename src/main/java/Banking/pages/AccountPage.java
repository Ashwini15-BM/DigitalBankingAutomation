
package Banking.pages;

import Banking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AccountPage {

    private WebDriver driver;
    private WaitUtils waitUtils;
    // Locators
    private By openNewAccountLink =
            By.linkText("Open New Account");

    private By accountTypeDropdown =
            By.id("type");

    private By existingAccountDropdown =
            By.id("fromAccountId");

    private By openAccountButton =
            By.cssSelector("input[value='Open New Account']");

    private By successMessage =
            By.xpath("//*[contains(text(),'Account Opened!')]");

    private By newAccountNumber =
            By.id("newAccountId");

    // Constructor
    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Navigate to Open New Account
    public void openNewAccountPage() {
        waitUtils.waitForClickability(openNewAccountLink).click();
    }

    // Select account type
    public void selectAccountType(String accountType) {
        Select select = new Select(
                waitUtils.waitForVisibility(accountTypeDropdown)
        );

        select.selectByVisibleText(accountType);
    }

    public void selectExistingAccount() {

        WebElement dropdownElement = waitUtils.waitForVisibility(existingAccountDropdown);
        Select select = new Select(dropdownElement);
        System.out.println("===== FUNDING ACCOUNTS =====");
        for (WebElement option : select.getOptions()) {
            System.out.println("Existing account number: " + option.getText());
        }
        System.out.println(
                "Total options: " + select.getOptions().size());
        System.out.println("============================");
    }

    // Submit account creation
    public void clickOpenAccount() {
        waitUtils.waitForClickability(openAccountButton).click();

    }

    // Verify account creation
    public boolean isAccountCreated() {
        return waitUtils.waitForVisibility(successMessage).isDisplayed();
    }

    // Get newly created account number
    public String getNewAccountNumber() {
        return waitUtils.waitForVisibility(newAccountNumber).getText();
    }
}
