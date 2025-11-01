package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_007  extends BasseClass{
	@Test(priority=1)
	public void addproductToCart() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Books"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']"))).click();
		Reporter.log("product add to the cart successfully",true);
  }
	/*@Test(priority=2)
	public void checkoutasguest(){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Shopping cart']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("termsofservice"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Checkout as Guest']"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("BillingNewAddress_FirstName"))).sendKeys("Nimesha");
		driver.findElement(By.id("BillingNewAddress_LastName")).sendKeys("Reddy");
		driver.findElement(By.id("BillingNewAddress_Email")).sendKeys("selenium666@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//driver.findElement(By.id("BillingNewAddress_Company")).sendKeys("DELL");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
		WebElement dropdown1  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("BillingNewAddress_CountryId")));
		Select countryname = new Select(dropdown1);
		countryname.selectByVisibleText("India");
		WebElement dropdown2 =wait.until(ExpectedConditions.visibilityOfElementLocated (By.id("BillingNewAddress_StateProvinceId")));
		Select state = new Select(dropdown2);
		state.selectByVisibleText("Other (Non US)");
		driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Banglore");
		driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Marathahalli");
		driver.findElement(By.id("BillingNewAddress_Address2")).sendKeys("Marathahalli");
		driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("560037");
		driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9866093156");
		driver.findElement(By.id("BillingNewAddress_FaxNumber")).sendKeys("91-78-678-1123");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@class='button-1 new-address-next-step-button'])[1]"))).click();
		Reporter.log("address add Successfully",true);
		
	}*/

}
