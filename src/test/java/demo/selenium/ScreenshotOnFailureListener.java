package demo.selenium;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotOnFailureListener takes a screenshot on test failure. Add
 *
 * @Listeners(ScreenshotOnFailureListener.class) to your test class to activate. Requires your test
 * class to expose a public static WebDriver getDriver() method.
 */
public class ScreenshotOnFailureListener implements ITestListener {

  @Override
  public void onTestFailure(ITestResult result) {
    Object testInstance = result.getInstance();
    try {
      WebDriver driver = (WebDriver) testInstance.getClass().getMethod("getDriver")
          .invoke(testInstance);
      if (driver != null) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // Generate a timestamp for unique screenshot filenames
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        // Compose the screenshot file path using the test method name and timestamp
        String filename =
            "target/screenshots/" + result.getMethod().getMethodName() + "_" + timestamp + ".png";
        // Save the screenshot file to the specified location
        FileUtils.copyFile(srcFile, new File(filename));
        System.out.println("[ScreenshotOnFailureListener] Screenshot saved: " + filename);
        // Note: Storing screenshots in 'target/screenshots' is a best practice for Maven projects
        // as the 'target' directory is typically cleaned between builds.
      }
    } catch (Exception e) {
      // Always log exceptions during screenshot capture to avoid hiding test failures
      System.err.println(
          "[ScreenshotOnFailureListener] Could not take screenshot: " + e.getMessage());
      // Avoid throwing exceptions here, as it may mask the original test failure
    }
  }

  // The following TestNG listener methods are intentionally left empty.
  // Override them only if you need to add custom logic for these events.
  @Override
  public void onTestStart(ITestResult result) {
  }

  @Override
  public void onTestSuccess(ITestResult result) {
  }

  @Override
  public void onTestSkipped(ITestResult result) {
  }

  @Override
  public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
  }

  @Override
  public void onStart(ITestContext context) {
  }

  @Override
  public void onFinish(ITestContext context) {
  }
}
