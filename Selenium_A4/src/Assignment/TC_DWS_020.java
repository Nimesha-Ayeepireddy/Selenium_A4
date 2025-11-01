package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_020 extends BasseClass {
	@Test
	public void myAccountTochangePassword() {
		driver.findElement(By.linkText("My account")).click();
		driver.findElement(By.linkText("Change password")).click();
		WebElement oldpasswordtextfield = driver.findElement(By.id("OldPassword"));
		oldpasswordtextfield.clear();
		oldpasswordtextfield.sendKeys("Selenium@123");
		WebElement newpassword = driver.findElement(By.id("NewPassword"));
		newpassword.clear();
		newpassword.sendKeys("nimesha@123");
		WebElement cfPassword = driver.findElement(By.id("ConfirmNewPassword"));
		cfPassword.clear();
		cfPassword.sendKeys("nimesha@123");
		driver.findElement(By.xpath("//input[@value='Change password']")).click();
		Reporter.log("password was changed",true);
		
		
		
		
	}

}
