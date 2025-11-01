package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class ToHandleDream11 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-cricket");
		
		//To handle frame using index
		//1.driver.switchTo().frame(0);
		
		//2.To Handle frame using name orId
		//driver.switchTo().frame("send-sms-iframe");
		
		//3.To Handle frame Using WebElement
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(iframe);
		driver.findElement(By.id("regEmail")).sendKeys("7815834086");
		
		//To Switch Back
		driver.switchTo().parentFrame();
		
		//2.To switch Back
		//driver.switchTo().defaultContent();
		
		//click on How to play
		driver.findElement(By.xpath("//a[text()='How To Play']")).click();
		

		
		
		

	}

}
