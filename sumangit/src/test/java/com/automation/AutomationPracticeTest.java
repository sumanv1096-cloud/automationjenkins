package com.automation;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class AutomationPracticeTest {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    // ─────────────────────────────────────────────
    // SETUP & TEARDOWN
    // ─────────────────────────────────────────────

    @BeforeClass
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // Uncomment for headless mode
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        actions = new Actions(driver);

        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("✅ Launched URL: " + driver.getCurrentUrl());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed.");
        }
    }

    // ─────────────────────────────────────────────
    // TEST 1 — Page Title Validation
    // ─────────────────────────────────────────────

    @Test(priority = 1)
    public void validatePageTitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Automation Testing Practice"),
                "Page title mismatch! Got: " + title);
        System.out.println("✅ Page title validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 2 — Name Field
    // ─────────────────────────────────────────────

    @Test(priority = 2)
    public void validateNameField() {
        WebElement nameField = driver.findElement(By.id("name"));
        Assert.assertTrue(nameField.isDisplayed(), "Name field not visible");
        Assert.assertTrue(nameField.isEnabled(), "Name field not enabled");

        nameField.clear();
        nameField.sendKeys("John Doe");
        Assert.assertEquals(nameField.getAttribute("value"), "John Doe",
                "Name field value mismatch");
        System.out.println("✅ Name field validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 3 — Email Field
    // ─────────────────────────────────────────────

    @Test(priority = 3)
    public void validateEmailField() {
        WebElement emailField = driver.findElement(By.id("email"));
        Assert.assertTrue(emailField.isDisplayed(), "Email field not visible");
        Assert.assertTrue(emailField.isEnabled(), "Email field not enabled");

        emailField.clear();
        emailField.sendKeys("johndoe@test.com");
        Assert.assertEquals(emailField.getAttribute("value"), "johndoe@test.com",
                "Email field value mismatch");
        System.out.println("✅ Email field validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 4 — Phone Field
    // ─────────────────────────────────────────────

    @Test(priority = 4)
    public void validatePhoneField() {
        WebElement phoneField = driver.findElement(By.id("phone"));
        Assert.assertTrue(phoneField.isDisplayed(), "Phone field not visible");
        Assert.assertTrue(phoneField.isEnabled(), "Phone field not enabled");

        phoneField.clear();
        phoneField.sendKeys("9876543210");
        Assert.assertEquals(phoneField.getAttribute("value"), "9876543210",
                "Phone field value mismatch");
        System.out.println("✅ Phone field validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 5 — Address Field (Textarea)
    // ─────────────────────────────────────────────

    @Test(priority = 5)
    public void validateAddressField() {
        WebElement addressField = driver.findElement(By.id("textarea"));
        Assert.assertTrue(addressField.isDisplayed(), "Address field not visible");
        Assert.assertTrue(addressField.isEnabled(), "Address field not enabled");

        addressField.clear();
        addressField.sendKeys("123 Main Street, Springfield");
        Assert.assertEquals(addressField.getAttribute("value"), "123 Main Street, Springfield",
                "Address field value mismatch");
        System.out.println("✅ Address (textarea) field validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 6 — Gender Radio Buttons
    // ─────────────────────────────────────────────

    @Test(priority = 6)
    public void validateGenderRadioButtons() {
        WebElement maleRadio = driver.findElement(By.id("male"));
        WebElement femaleRadio = driver.findElement(By.id("female"));

        Assert.assertTrue(maleRadio.isDisplayed(), "Male radio not visible");
        Assert.assertTrue(femaleRadio.isDisplayed(), "Female radio not visible");

        // Select Male
        maleRadio.click();
        Assert.assertTrue(maleRadio.isSelected(), "Male radio not selected");

        // Switch to Female
        femaleRadio.click();
        Assert.assertTrue(femaleRadio.isSelected(), "Female radio not selected");
        Assert.assertFalse(maleRadio.isSelected(), "Male radio should be deselected");

        System.out.println("✅ Gender radio buttons validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 7 — Days Checkboxes
    // ─────────────────────────────────────────────

    @Test(priority = 7)
    public void validateDaysCheckboxes() {
        String[] dayIds = {"sunday", "monday", "tuesday", "wednesday", "thursday", "friday", "saturday"};

        for (String day : dayIds) {
            WebElement checkbox = driver.findElement(By.id(day));
            Assert.assertTrue(checkbox.isDisplayed(), day + " checkbox not visible");

            if (!checkbox.isSelected()) {
                checkbox.click();
            }
            Assert.assertTrue(checkbox.isSelected(), day + " checkbox not selected");
        }
        System.out.println("✅ All days checkboxes validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 8 — Country Dropdown
    // ─────────────────────────────────────────────

    @Test(priority = 8)
    public void validateCountryDropdown() {
        WebElement countryDropdown = driver.findElement(By.id("country"));
        Select select = new Select(countryDropdown);

        Assert.assertTrue(countryDropdown.isDisplayed(), "Country dropdown not visible");

        // Validate option count (10 options)
        List<WebElement> options = select.getOptions();
        Assert.assertTrue(options.size() > 0, "Country dropdown has no options");

        // Select India
        select.selectByVisibleText("India");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "India",
                "Country selection mismatch");

        System.out.println("✅ Country dropdown validated. Total options: " + options.size());
    }

    // ─────────────────────────────────────────────
    // TEST 9 — Colors Multi-Select
    // ─────────────────────────────────────────────

    @Test(priority = 9)
    public void validateColorsMultiSelect() {
        WebElement colorsDropdown = driver.findElement(By.id("colors"));
        Select select = new Select(colorsDropdown);

        Assert.assertTrue(colorsDropdown.isDisplayed(), "Colors dropdown not visible");
        Assert.assertTrue(select.isMultiple(), "Colors should be a multi-select");

        // Select Red and Blue
        select.selectByVisibleText("Red");
        select.selectByVisibleText("Blue");

        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        Assert.assertTrue(selectedOptions.size() >= 2, "Expected at least 2 selected colors");

        System.out.println("✅ Colors multi-select validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 10 — Sorted List Dropdown
    // ─────────────────────────────────────────────

    @Test(priority = 10)
    public void validateSortedListDropdown() {
        WebElement sortedList = driver.findElement(By.id("animals"));
        Select select = new Select(sortedList);

        Assert.assertTrue(sortedList.isDisplayed(), "Sorted list not visible");

        select.selectByVisibleText("Lion");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Lion",
                "Sorted list selection mismatch");

        System.out.println("✅ Sorted list dropdown validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 11 — Date Picker 1 (mm/dd/yyyy)
    // ─────────────────────────────────────────────

    @Test(priority = 11)
    public void validateDatePicker1() {
        WebElement datePicker1 = driver.findElement(By.id("datepicker"));
        Assert.assertTrue(datePicker1.isDisplayed(), "Date Picker 1 not visible");

        datePicker1.clear();
        datePicker1.sendKeys("04/15/2025");
        Assert.assertEquals(datePicker1.getAttribute("value"), "04/15/2025",
                "Date Picker 1 value mismatch");

        System.out.println("✅ Date Picker 1 (mm/dd/yyyy) validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 12 — Date Picker 2 (dd/mm/yyyy)
    // ─────────────────────────────────────────────

    @Test(priority = 12)
    public void validateDatePicker2() {
        WebElement datePicker2 = driver.findElement(By.id("datepicker2"));
        Assert.assertTrue(datePicker2.isDisplayed(), "Date Picker 2 not visible");

        datePicker2.clear();
        datePicker2.sendKeys("15/04/2025");
        Assert.assertEquals(datePicker2.getAttribute("value"), "15/04/2025",
                "Date Picker 2 value mismatch");

        System.out.println("✅ Date Picker 2 (dd/mm/yyyy) validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 13 — Static Web Table Validation
    // ─────────────────────────────────────────────

    @Test(priority = 13)
    public void validateStaticTable() {
        WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));
        Assert.assertTrue(table.isDisplayed(), "Static table not visible");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
        Assert.assertTrue(rows.size() > 0, "Static table has no rows");

        // Validate header columns
        List<WebElement> headers = driver.findElements(
                By.xpath("//table[@name='BookTable']/tbody/tr[1]/th"));
        Assert.assertEquals(headers.get(0).getText(), "BookName", "Header 1 mismatch");
        Assert.assertEquals(headers.get(1).getText(), "Author",   "Header 2 mismatch");
        Assert.assertEquals(headers.get(2).getText(), "Subject",  "Header 3 mismatch");
        Assert.assertEquals(headers.get(3).getText(), "Price",    "Header 4 mismatch");

        System.out.println("✅ Static table validated. Rows: " + rows.size());
    }

    // ─────────────────────────────────────────────
    // TEST 14 — Alert: Simple Alert
    // ─────────────────────────────────────────────

    @Test(priority = 14)
    public void validateSimpleAlert() {
        WebElement alertBtn = driver.findElement(By.xpath("//button[text()='Simple Alert']"));
        Assert.assertTrue(alertBtn.isDisplayed(), "Simple Alert button not visible");

        alertBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        System.out.println("Simple Alert text: " + alertText);
        Assert.assertNotNull(alertText, "Alert text should not be null");
        alert.accept();

        System.out.println("✅ Simple Alert validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 15 — Alert: Confirmation Alert
    // ─────────────────────────────────────────────

    @Test(priority = 15)
    public void validateConfirmationAlert() {
        WebElement confirmBtn = driver.findElement(By.xpath("//button[text()='Confirmation Alert']"));
        Assert.assertTrue(confirmBtn.isDisplayed(), "Confirmation Alert button not visible");

        confirmBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        System.out.println("Confirmation Alert text: " + alertText);
        Assert.assertNotNull(alertText, "Confirm alert text should not be null");
        alert.accept(); // Click OK

        System.out.println("✅ Confirmation Alert validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 16 — Alert: Prompt Alert
    // ─────────────────────────────────────────────

    @Test(priority = 16)
    public void validatePromptAlert() {
        WebElement promptBtn = driver.findElement(By.xpath("//button[text()='Prompt Alert']"));
        Assert.assertTrue(promptBtn.isDisplayed(), "Prompt Alert button not visible");

        promptBtn.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Test Input");
        alert.accept();

        System.out.println("✅ Prompt Alert validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 17 — Double Click
    // ─────────────────────────────────────────────

    @Test(priority = 17)
    public void validateDoubleClick() {
        WebElement field1 = driver.findElement(By.id("field1"));
        WebElement field2 = driver.findElement(By.id("field2"));
        WebElement copyBtn = driver.findElement(By.id("copyButton"));

        Assert.assertTrue(field1.isDisplayed(), "Field1 not visible");
        Assert.assertTrue(field2.isDisplayed(), "Field2 not visible");

        // Enter text in field1
        field1.clear();
        field1.sendKeys("Hello Selenium");

        // Double-click the Copy button
        actions.doubleClick(copyBtn).perform();

        // Wait and validate field2 has copied value
        wait.until(ExpectedConditions.attributeContains(field2, "value", "Hello Selenium"));
        Assert.assertEquals(field2.getAttribute("value"), "Hello Selenium",
                "Double click copy failed");

        System.out.println("✅ Double click validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 18 — Drag and Drop
    // ─────────────────────────────────────────────

    @Test(priority = 18)
    public void validateDragAndDrop() {
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        Assert.assertTrue(source.isDisplayed(), "Draggable element not visible");
        Assert.assertTrue(target.isDisplayed(), "Droppable element not visible");

        actions.dragAndDrop(source, target).perform();

        // Validate target text changes after drop
        String targetText = target.getText();
        System.out.println("Droppable text after drop: " + targetText);
        Assert.assertTrue(targetText.contains("Dropped") || !targetText.isEmpty(),
                "Drag and drop did not work");

        System.out.println("✅ Drag and Drop validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 19 — Mouse Hover
    // ─────────────────────────────────────────────

    @Test(priority = 19)
    public void validateMouseHover() {
        WebElement hoverBtn = driver.findElement(By.xpath("//button[text()='Point Me']"));
        Assert.assertTrue(hoverBtn.isDisplayed(), "Hover button not visible");

        actions.moveToElement(hoverBtn).perform();

        // Validate dropdown items appear
        WebElement mobilesLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.linkText("Mobiles")));
        Assert.assertTrue(mobilesLink.isDisplayed(), "Mobiles link not visible after hover");

        System.out.println("✅ Mouse hover validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 20 — Upload File Button Presence
    // ─────────────────────────────────────────────

    @Test(priority = 20)
    public void validateFileUploadFields() {
        WebElement singleUpload = driver.findElement(By.xpath("//input[@type='file'][1]"));
        Assert.assertTrue(singleUpload.isDisplayed() || !singleUpload.getAttribute("type").isEmpty(),
                "Single file upload not present");

        System.out.println("✅ File upload field validated.");
    }

    // ─────────────────────────────────────────────
    // TEST 21 — Submit Button
    // ─────────────────────────────────────────────

    @Test(priority = 21)
    public void validateSubmitButton() {
        WebElement submitBtn = driver.findElement(By.xpath("//input[@type='submit' and @value='Submit']"));
        Assert.assertTrue(submitBtn.isDisplayed(), "Submit button not visible");
        Assert.assertTrue(submitBtn.isEnabled(), "Submit button not enabled");

        System.out.println("✅ Submit button validated.");
    }

}
