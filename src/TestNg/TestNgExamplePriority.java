package TestNg;

import org.testng.annotations.Test;

public class TestNgExamplePriority {

	@Test(priority = 1)
	public void sanity() 
	{
		System.out.println("sanity");	// sanity should be first 
	}
	@Test(priority = 3)
	public void functionl() {
		
		System.out.println("functionl");
	}
	@Test(priority = 2)
	public void regression() {
		
		System.out.println("regression");	
	}
}
