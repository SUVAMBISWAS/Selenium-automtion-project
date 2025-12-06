package TestNg;

import org.testng.annotations.Test;

public class TestNgEnabled {
	@Test(enabled = false)
	public void sanity() throws InterruptedException 
	{
		Thread.sleep(2000);
		System.out.println("sanity");	// sanity should be first 
	}
	@Test(enabled = true)
	public void functionl() {
		
		System.out.println("functionl");
	}
	@Test(enabled = false)
	public void regression() {
		
		System.out.println("regression");	
	}

}
        