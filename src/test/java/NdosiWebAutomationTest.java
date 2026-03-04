
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class NdosiWebAutomationTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        // Initialize Edge Driver
        driver = new EdgeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Add implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Website
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
    };
    @Test
    public void completeOrderFlow() {

        // =============================
        // LOGIN
        // =============================

        driver.findElement(By.id("login-email")).sendKeys("test@test.com");
        driver.findElement(By.id("login-password")).sendKeys("Password123");
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        // Verify login successful
        WebElement dashboard = driver.findElement(By.xpath("//h2[contains(text(),'Dashboard')]"));
        Assert.assertTrue(dashboard.isDisplayed(), "Login Failed!");

        // =============================
        // Select Web Automation Advance Tab
        // =============================

        driver.findElement(By.xpath("//button[contains(text(),'Web Automation Advance')]")).click();

        WebElement inventoryForm = driver.findElement(By.xpath("//h3[contains(text(),'Inventory Form')]"));
        Assert.assertTrue(inventoryForm.isDisplayed(), "Inventory Form not displayed!");

        // =============================
        // Device Type: Phone
        // =============================

        Select deviceType = new Select(driver.findElement(By.id("deviceType")));
        deviceType.selectByVisibleText("Phone");

        WebElement brandDropdown = driver.findElement(By.id("brand"));
        Assert.assertTrue(brandDropdown.isEnabled(), "Brand dropdown not enabled!");

        // =============================
        // Brand: Apple
        // =============================

        Select brand = new Select(brandDropdown);
        brand.selectByVisibleText("Apple");

        WebElement preview = driver.findElement(By.id("devicePreview"));
        Assert.assertTrue(preview.isDisplayed(), "Device preview not shown!");

        // =============================
        // Storage: 128GB
        // =============================

        driver.findElement(By.xpath("//label[contains(text(),'128GB')]")).click();

        WebElement price = driver.findElement(By.id("unitPrice"));
        Assert.assertEquals(price.getText(), "R480.00");

        // =============================
        // Color: Blue
        // =============================

        driver.findElement(By.xpath("//label[contains(text(),'Blue')]")).click();

        // =============================
        // Quantity: 2
        // =============================

        WebElement quantity = driver.findElement(By.id("quantity"));
        quantity.clear();
        quantity.sendKeys("2");

        WebElement subtotal = driver.findElement(By.id("subtotal"));
        Assert.assertEquals(subtotal.getText(), "R960.00");

        // =============================
        // Address
        // =============================

        driver.findElement(By.id("address")).sendKeys("123 Test Street");

        // =============================
        // Click Next
        // =============================

        driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

        WebElement orderPreview = driver.findElement(By.xpath("//h3[contains(text(),'Order Preview')]"));
        Assert.assertTrue(orderPreview.isDisplayed());

        // =============================
        // Shipping & Warranty
        // =============================

        driver.findElement(By.xpath("//label[contains(text(),'Express Shipping')]")).click();
        driver.findElement(By.xpath("//label[contains(text(),'1yr Warranty')]")).click();

        // =============================
        // Apply Discount Code
        // =============================

        driver.findElement(By.id("discountCode")).sendKeys("SAVE10");
        driver.findElement(By.xpath("//button[contains(text(),'Apply')]")).click();

        WebElement discountApplied = driver.findElement(By.xpath("//*[contains(text(),'10%')]"));
        Assert.assertTrue(discountApplied.isDisplayed());

        // =============================
        // Confirm Purchase
        // =============================

        driver.findElement(By.xpath("//button[contains(text(),'Confirm Purchase')]")).click();

        WebElement successToast = driver.findElement(By.xpath("//*[contains(text(),'Success')]"));
        Assert.assertTrue(successToast.isDisplayed());

        // =============================
        // View Invoice
        // =============================

        driver.findElement(By.xpath("//button[contains(text(),'View Invoice')]")).click();

        WebElement invoiceHistory = driver.findElement(By.xpath("//*[contains(text(),'Invoice History')]"));
        Assert.assertTrue(invoiceHistory.isDisplayed());

        // =============================
        // Open Invoice
        // =============================

        driver.findElement(By.xpath("//button[contains(text(),'View')]")).click();

        WebElement invoiceDetails = driver.findElement(By.xpath("//*[contains(text(),'Order Details')]"));
        Assert.assertTrue(invoiceDetails.isDisplayed());
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}