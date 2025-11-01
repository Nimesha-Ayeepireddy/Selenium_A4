package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToClearMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		Thread.sleep(2000);
		//Enter Username
		WebElement usernameTextfield = driver.findElement(By.id("username"));
		usernameTextfield.clear();
		Thread.sleep(2000);
		usernameTextfield.sendKeys("Nimesha123@gmail.com");

	}

}
