
package Banking.pages;

import Banking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AccountOverviewPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By accountsOverviewLink =
            By.linkText("Accounts Overview");

    private By accountTable =
            By.id("accountTable");

    private By accountRows =
            By.cssSelector("#accountTable tbody tr");

    private By accountLinks =
            By.cssSelector("#accountTable a[href*='activity.htm']");

    // Constructor
    public AccountOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Navigate to Accounts Overview
    public void openAccountsOverview() {
        waitUtils.waitForClickability(accountsOverviewLink).click();
        waitUtils.waitForVisibility(accountTable);
    }

    // Verify overview page
    public boolean isOverviewDisplayed() {
        return driver.getPageSource().contains("Accounts Overview");
    }

    // Verify account table
    public boolean isAccountTableDisplayed() {
        return waitUtils.waitForVisibility(accountTable)
                .isDisplayed();
    }

    public List<String> getAccountNumbers() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.urlContains("overview.htm"));

        By accountLinks =
                By.xpath("//table[@id='accountTable']//a[contains(@href,'activity.htm')]");

        try {
            // Wait until account links are loaded
            wait.until(d -> !d.findElements(accountLinks).isEmpty());

        } catch (TimeoutException e) {

            System.out.println("===== ACCOUNT OVERVIEW DIAGNOSTICS =====");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page title: " + driver.getTitle());

            WebElement rightPanel =
                    driver.findElement(By.id("rightPanel"));

            System.out.println("Right panel content:");
            System.out.println(rightPanel.getText());

            System.out.println("Account table HTML:");
            System.out.println(
                    driver.findElement(accountTable).getAttribute("outerHTML")
            );

            System.out.println("========================================");

            throw new AssertionError(
                    "No account links found in Accounts Overview", e
            );
        }

        List<WebElement> links =
                driver.findElements(accountLinks);

        List<String> accountNumbers = new ArrayList<>();

        for (WebElement link : links) {

            String accountNumber = link.getText().trim();

            if (!accountNumber.isEmpty()) {
                accountNumbers.add(accountNumber);
                System.out.println("Account found: " + accountNumber);
            }
        }

        System.out.println("Total accounts: " + accountNumbers.size());

        return accountNumbers;
    }


    public int getAccountCount(List<String> accountNumbers) {
        return accountNumbers.size();
    }

    public boolean isAccountListed(
            List<String> accountNumbers, String accountNumber) {
        return accountNumbers.contains(accountNumber);
    }


    // Retrieve account balances

    public List<String> getAccountBalances() {

        WebElement table =
                waitUtils.waitForVisibility(accountTable);

        List<WebElement> rows =
                table.findElements(By.cssSelector("tr"));

        List<String> balances = new ArrayList<>();

        for (WebElement row : rows) {

            List<WebElement> cells =
                    row.findElements(By.tagName("td"));

            // Account overview columns:
            // Account | Balance | Available Amount
            if (cells.size() >= 3) {

                String accountNumber = cells.get(0).getText().trim();

                // Skip the Total row
                if (accountNumber.equalsIgnoreCase("Total")) {
                    continue;
                }

                String balance = cells.get(1).getText().trim();
                String availableAmount = cells.get(2).getText().trim();

                if (!accountNumber.isEmpty()) {
                    System.out.println(
                            "Account: " + accountNumber
                                    + " | Balance: " + balance
                                    + " | Available: " + availableAmount
                    );

                    balances.add(balance);
                }
            }
        }

        return balances;
    }

    public String getTotalBalance() {

        By totalBalanceLocator = By.xpath(
                "//table[@id='accountTable']//tr[td[contains(normalize-space(.),'Total')]]/td[2]"
        );

        String total = waitUtils
                .waitForVisibility(totalBalanceLocator)
                .getText()
                .trim();

        System.out.println("Total Account Balance: " + total);

        return total;
    }

}
