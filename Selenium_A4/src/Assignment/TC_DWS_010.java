package Assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_010 extends BasseClass  {
	@Test
	public void addcomparelist() throws IOException{
		driver.findElement(By.partialLinkText("Digital downloads")).click();
		driver.findElement(By.linkText("Music 2")).click();
		driver.findElement(By.xpath("//input[@value='Add to compare list']")).click();
		String expectedpage = "Compare products";
		String actualpage = driver.findElement(By.xpath("//h1[text()='Compare products']")).getText();
		if(expectedpage.equals(actualpage)) {
			Reporter.log("product successfully add to the compare products",true);
			
		}else {
			Reporter.log("product does not add to the compare products page",true);
		}
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/productspage.jpg");
		FileHandler.copy(temp, src);
		
	}

}
