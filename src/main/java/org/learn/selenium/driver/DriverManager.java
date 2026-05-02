package org.learn.selenium.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

public class DriverManager {

    /**
     * Initializes a WebDriver instance based on the browser type.
     * @param browserType the browser type enum
     * @return a new WebDriver instance
     */
    public static WebDriver initializeBrowser(BrowserType browserType) {
        if (browserType == null) {
            throw new IllegalArgumentException("BrowserType cannot be null");
        }
        return switch (browserType) {
            case CHROME -> createChromeDriver(false);
            case CHROME_HEADLESS -> createChromeDriver(true);
            case SAFARI -> createSafariDriver(false);
            case SAFARI_HEADLESS -> createSafariDriver(true);
            case EDGE -> createEdgeDriver();
            case FIREFOX -> createFirefoxDriver();
        };
    }

    /**
     * Overloaded method for backward compatibility with string input.
     */
    public static WebDriver initializeBrowser(String browser) {
        return initializeBrowser(BrowserType.fromString(browser));
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        return new ChromeDriver(options);
    }

    private static WebDriver createSafariDriver(boolean headless) {
        WebDriverManager.safaridriver().setup();
        SafariOptions options = new SafariOptions();
        options.setCapability("safari:automaticInspection", false);
        options.setCapability("safari:automaticProfiling", false);
        WebDriver safariDriver = new SafariDriver(options);
        if (headless) {
            safariDriver.manage().window().setPosition(new Point(-2000, 0));
        }
        return safariDriver;
    }

    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        return new EdgeDriver();
    }

    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver();
    }
}
