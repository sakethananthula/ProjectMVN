package ProjectMVN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestngTest {

    @Test
    public void test1() throws InterruptedException {

        // Setup driver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("http://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Login
        driver.findElement(By.xpath("//a[@title='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();

        driver.findElement(By.id("input-email")).sendKeys("arun.selenium3@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("Second@123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();

        // Search product
        driver.findElement(By.name("search")).sendKeys("iPhone");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();

        driver.findElement(By.linkText("iPhone")).click();

        // Add to cart
        WebElement quantity = driver.findElement(By.name("quantity"));
        quantity.clear();
        quantity.sendKeys("2");

        driver.findElement(By.id("button-cart")).click();

        // Checkout
        driver.findElement(By.linkText("shopping cart")).click();
        driver.findElement(By.linkText("Checkout")).click();

        // Fill details
        driver.findElement(By.id("input-payment-firstname")).sendKeys("Arun");
        driver.findElement(By.id("input-payment-lastname")).sendKeys("Motoori");

        // Dropdowns
        Select country = new Select(driver.findElement(By.id("input-payment-country")));
        country.selectByVisibleText("United States");

        Select state = new Select(driver.findElement(By.id("input-payment-zone")));
        state.selectByVisibleText("New York");

        driver.findElement(By.id("button-payment-address")).click();

        // Continue steps
        Thread.sleep(2000);
        driver.findElement(By.id("button-shipping-address")).click();

        Thread.sleep(2000);
        driver.findElement(By.id("button-shipping-method")).click();

        driver.findElement(By.name("agree")).click();

        Thread.sleep(2000);
        driver.findElement(By.id("button-payment-method")).click();

        Thread.sleep(2000);
        driver.findElement(By.id("button-confirm")).click();

        // Validation
        Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Your order has been placed!']")).isDisplayed());

        driver.quit();
    }
}