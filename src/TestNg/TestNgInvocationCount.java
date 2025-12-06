package TestNg;

import org.testng.annotations.Test;

public class TestNgInvocationCount {
	@Test(invocationCount = 2)
	public void sanity() 
	{
		System.out.println("sanity");	// sanity should be first 
	}
	@Test(invocationCount = 2)
	public void functionl() {
		
		System.out.println("functionl");
	}
	@Test(invocationCount = 1)
	public void regression() {
		
		System.out.println("regression");	
	}
}
