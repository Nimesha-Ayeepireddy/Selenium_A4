package Screenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToTakeScreenshotsOfAnElement {
	public static void main(String[]args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		Thread.sleep(4000);
		
		//webElement
		File temp = driver.findElement(By.xpath("//img[@class='sc-yvzia9-6 hxTfPc']")).getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/zomatoLogo.jpeg");
		FileHandler.copy(temp, src);
		
	}

}
