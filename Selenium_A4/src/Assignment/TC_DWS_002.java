package Assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_002 extends BasseClass {
	@Test
	public void viewproductdetails() throws IOException{
		driver.findElement(By.linkText("14.1-inch Laptop")).click();
		Reporter.log("product details got opened",true);
		driver.findElement(By.id("add-to-cart-button-31")).click();
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/computer.jpg");
		FileHandler.copy(temp, src);
		Reporter.log("Successfully product got add to Cart", true);
	}

}
