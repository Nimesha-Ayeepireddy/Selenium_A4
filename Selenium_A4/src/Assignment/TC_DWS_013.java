package Assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_013 extends BasseClass {
	@Test
	public  void removeProductFromcomparelist() throws IOException {
		driver.findElement(By.partialLinkText("Electronics")).click();
		driver.findElement(By.partialLinkText("Cell phones")).click();
		driver.findElement(By.linkText("Phone Cover")).click();
		//handle dropdown
		WebElement manufacture = driver.findElement(By.name("product_attribute_80_2_37"));
		Select d1 = new Select(manufacture);
		d1.selectByValue("113");
		WebElement color = driver.findElement(By.id("product_attribute_80_1_38"));
		Select d2=new Select(color);
		d2.selectByVisibleText("Yellow");
		//added to compare wishlist
		driver.findElement(By.xpath("//input[@value='Add to compare list']")).click();
		String expectedData = "Compare products";
		String actualData = driver.findElement(By.xpath("//h1[text()='Compare products']")).getText();
		Assert.assertEquals(actualData, expectedData);
		Reporter.log("product successfully added to the compare products page",true);
		//remove from compare wishlist
		driver.findElement(By.xpath("//input[@title='Remove']")).click();
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorshots/removeproduct.jpg");
		FileHandler.copy(temp, src);
		Reporter.log("Product remove from the Compare products",true);
		
		
		
	}

}
