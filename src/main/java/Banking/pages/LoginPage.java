
package Banking.pages;

import Banking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("input[value='Log In']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void login(String username, String password) {

        waitUtils.waitForVisibility(usernameField).clear();

        driver.findElement(usernameField).sendKeys(username);

        waitUtils.waitForVisibility(passwordField).sendKeys(password);

        waitUtils.waitForClickability(loginButton).click();
    }

    public boolean isLoginSuccessful() {
        return driver.getPageSource().contains("Accounts Overview");
    }
    private By logoutLink = By.linkText("Log Out");

    public void logout() {
        waitUtils.waitForClickability(logoutLink).click();

        waitUtils.waitForVisibility(
                By.name("username")
        );

    }

    public boolean isLoggedOut() {
        return driver.findElement(By.name("username")).isDisplayed()
                && driver.findElement(By.name("password")).isDisplayed();
    }
}
