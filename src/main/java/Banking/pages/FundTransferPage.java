package Banking.pages;

import Banking.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FundTransferPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By transferLink = By.linkText("Transfer Funds");
    private By amountField = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.cssSelector("input[value='Transfer']");
    private By transferResult = By.id("showResult");

    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void openTransferPage() {
        waitUtils.waitForClickability(transferLink).click();
        waitUtils.waitForVisibility(amountField);
    }

    public void enterTransferAmount(String amount) {
        WebElement field = waitUtils.waitForVisibility(amountField);
        field.clear();
        field.sendKeys(amount);
    }

    public void selectFromAccount(String accountNumber) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(fromAccountDropdown)
        );

        wait.until(d -> {
            Select select = new Select(d.findElement(fromAccountDropdown));
            return select.getOptions().size() > 1;
        });

        Select select = new Select(dropdown);

//        System.out.println("===== FROM ACCOUNT OPTIONS =====");
//
//        for (WebElement option : select.getOptions()) {
//            System.out.println(
//                    "Text: " + option.getText()
//                            + " | Value: " + option.getAttribute("value")
//            );
//        }

        select.selectByVisibleText(accountNumber);
    }


    public void selectToAccount(String accountNumber) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(toAccountDropdown)
        );

        wait.until(d -> {
            Select select = new Select(d.findElement(toAccountDropdown));
            return select.getOptions().size() > 1;
        });

        Select select = new Select(dropdown);

//        System.out.println("===== TO ACCOUNT OPTIONS =====");
//
//        for (WebElement option : select.getOptions()) {
//            System.out.println(
//                    "Text: " + option.getText()
//                            + " | Value: " + option.getAttribute("value")
//            );
//        }

        select.selectByVisibleText(accountNumber);
    }


    public void clickTransfer() {
        waitUtils.waitForClickability(transferButton).click();
    }

    public String getTransferConfirmation() {
        return waitUtils.waitForVisibility(transferResult).getText().trim();
    }

    public boolean isTransferSuccessful(
            String amount,
            String fromAccount,
            String toAccount) {

        String confirmation = getTransferConfirmation();

        System.out.println("Transfer confirmation: " + confirmation);

        return confirmation.contains("Transfer Complete!")
                && confirmation.contains(amount)
                && confirmation.contains(fromAccount)
                && confirmation.contains(toAccount);
    }
}