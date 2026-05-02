package demo.selenium;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

/**
 * JavaScriptPopupsTest demonstrates handling JS popups and custom dialogs.
 */
public class JavaScriptPopupsTest {

  @Test
  public void testJavaScriptPopup() {
    WebDriver driver = new ChromeDriver();
    driver.get("https://www.example.com");
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("alert('Hello from JS!')");
    driver.switchTo().alert().accept();
    driver.quit();
  }
}

