package AlertPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToAvoidFileUploadPopUp {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=23531");
		
		//Click on Im Experienced
		driver.findElement(By.xpath("//h2[contains(text(), 'experienced')]")).click();
		
		//To Upload resumae
		driver.findElement(By.id("resumeUpload")).sendKeys("C:\\Users\\Nikhitha\\Downloads\\resume.pdf");
		
	

	}

}
