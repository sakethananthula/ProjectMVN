package TestNG;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test1 {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // Text fields
        driver.findElement(By.id("name")).sendKeys("Saketh");
        driver.findElement(By.id("email")).sendKeys("saketh@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9999999999");

        // Textarea
        driver.findElement(By.xpath("//*[@id='textarea']")).sendKeys("hyd");

        // Checkbox (first one)
        driver.findElement(By.xpath("(//input[@class='form-check-input'])[1]")).click();

        // Radio button
        driver.findElement(By.xpath("//input[@id='sunday']")).click();
        
         WebElement country = driver.findElement(By.id("country"));
         Select select = new Select(country);
         select.selectByVisibleText("Canada");
         
        WebElement color = driver.findElement(By.id("colors"));
        select = new Select(color);
        select.selectByVisibleText("Yellow");
        
         driver.findElement(By.xpath("//input[@id='datepicker']")).click();
         
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     WebElement date = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='20']")));
        		
        date.click();
         
//         driver.findElement(By.id("txtDate")).click();
//         WebElement month = driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
//         select =new Select(month);
//         select.selectByIndex(2);
//         
//        WebElement year = driver.findElement(By.xpath("ui-datepicker-year"));
//         select  = new Select(year);
//         select.selectByVisibleText("2022");
//         
//         driver.findElement(By.xpath("//*[@class='ui-state-default ui-state-hover']")).click();
//         
        driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Hi");
        driver.findElement(By.className("wikipedia-search-button")).click();
        driver.findElement(By.linkText("Hi")).click();
        driver.findElement(By.linkText("History")).click();
        
        driver.findElement(By.xpath("//button[@class='start']")).click();
        driver.findElement(By.xpath("//button[@name='stop']")).click();
        
        driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
       Alert simplealrt = driver.switchTo().alert();
       System.out.println(simplealrt.getText());
       simplealrt.accept();
       
       driver.findElement(By.id("confirmBtn")).click();
      Alert confirm = driver.switchTo().alert();
      System.out.println(confirm.getText());
      confirm.dismiss();
      
      driver.findElement(By.id("promptBtn")).click();
      Alert promt = driver.switchTo().alert();
     promt.sendKeys("Saketh");
     promt.accept();
     
   
    WebElement action = driver.findElement(By.xpath("//button[text()='Point Me']"));
     Actions actions = new Actions((WebDriver) action);
     actions.moveToElement(action).perform();
        
         
         driver.quit();
	}
}
