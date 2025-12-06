package Pom;

import org.testng.annotations.Test;

public class MainTest extends BeforeAndAfter {
	
	@Test
	public void logInToFb() {
		
		LoginToFb lfb= new LoginToFb(driver);// calling the constructor first on initialization process
		lfb.enterUsn();
		lfb.enterPwd();
		lfb.clickLoginBtn();
	}

}
