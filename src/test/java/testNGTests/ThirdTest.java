package testNGTests;

import java.util.ArrayList;
import java.util.List;
import org.learn.selenium.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ThirdTest {

    private WebDriver driver;

    @BeforeClass
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser) {
        driver = DriverManager.initializeBrowser(browser);
        driver.manage().window().maximize(); // Maximize for consistency
        System.out.println("\nExecution started in " + browser + " browser - ThirdTest");
    }

    @Test
    public void sampleFooterTest() {
        List<String> footerTexts = new ArrayList<>();
        try {
            driver.get("https://testvagrant.com/");
            driver.findElements(By.className("elementor-icon-list-text"))
                    .forEach(element -> footerTexts.add(element.getText()));
            System.out.println("The footer texts count: " + footerTexts.size() + ", and the list: ");
            footerTexts.forEach(System.out::println);
            // Assert that at least one footer element is present
            Assert.assertFalse(footerTexts.isEmpty(), "No footer elements found!");
        } catch (Exception e) {
            // Log exception for better diagnostics
            e.printStackTrace();
            Assert.fail("Exception occurred during footer test: " + e.getMessage());
        }
    }

    @AfterClass
    public void finish() {
        if (driver != null) {
            driver.quit();
        }
    }
}
