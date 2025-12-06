package TestNg;

import org.testng.annotations.Test;

public class TestNgTimeOut {
	@Test(timeOut = 2100)
	public void sanity() throws InterruptedException 
	{
		Thread.sleep(2000);
		System.out.println("sanity");	// sanity should be first 
	}
	@Test()
	public void functionl() {
		
		System.out.println("functionl");
	}
	@Test()
	public void regression() {
		
		System.out.println("regression");	
	}
}
