package demo.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * JenkinsIntegrationTest is a simple test that can be run in CI/CD pipelines like Jenkins.
 */
public class JenkinsIntegrationTest {

  @Test
  public void testJenkinsIntegration() {
    WebDriver driver = new ChromeDriver();
    driver.get("https://www.example.com");
    Assert.assertTrue(driver.getTitle().contains("Example"));
    driver.quit();
  }
}

