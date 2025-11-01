package Assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_017  extends BasseClass{
	@Test
	public void identifytocartdefect() throws InterruptedException, IOException {
		driver.findElement(By.partialLinkText("Jewelry")).click();
		JavascriptExecutor je = (JavascriptExecutor)driver;
		je.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/defect.jpg");
		FileHandler.copy(temp,src);
		Reporter.log("there is no addtocart button for some products",true);
	}

}
