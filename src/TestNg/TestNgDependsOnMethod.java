package TestNg;

import org.testng.annotations.Test;

public class TestNgDependsOnMethod {
	@Test()
	public void sanity() 
	{
		System.out.println("sanity");	// sanity should be first 
	}
	@Test(dependsOnMethods ="sanity")
	public void functionl() {
		
		System.out.println("functionl");
	}
	@Test()
	public void regression() {
		
		System.out.println("regression");	
	}

}
