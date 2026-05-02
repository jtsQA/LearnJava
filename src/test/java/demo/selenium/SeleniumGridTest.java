package demo.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import java.net.URL;

/**
 * SeleniumGridTest demonstrates running tests on Selenium Grid. Requires a running Selenium Grid
 * hub and node.
 */
public class SeleniumGridTest {

  @Test
  public void testGrid() throws Exception {
    DesiredCapabilities caps = new DesiredCapabilities();
    caps.setBrowserName("chrome");
    WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), caps);
    driver.get("https://www.example.com");
    System.out.println("Grid title: " + driver.getTitle());
    driver.quit();
  }
}

