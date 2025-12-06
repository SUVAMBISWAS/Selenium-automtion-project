package TestNg;

import org.testng.annotations.Test;

public class TestNgExample {
	@Test
	public void sanity() 
	{
		System.out.println("sanity");	// sanity should be first 
	}
	
	@Test
	public void functionl() {
		
		System.out.println("functionl");
	}
	
	@Test
	public void regression() {
		
		System.out.println("regression");	
	}
	
}
