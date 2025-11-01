package advanceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ToLearnDataProvider {
	@DataProvider(name="cred")
	public String[][]toSendData(){
		String[][]data = {
				
				{"nimesha@gmail.com","nimesha@123"},
				{"nikhitha@gmail.com","nikhitha@234"},
				{"Chintu@gmail.com","Chintu@123"},
		};
		
		return data;
		
	}
	@Test(dataProvider = "cred")
	public void testCase(String username, String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("username");
		driver.findElement(By.id("pass")).sendKeys("password");
	}
	

}
