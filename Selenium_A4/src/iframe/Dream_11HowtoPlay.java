package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream_11HowtoPlay {

	

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/fantasy-cricket");
		//To handle frame using index
		//driver.switchTo().frame(0);
		
		//To hadle frame using WebElement
		WebElement iframe = driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(iframe);
		
		driver.findElement(By.id("regEmail")).sendKeys("7815834086");
		//To Switch Back
				driver.switchTo().parentFrame();
				//click on How to play
				driver.findElement(By.xpath("//a[text()='How To Play']")).click();
				
				
		
		
		
		
		

	}

}
