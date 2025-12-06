package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginToFb {
	//declaration
	
	@FindBy(id="email")
	private WebElement usn;
	
	@FindBy(id="pass")
	private WebElement pwd;
	
	@FindBy(name="login")
	private WebElement loginBtn;
	//initialization
	public LoginToFb (WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	//utilization

	public void enterUsn() {
		usn.sendKeys("abc");

	
		
		
	}
public void enterPwd() {
		pwd.sendKeys("admin123");
		
	}
public void clickLoginBtn() {
	loginBtn.click();
	
}
}
