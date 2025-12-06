package TestNg;


import org.testng.annotations.Test;

public class Bhai extends Practice{
	
@Test
public void getUrl() {
	
	
	System.out.println(driver.getCurrentUrl());
}
@Test
public void getTitle() {
	
	
	System.out.println(driver.getTitle());
}

@Test
public void getSourceCode() {
	
	
	System.out.println(driver.getPageSource());
}

}
