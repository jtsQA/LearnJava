package demo.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

/**
 * HeadlessBrowserTest demonstrates running Selenium in headless mode.
 */
public class HeadlessBrowserTest {

  @Test
  public void testHeadless() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless");
    WebDriver driver = new ChromeDriver(options);
    driver.get("https://www.example.com");
    System.out.println("Headless title: " + driver.getTitle());
    driver.quit();
  }
}

