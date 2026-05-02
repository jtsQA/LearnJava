package demo.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Comprehensive demonstration of Selenium locator strategies on
 * <a href="https://bonigarcia.dev/selenium-webdriver-java/web-form.html">...</a>
 * <p>
 * For each element, multiple locator strategies are shown (ID, Name, CSS, XPath, etc.).
 * Only one is active at a time; others are commented for reference.
 * <p>
 * Each section includes explanations and best practices.
 */
public class SeleniumLocatorsDemo {

  private WebDriver driver;

  @BeforeClass
  public void setUp() {
    driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
    driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
  }

  //@formatter:off
    /**
     * Selenium Locator Strategies and Advanced XPath/CSS Reference
     *
     * This class demonstrates all major Selenium locator strategies and advanced XPath/CSS selectors
     * using the web form at <a href="https://bonigarcia.dev/selenium-webdriver-java/web-form.html">...</a>.
     *
     * For each element, the relevant HTML snippet is shown, followed by all possible locator strategies.
     * Each locator is explained with when, where, and why to use it, and when to avoid it.
     *
     * This is a comprehensive, beginner-friendly reference for learning Selenium locators and XPath/CSS.
     *
     * ---
     *
     * Real-World Scenarios & CSS Tips:
     *
     * 1. Dynamic Lists/Tables:
     *    - Use nth-child, nth-of-type, or :contains (with XPath) to select rows/cells.
     *    - Example: driver.findElement(By.cssSelector("table#users tbody tr:nth-child(2) td.username"));
     *    - When to use: When you need to select a specific row/cell in a table or list.
     *    - When not to use: If the table structure is highly dynamic and indices change frequently.
     *
     * 2. Buttons with Multiple Classes:
     *    - Use CSS class selectors: .btn.primary or .btn-danger
     *    - Example: driver.findElement(By.cssSelector("button.btn.btn-primary"));
     *    - When to use: When buttons share common classes but differ by one (e.g., primary, danger).
     *    - When not to use: If classes are dynamically generated or not unique.
     *
     * 3. Partial Attribute Matching:
     *    - Use CSS [attr*='value'] for contains, [attr^='value'] for starts-with, [attr$='value'] for ends-with.
     *    - Example: driver.findElement(By.cssSelector("input[name^='user-']"));
     *    - When to use: When attribute values have predictable patterns.
     *    - When not to use: If attribute values are not consistent.
     *
     * 4. Handling Popups/Modals:
     *    - Use CSS for overlay/modal: .modal, .modal-content
     *    - Example: driver.findElement(By.cssSelector(".modal .close"));
     *    - When to use: For modal dialogs, overlays, or popups.
     *    - When not to use: If modals are rendered outside the main DOM tree (e.g., in iframes).
     *
     * 5. Working with Lists/Dropdowns:
     *    - Use :nth-child or option[value=''] for selects.
     *    - Example: driver.findElement(By.cssSelector("select#my-select option[value='Two']"));
     *    - When to use: To select specific options in dropdowns.
     *    - When not to use: If options are loaded dynamically after page load (use waits).
     *
     * 6. Chained Selectors:
     *    - Use parent > child or ancestor descendant.
     *    - Example: driver.findElement(By.cssSelector("form#main-form input[type='email']"));
     *    - When to use: To scope queries within a section or form.
     *    - When not to use: If the parent/ancestor is not unique.
     *
     * 7. Avoiding Fragile Selectors:
     *    - Avoid using absolute XPaths (e.g., /html/body/div[2]/form/input[1]) as they break easily.
     *    - Prefer relative XPaths or CSS selectors based on stable attributes.
     *
     * 8. Using Data Attributes for Testing:
     *    - Add data-test or data-testid attributes to elements for robust selectors.
     *    - Example: driver.findElement(By.cssSelector("[data-test='login-button']"));
     *    - When to use: For test automation, especially in CI/CD pipelines.
     *    - When not to use: If you cannot modify the HTML source.
     *
     * 9. Handling SVG Elements:
     *    - Use CSS selectors for SVG tags: svg > g > path
     *    - Example: driver.findElement(By.cssSelector("svg#icon > g > path"));
     *    - When to use: For charts, icons, or custom graphics.
     *    - When not to use: If SVG structure is highly dynamic.
     *
     * 10. Waiting for Elements:
     *    - Use WebDriverWait with ExpectedConditions for dynamic content.
     *    - Example: new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(By.id("my-text-id")));
     *    - When to use: For AJAX, dynamic loading, or slow elements.
     *    - When not to use: For static, always-present elements.
     *
     * ---
     *
     * For more, see: https://developer.mozilla.org/en-US/docs/Web/CSS/CSS_Selectors and Selenium docs.
     */
    //@formatter:on
    @Test
    public void demoLocators() {
      // 1. Text Input
        /*
        HTML:
        <input type="text" id="my-text-id" name="my-text" class="form-control" placeholder="Type your text">
        */
      // By.id: Fastest and most reliable if present and unique
      WebElement textInput = driver.findElement(By.id("my-text-id"));
      // By.name: Use if id is missing but name is unique
      // WebElement textInput = driver.findElement(By.name("my-text"));
      // By.cssSelector: Use for complex queries or when id/name is missing
      // WebElement textInput = driver.findElement(By.cssSelector("#my-text-id"));
      // WebElement textInput = driver.findElement(By.cssSelector("input.form-control#my-text-id[name='my-text'][placeholder^='Type']"));
      // By.xpath: Use for advanced queries, text, or attribute logic
      // WebElement textInput = driver.findElement(By.xpath("//input[@id='my-text-id']"));
      // WebElement textInput = driver.findElement(By.xpath("//input[@name='my-text']"));
      // WebElement textInput = driver.findElement(By.xpath("//input[contains(@placeholder, 'text')]"));
      // WebElement textInput = driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Type')]"));
      // When to use: Prefer id > name > css > xpath for performance and maintainability.
      // When not to use: Avoid xpath/css if id or name is available and unique.
      textInput.clear();
      textInput.sendKeys("Hello Locators!");

      // 2. Password Input
        /*
        HTML:
        <input type="password" id="my-password" name="my-password" class="form-control" placeholder="Type your password">
        */
      // By.name: Common for password fields
      WebElement passwordInput = driver.findElement(By.name("my-password"));
      // WebElement passwordInput = driver.findElement(By.id("my-password"));
      // WebElement passwordInput = driver.findElement(By.cssSelector("#my-password"));
      // WebElement passwordInput = driver.findElement(By.cssSelector("input[type='password'][placeholder*='password']"));
      // WebElement passwordInput = driver.findElement(By.xpath("//input[@type='password']"));
      // When to use: Use name if id is missing, or for grouped fields.
      // When not to use: Avoid generic css/xpath if id/name is available.
      passwordInput.sendKeys("secret");

      // 3. Date Picker (input)
        /*
        HTML:
        <input type="date" id="my-date" name="my-date" class="form-control">
        */
      // By.cssSelector: Useful for input types
      WebElement dateInput = driver.findElement(By.cssSelector("input[type='date']"));
      // WebElement dateInput = driver.findElement(By.id("my-date"));
      // WebElement dateInput = driver.findElement(By.name("my-date"));
      // WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
      // When to use: Use css for type-based queries, id/name if available.
      dateInput.sendKeys("2025-06-16");

      // 3a. Date Picker Calendar UI (Advanced locators)
      // Demonstrates advanced locators for the calendar popup
      dateInput.click();
      // Year header (dynamic): <th class="datepicker-switch" colspan="5">June 2025</th>
      int currentYear = java.time.LocalDate.now().getYear();
      WebElement yearHeader = driver.findElement(
          By.xpath(String.format("//th[contains(text(),'%d')]", currentYear)));
      // WebElement yearHeader = driver.findElement(By.cssSelector("th.datepicker-switch"));
      yearHeader.click();
      // Left arrow: <th class="prev">«</th>
      WebElement arrowLeft = driver.findElement(
          By.cssSelector("div[class*='datepicker-'] th.prev"));
      // WebElement arrowLeft = driver.findElement(By.xpath("//th[@class='prev']"));
      arrowLeft.click();
      // Month (relative): <span class="month focused">June</span>
      WebElement monthPastYear = driver.findElement(
          RelativeLocator.with(By.cssSelector("span[class$=focused]")).below(arrowLeft));
      // WebElement monthPastYear = driver.findElement(By.xpath("//span[contains(@class,'focused')]"));
      monthPastYear.click();
      // Day: <td class="day">16</td>
      int currentDay = java.time.LocalDate.now().getDayOfMonth();
      WebElement dayElement = driver.findElement(
          By.xpath(String.format("//td[@class='day' and contains(text(),'%d')]", currentDay)));
      // WebElement dayElement = driver.findElement(By.cssSelector("td.day"));
      dayElement.click();
      // Get the final date on the input text
      String oneYearBack = dateInput.getDomProperty("value");
      System.out.println("Final date in date picker: " + oneYearBack);
      // When to use: Use advanced/relative locators for dynamic widgets.

      // 4. Checkbox
        /*
        HTML:
        <input type="checkbox" id="my-check-1" name="my-check-1" class="form-check-input">
        */
      // By.xpath: Useful for multiple attribute matching
      WebElement checkbox = driver.findElement(
          By.xpath("//input[@type='checkbox' and @id='my-check-1']"));
      // WebElement checkbox = driver.findElement(By.id("my-check-1"));
      // WebElement checkbox = driver.findElement(By.name("my-check-1"));
      // WebElement checkbox = driver.findElement(By.cssSelector("#my-check-1"));
      // WebElement checkbox = driver.findElement(By.cssSelector("input.form-check-input[type='checkbox'][id='my-check-1']"));
      // When to use: Use xpath/css for complex queries, id/name for simple.
      if (!checkbox.isSelected()) {
        checkbox.click();
      }

      // 5. Radio Button
        /*
        HTML:
        <input type="radio" id="my-radio-2" name="my-radio" value="option-2" class="form-check-input">
        */
      // By.cssSelector: Useful for value-based selection
      WebElement radio = driver.findElement(
          By.cssSelector("input[type='radio'][value='option-2']"));
      // WebElement radio = driver.findElement(By.id("my-radio-2"));
      // WebElement radio = driver.findElement(By.name("my-radio"));
      // WebElement radio = driver.findElement(By.xpath("//input[@type='radio' and @value='option-2']"));
      // When to use: Use value for selecting specific radio options.
      radio.click();

      // 6. Dropdown (Select)
        /*
        HTML:
        <select id="my-select" name="my-select" class="form-select">
          <option>One</option>
          <option>Two</option>
          <option>Three</option>
        </select>
        */
      // By.name: Common for selects
      WebElement dropdown = driver.findElement(By.name("my-select"));
      // WebElement dropdown = driver.findElement(By.id("my-select"));
      // WebElement dropdown = driver.findElement(By.cssSelector("#my-select"));
      // WebElement dropdown = driver.findElement(By.xpath("//select[@id='my-select']"));
      // When to use: Use name/id for selects, css/xpath for options.
      dropdown.sendKeys("Two");

      // 7. Textarea
        /*
        HTML:
        <textarea id="my-textarea" name="my-textarea" class="form-control" rows="3"></textarea>
        */
      // By.xpath: Useful for attribute or text-based queries
      WebElement textarea = driver.findElement(By.xpath("//textarea[@id='my-textarea']"));
      // WebElement textarea = driver.findElement(By.id("my-textarea"));
      // WebElement textarea = driver.findElement(By.name("my-textarea"));
      // WebElement textarea = driver.findElement(By.cssSelector("#my-textarea"));
      // When to use: Use id/name for simple, xpath/css for advanced.
      textarea.clear();
      textarea.sendKeys("This is a textarea.");

      // 8. File Upload
        /*
        HTML:
        <input type="file" id="my-file" name="my-file" class="form-control">
        */
      // By.id: Most reliable for file inputs
      WebElement fileInput = driver.findElement(By.id("my-file"));
      // WebElement fileInput = driver.findElement(By.name("my-file"));
      // WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
      // WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']"));
      // When to use: Use id/name for file inputs, css/xpath for type-based.
      // fileInput.sendKeys("/path/to/file.txt");

      // 9. Button (Submit)
        /*
        HTML:
        <button type="submit" id="my-submit" name="my-submit" class="btn btn-primary">Submit</button>
        */
      // By.cssSelector: Useful for type-based or class-based queries
      WebElement submitBtn = driver.findElement(By.cssSelector("button[type='submit']"));
      // WebElement submitBtn = driver.findElement(By.id("my-submit"));
      // WebElement submitBtn = driver.findElement(By.name("my-submit"));
      // WebElement submitBtn = driver.findElement(By.xpath("//button[@type='submit']"));
      // When to use: Use id/name for unique, css/xpath for type/class.
      // submitBtn.click();

      // 10. Relative Locator Example
        /*
        HTML:
        <label for="my-text-id">Text input</label>
        <input type="text" id="my-text-id" ... >
        */
      // Relative locators: Use when element lacks unique id/name but is near a stable reference
      WebElement textLabel = driver.findElement(By.xpath("//label[@for='my-text-id']"));
      WebElement inputNearLabel = driver.findElement(
          RelativeLocator.with(By.tagName("input")).near(textLabel));
      // When to use: For dynamic layouts or when only spatial relationships are stable.
      // When not to use: If id/name is available.

      // 11. Link Text and Partial Link Text
        /*
        HTML:
        <a href="index.html">Return to index</a>
        */
      // By.linkText: Use for links with unique visible text
      WebElement link = driver.findElement(By.linkText("Return to index"));
      // WebElement link = driver.findElement(By.partialLinkText("Return"));
      // WebElement link = driver.findElement(By.cssSelector("a[href='index.html']"));
      // WebElement link = driver.findElement(By.xpath("//a[text()='Return to index']"));
      // When to use: Use linkText/partialLinkText for navigation links.
      // When not to use: If link text is not unique or dynamic.

      // 12. Custom Attribute (data-test)
        /*
        HTML:
        <button data-test="custom" ...>Custom Button</button>
        */
      // By.cssSelector: Use for custom/test attributes
      // WebElement customAttr = driver.findElement(By.cssSelector("[data-test='custom']"));
      // WebElement customAttr = driver.findElement(By.xpath("//*[@data-test='custom']"));
      // When to use: For test hooks or custom attributes.

      // --- ADVANCED XPATH PRACTICE SECTION ---
      // Each example below shows the HTML context, the XPath, and when/why to use it.

      // 1. Select all input nodes
      // XPath: //input
      // Use: To get all input fields in the form.
      // List<WebElement> allInputs = driver.findElements(By.xpath("//input"));

      // 2. Select the first input node
      // XPath: (//input)[1]
      // Use: To get the first input field.
      // WebElement firstInput = driver.findElement(By.xpath("(//input)[1]"));

      // 3. Select the last input node
      // XPath: (//input)[last()]
      // Use: To get the last input field.
      // WebElement lastInput = driver.findElement(By.xpath("(//input)[last()]"));

      // 4. Select input by multiple attributes
      // XPath: //input[@type='text' and @id='my-text-id']
      // Use: When you need to match multiple attributes.
      // WebElement multiAttr = driver.findElement(By.xpath("//input[@type='text' and @id='my-text-id']"));

      // 5. Select parent of a label
      // XPath: //label[@for='my-text-id']/parent::div
      // Use: To traverse up the DOM tree.
      // WebElement parentDiv = driver.findElement(By.xpath("//label[@for='my-text-id']/parent::div"));

      // 6. Select all descendants of the form
      // XPath: //form/descendant::*
      // Use: To get all elements inside the form.
      // List<WebElement> descendants = driver.findElements(By.xpath("//form/descendant::*"));

      // 7. Select following sibling of a label
      // XPath: //label[@for='my-text-id']/following-sibling::input
      // Use: To get the input next to a label.
      // WebElement followingSibling = driver.findElement(By.xpath("//label[@for='my-text-id']/following-sibling::input"));

      // 8. Select preceding sibling of a textarea
      // XPath: //textarea[@id='my-textarea']/preceding-sibling::label
      // Use: To get the label before a textarea.
      // WebElement precedingSibling = driver.findElement(By.xpath("//textarea[@id='my-textarea']/preceding-sibling::label"));

      // 9. Select by contains() on class
      // XPath: //*[contains(@class, 'form-control')]
      // Use: For partial class matches.
      // WebElement containsClass = driver.findElement(By.xpath("//*[contains(@class, 'form-control')]"));

      // 10. Select by starts-with() on id
      // XPath: //*[starts-with(@id, 'my-')]
      // Use: For id patterns.
      // WebElement startsWithId = driver.findElement(By.xpath("//*[starts-with(@id, 'my-')]"));

      // 11. Select by normalize-space() on label text
      // XPath: //label[normalize-space(text())='Text input']
      // Use: To match text ignoring whitespace.
      // WebElement normalizedLabel = driver.findElement(By.xpath("//label[normalize-space(text())='Text input']"));

      // 12. Select all nodes with a name attribute
      // XPath: //*[@name]
      // Use: To get all elements with a name attribute.
      // List<WebElement> withName = driver.findElements(By.xpath("//*[@name]"));

      // 13. Select all nodes with a data-* attribute
      // XPath: //*[@data-test]
      // Use: For custom/test attributes.
      // List<WebElement> withData = driver.findElements(By.xpath("//*[@data-test]"));

      // 14. Select all nodes except those with a specific class
      // XPath: //*[not(contains(@class, 'form-control'))]
      // Use: To exclude elements by class.
      // List<WebElement> notClass = driver.findElements(By.xpath("//*[not(contains(@class, 'form-control'))]"));

      // 15. Select union of all input and textarea nodes
      // XPath: //input | //textarea
      // Use: To get all input and textarea fields.
      // List<WebElement> inputOrTextarea = driver.findElements(By.xpath("//input | //textarea"));

      // 16. Select all option nodes under select
      // XPath: //select[@id='my-select']/option
      // Use: To get all options in a dropdown.
      // List<WebElement> options = driver.findElements(By.xpath("//select[@id='my-select']/option"));

      // 17. Select the second checkbox
      // XPath: (//input[@type='checkbox'])[2]
      // Use: To get the second checkbox.
      // WebElement secondCheckbox = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));

      // 18. Select all radio buttons with value containing 'option'
      // XPath: //input[@type='radio' and contains(@value, 'option')]
      // Use: To get all radio buttons for a group.
      // List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio' and contains(@value, 'option')]"));

      // 19. Select any node with an attribute
      // XPath: //*[@*]
      // Use: To get all elements with any attribute.
      // List<WebElement> anyWithAttr = driver.findElements(By.xpath("//*[@*]"));

      // 20. Find a span inside a div with class 'input-group'
      // XPath: //div[contains(@class, 'input-group')]/descendant::span
      // Use: For nested queries.
      // WebElement spanInInputGroup = driver.findElement(By.xpath("//div[contains(@class, 'input-group')]/descendant::span"));

      // 21. Find a button with text 'Submit' or 'Reset'
      // XPath: //button[text()='Submit' or text()='Reset']
      // Use: For multiple text matches.
      // WebElement submitOrReset = driver.findElement(By.xpath("//button[text()='Submit' or text()='Reset']"));

      // 22. Find all elements after the form
      // XPath: //form/following::*
      // Use: To get all elements after a form.
      // List<WebElement> afterForm = driver.findElements(By.xpath("//form/following::*"));

      // 23. Find all elements before the form
      // XPath: //form/preceding::*
      // Use: To get all elements before a form.
      // List<WebElement> beforeForm = driver.findElements(By.xpath("//form/preceding::*"));

      // 24. Find all elements with id not equal to 'my-text-id'
      // XPath: //*[@id and not(@id='my-text-id')]
      // Use: For negative attribute matches.
      // List<WebElement> notTextId = driver.findElements(By.xpath("//*[@id and not(@id='my-text-id')]"));

      // 25. Find all elements with both class and id attributes
      // XPath: //*[@class and @id]
      // Use: For elements with both attributes.
      // List<WebElement> classAndId = driver.findElements(By.xpath("//*[@class and @id]"));
      // --- END ADVANCED XPATH PRACTICE SECTION ---
    }

  @AfterClass
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }
}
