package Assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUpdemoWebshop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//Click on Search button
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		//To handle AlertPopUp
		Alert searchpopup = driver.switchTo().alert();
		System.out.println(searchpopup.getText());
		searchpopup.accept();
		
		
				
		
		
	}
}
