
package banking.tests;

import Banking.base.BaseTest;
import Banking.pages.*;
import Banking.utils.TestDataGenerator;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifySuccessfulCustomerRegistrationAndLogin() {

        RegistrationPage registrationPage = new RegistrationPage(driver);

        // Generate unique customer credentials
        String username = TestDataGenerator.generateUsername();
        String password = "Test@12345";

        // Step 1: Open registration page
        registrationPage.openRegistrationPage();

        // Step 2: Verify registration form
        Assert.assertTrue(
                registrationPage.isRegistrationFormDisplayed(),
                "Registration form is not displayed"
        );

        // Step 3: Enter customer details
        registrationPage.enterCustomerDetails(
                "Test",
                "Customer",
                "123 Test Street",
                "Dubai",
                "Dubai",
                "00000",
                "0501234567",
                TestDataGenerator.generateSsn(),
                username,
                password,
                password
        );
        // Step 4: Submit registration
        registrationPage.submitRegistration();

        // Step 5: Verify registration success
        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), "Customer registration was unsuccessful");

        System.out.println("Registration successful: " + username);

        // Step 6: Logout after registration
        registrationPage.clickLogout();

        // Step 7: Login using newly created credentials
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        // Step 8: Verify successful login
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed with newly registered credentials");

        System.out.println("Login successful: " + username);

        // Step 9: Open Account Page
        AccountPage accountPage = new AccountPage(driver);

        accountPage.openNewAccountPage();

        // Step 10: Select account type
        accountPage.selectAccountType("SAVINGS");

        // Step 11: Select existing account for funding
        accountPage.selectExistingAccount();

        // Step 12: Create new account
        accountPage.clickOpenAccount();

        // Step 13: Verify account creation
        Assert.assertTrue(accountPage.isAccountCreated(), "Account creation failed");
        // Step 14: Capture new account number
        String accountNumber = accountPage.getNewAccountNumber();
        Assert.assertFalse(accountNumber.isEmpty(), "New account number is empty");
        System.out.println("New account created successfully: " + accountNumber);
        // Step 15: Open Accounts Overview
        AccountOverviewPage overviewPage = new AccountOverviewPage(driver);
        overviewPage.openAccountsOverview();

        // Step 16: Verify overview page
        Assert.assertTrue(overviewPage.isOverviewDisplayed(), "Accounts Overview page is not displayed");

        // Step 17: Verify account table
        Assert.assertTrue(overviewPage.isAccountTableDisplayed(), "Account table is not displayed");

        // Step 18: Get and verify account numbers
        List<String> accountNumbers = overviewPage.getAccountNumbers();

        Assert.assertFalse(accountNumbers.isEmpty(),
                "No accounts found for this customer");

        int accountCount = overviewPage.getAccountCount(accountNumbers);

        System.out.println("Total accounts: " + accountCount);

        // Step 19: Verify newly created account
        Assert.assertTrue(
                overviewPage.isAccountListed(accountNumbers, accountNumber),
                "New account not found in Accounts Overview"
        );

       List<String> balances = overviewPage.getAccountBalances();
       //System.out.println("Account balances: " + balances);
        System.out.println("=========================================");
        // Step 20: Verify and print total balance
        String totalBalance = overviewPage.getTotalBalance();

        Assert.assertFalse(totalBalance.isEmpty(),
                "Total account balance is empty");
        // Step 21: Fund Transfer
        String fromAccount = accountNumbers.get(0);
        String toAccount = accountNumber;
        String transferAmount = "25.00";

        System.out.println("=========================================");

        FundTransferPage fundTransferPage =
                new FundTransferPage(driver);

        fundTransferPage.openTransferPage();
        fundTransferPage.enterTransferAmount(transferAmount);
        fundTransferPage.selectFromAccount(fromAccount);
        fundTransferPage.selectToAccount(toAccount);
        fundTransferPage.clickTransfer();

        // Step 22: Validate transfer
        Assert.assertTrue(fundTransferPage.isTransferSuccessful(transferAmount, fromAccount, toAccount), "Fund transfer validation failed");
        System.out.println("Fund transfer successful!");
        System.out.println("Amount transferred: $" + transferAmount);
        System.out.println("From account: " + fromAccount);
        System.out.println("To account: " + toAccount);
        System.out.println("=========================================");
        // Step 23: Logout
        loginPage.logout();
        Assert.assertTrue(loginPage.isLoggedOut(), "Logout failed - user session is still active");
        System.out.println("Logout validation successful...............!!!!");
    }

}
