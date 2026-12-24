
package listeners;

import banking.tests.base.BaseTest;
import banking.tests.base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class TestListener implements ITestListener {

    private void takeScreenshot(ITestResult result) {

        BaseTest test = (BaseTest) result.getInstance();
        WebDriver driver = test.getDriver();

        if (driver == null) {
            System.out.println("Driver is null!");
            return;
        }

        try {
            File folder = new File("screenshots");
            folder.mkdirs();

            String fileName = result.getName()
                    + "_" + System.currentTimeMillis() + ".png";

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(
                    source.toPath(),
                    Paths.get("screenshots", fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: " + fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TEST PASSED: " + result.getName());
        takeScreenshot(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TEST FAILED: " + result.getName());
        takeScreenshot(result);
    }
}
