package ProjectMVN;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Testng2Test {
	@BeforeMethod
	public void setup() {
		
		System.out.println("Here we will launch web driver and open browser");
	}
	
	@Test(priority=1)
	
	public void close() {
		
		System.out.println("Here we will close the broser");
	}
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
	
	
	


