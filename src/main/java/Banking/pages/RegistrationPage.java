package Banking.pages;

import Banking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationPage {

    private WebDriver driver;
    private WaitUtils wait;

    // Homepage locator
    private By registerLink = By.linkText("Register");

    // Registration form locators
    private By firstName = By.id("customer.firstName");
    private By lastName = By.id("customer.lastName");
    private By address = By.id("customer.address.street");
    private By city = By.id("customer.address.city");
    private By state = By.id("customer.address.state");
    private By zipCode = By.id("customer.address.zipCode");
    private By phone = By.id("customer.phoneNumber");
    private By ssn = By.id("customer.ssn");
    private By username = By.id("customer.username");
    private By password = By.id("customer.password");
    private By confirmPassword = By.id("repeatedPassword");

    private By registerButton =
            By.xpath("//input[@value='Register']");

    private By successMessage =
            By.xpath("//*[contains(text(),'Welcome')]");

    // Constructor
    public RegistrationPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Navigate to registration
    public void openRegistrationPage() {

        wait.waitForClickability(registerLink).click();
    }

    // Check registration form
    public boolean isRegistrationFormDisplayed() {

        return wait.waitForVisibility(firstName).isDisplayed();
    }

    // Enter customer details
    public void enterCustomerDetails(
            String first,
            String last,
            String street,
            String cityName,
            String stateName,
            String zip,
            String phoneNumber,
            String socialSecurity,
            String user,
            String pass,
            String confirmPass) {

        enterText(firstName, first);
        enterText(lastName, last);
        enterText(address, street);
        enterText(city, cityName);
        enterText(state, stateName);
        enterText(zipCode, zip);
        enterText(phone, phoneNumber);
        enterText(ssn, socialSecurity);
        enterText(username, user);
        enterText(password, pass);
        enterText(confirmPassword, confirmPass);
    }

    private void enterText(By locator, String value) {

        WebElement element = wait.waitForVisibility(locator);
        element.clear();
        element.sendKeys(value);
    }

    // Submit registration
    public void submitRegistration() {

        wait.waitForClickability(registerButton).click();
    }

    // Verify successful registration
    public boolean isRegistrationSuccessful() {

        return wait.waitForVisibility(successMessage)
                .isDisplayed();
    }

    private By logoutLink = By.linkText("Log Out");

    public void clickLogout() {
        wait.waitForClickability(logoutLink).click();
    }
}
