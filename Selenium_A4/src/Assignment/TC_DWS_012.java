package Assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_012 extends BasseClass{
	@Test
	public void deleteAccount() {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//input[@value='Add new']")).click();
		WebElement firstname = driver.findElement(By.id("Address_FirstName"));
		firstname.clear();
		firstname.sendKeys("nimesha");
		WebElement lastname= driver.findElement(By.id("Address_LastName"));
		lastname.clear();
		lastname.sendKeys("reddy");
		WebElement mail = driver.findElement(By.id("Address_Email"));
		mail.clear();
		mail.sendKeys("selenium666@gmail.com");
		WebElement countrydropdown = driver.findElement(By.id("Address_CountryId"));
		Select d1 = new Select(countrydropdown);
		d1.selectByVisibleText("India");
		WebElement statedropdown = driver.findElement(By.id("Address_StateProvinceId"));
		Select d2 = new Select(statedropdown);
		d2.selectByVisibleText("Other (Non US)");
		WebElement city = driver.findElement(By.id("Address_City"));
		city.clear();
		city.sendKeys("Banglore");
		WebElement address = driver.findElement(By.id("Address_Address1"));
		address.clear();
		address.sendKeys("Marathahalli");
		WebElement pin = driver.findElement(By.id("Address_ZipPostalCode"));
		pin.clear();
		pin.sendKeys("513827");
		WebElement phNumber=driver.findElement(By.id("Address_PhoneNumber"));
		phNumber.clear();
		phNumber.sendKeys("7815834890");
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		driver.findElement(By.xpath("(//input[@value='Delete'])[1]")).click();
		Reporter.log("Successfully create my Account-Address",true);
		// handle popup
		Alert ref = driver.switchTo().alert();
		ref.accept();
		Reporter.log("delete the address from my Account page",true);
		
	}

}
