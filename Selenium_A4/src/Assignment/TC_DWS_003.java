package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_003 extends BasseClass {
	@Test
	public void buildownproduct() {
		driver.findElement(By.linkText("Build your own computer")).click();
		WebElement dropdown1 = driver.findElement(By.id("product_attribute_16_5_4"));
		Select processor = new Select(dropdown1);
		processor.selectByValue("14");
		WebElement dropdown2 = driver.findElement(By.id("product_attribute_16_6_5"));
		Select ram=new Select(dropdown2);
		ram.selectByValue("16");
		driver.findElement(By.xpath("//label[text()='320 GB ']")).click();
		driver.findElement(By.xpath("//label[text()='Windows 7  [+50.00]']")).click();
		driver.findElement(By.xpath("//label[text()='Acrobat Reader  [+10.00]']")).click();
		driver.findElement(By.id("add-to-cart-button-16")).click();
		Reporter.log("after selecting all product details then it will add to cart Successfully",true);
		
	}
	

}
