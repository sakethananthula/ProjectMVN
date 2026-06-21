package ProjectMVN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MvnClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriverManager.chromedriver().setup(); 
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("saketh123@gmail.com");
		
		driver.findElement(By.xpath("(//input[@type='password'])")).sendKeys("Saketh@123");
		
		driver.findElement(By.xpath("(//input[@type='submit'])")).click();
		
		Thread.sleep(1000);
		
		System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']|//a[text90='Account']")).isDisplayed());
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Iphone");
		
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		System.out.println(driver.findElement(By.xpath("//*[@class='product-thumb']|//a[contains(text(),'iphone')]")).isDisplayed());
		
		driver.findElement(By.linkText("iPhone")).click();
		
		System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']|//a[contains(text(),'iphone')]")).isDisplayed());
		
	WebElement quantity = driver.findElement(By.id("input-quantity"));
	
   quantity.clear();
   
   driver.findElement(By.id("input-quantity")).sendKeys("2");
   
   driver.findElement(By.id("button-cart")).click();
   
   
		
		driver.quit();
	}

}
