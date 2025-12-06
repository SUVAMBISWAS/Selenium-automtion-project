package TestNg;

import org.openqa.selenium.By;

import org.testng.annotations.Test;

public class TestCase_25_8_25  extends ParrelelExecution {


@Test
public void test () {
	

	driver.findElement(By.id("email")).sendKeys("Admin");
	driver.findElement(By.id("pass")).sendKeys("Admin@123");
	
}
}
