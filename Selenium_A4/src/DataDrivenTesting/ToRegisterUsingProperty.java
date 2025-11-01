package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToRegisterUsingProperty {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./testData/registerData.properties");
		
		Properties prop = new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String FIRSTNAME = prop.getProperty("firstname");
		String LASTNAME = prop.getProperty("lastname");
		String EMAIL =  prop.getProperty("email");
		String pW = prop.getProperty("password");
		String CPW = prop.getProperty("confirmpassword");
		
		//test script
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys(FIRSTNAME);
		driver.findElement(By.id("LastName")).sendKeys(LASTNAME);
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		driver.findElement(By.id("Password")).sendKeys(pW);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CPW);
		driver.findElement(By.id("register-button")).click();
		
		
		
		
		
		
		
		
		
		

	}

}
