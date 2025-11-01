package dropdowm;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToUseSingleDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/reg");
		//identify all dropdown
		WebElement dayDropdown = driver.findElement(By.id("day"));
		WebElement monthDropdown = driver.findElement(By.id("month"));
		WebElement yearDropdown = driver.findElement(By.id("year"));
		
		//use Select Class
		Select daySelect= new Select(dayDropdown );//Day
		Select  monthSelect = new Select( monthDropdown);//Month
		Select yearSelect = new Select( yearDropdown);//Year
		
		//Call Methods
		
		daySelect.selectByIndex(7);//Day
		monthSelect.selectByValue("8");//Month
		yearSelect.selectByVisibleText("1997");//Year
		
		//Check Whether dropDown is single or MultiSelect
		System.out.println(monthSelect.isMultiple());//false
		
		//Capture all the options in Monthdropdown
		List<WebElement> allMonths = monthSelect.getOptions();
		
		for (WebElement month : allMonths) {
			System.out.println(month.getText());
			monthSelect.selectByVisibleText(month.getText());//magic
			Thread.sleep(2000);
		}
		
		
		
		
		
		
		
		

	}

}
