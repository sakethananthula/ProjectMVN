package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestngpracticeTest {
	@BeforeMethod
	public void setup() {
		
		System.out.println("Here we will launch web driver and open browser");
	}
	
	@AfterMethod
	
	public void close() {
		
		System.out.println("Here we will close the broser");
	}
	
	@Test(priority=1)
	public void test2() {
		
		System.out.println("This is one");
		
	}
	
	@Test
	public void test3() {
		
		System.out.println("This is two");
	}
	@Test
	public void test4() {
		
		System.out.println("This is three");
	}
	}
	
	
	


