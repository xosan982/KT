package uitest;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.UUID;

public class AuthUITest {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String BASE_URL = "http://localhost:8080/PolySys_war_exploded";
    private final String UNIQUE_ID = UUID.randomUUID().toString().substring(0, 8);
    private final String TEST_USERNAME = "testuser_" + UNIQUE_ID;
    private final String TEST_PASSWORD = "password123";
    private final String TEST_FULLNAME = "Test User";
    private final String TEST_EMAIL = "testuser_" + UNIQUE_ID + "@example.com";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void testRegistration() {
        driver.get(BASE_URL + "/account/signup");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("registerForm")));

        driver.findElement(By.id("fullname")).sendKeys(TEST_FULLNAME);
        driver.findElement(By.id("username")).sendKeys(TEST_USERNAME);
        driver.findElement(By.id("email")).sendKeys(TEST_EMAIL);
        driver.findElement(By.id("password")).sendKeys(TEST_PASSWORD);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 2)
    public void testLogin() {
        driver.get(BASE_URL + "/login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginForm")));

        driver.findElement(By.id("username")).sendKeys(TEST_USERNAME);
        driver.findElement(By.id("password")).sendKeys(TEST_PASSWORD);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("/video/list"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/video/list"));

        // Logout
        driver.findElement(By.id("accountDropdown")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Logoff"))).click();
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Test(priority = 3)
    public void testUserCRUD() {
        // Login as admin
        driver.get(BASE_URL + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginForm")));
        driver.findElement(By.id("username")).sendKeys("admin01");
        driver.findElement(By.id("password")).sendKeys("adminPass");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("/video/list"));

        // Navigate to user management
        driver.get(BASE_URL + "/admin/user");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEdition")));

        // Create a new user
        String newUsername = "cruduser_" + UNIQUE_ID;
        String newFullname = "CRUD User";
        String newEmail = "cruduser_" + UNIQUE_ID + "@example.com";
        driver.findElement(By.id("fullName")).sendKeys(newFullname);
        driver.findElement(By.id("username")).sendKeys(newUsername);
        driver.findElement(By.id("email")).sendKeys(newEmail);
        driver.findElement(By.id("password")).sendKeys("crudpass");
        driver.findElement(By.xpath("//button[contains(., 'Create')]")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), newUsername));

        // Find and verify the new user in the list
        driver.findElement(By.xpath("//button[contains(., 'User List')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userList")));
        WebElement userRow = driver.findElement(By.xpath("//td[text()='" + newUsername + "']"));
        Assert.assertNotNull(userRow);

        // Update the user
        driver.findElement(By.xpath("//td[text()='" + newUsername + "']/..//button[contains(., 'Edit')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEdition")));
        String updatedFullname = "CRUD User Updated";
        WebElement fullnameField = driver.findElement(By.id("fullName"));
        fullnameField.clear();
        fullnameField.sendKeys(updatedFullname);
        driver.findElement(By.xpath("//button[contains(., 'Update')]")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), updatedFullname));

        // Delete the user
        driver.findElement(By.xpath("//button[contains(., 'User List')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userList")));
        driver.findElement(By.xpath("//td[text()='" + newUsername + "']/..//button[contains(., 'Edit')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEdition")));
        driver.findElement(By.xpath("//button[contains(., 'Delete')]")).click();
        driver.switchTo().alert().accept();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//td[text()='" + newUsername + "']")));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
