package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemowebshopDropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Books")).click();
		//identify the dropdown
		WebElement sortBy = driver.findElement(By.id("products-orderby"));
		//use select class
		Select sort = new  Select(sortBy);
		//Call method
		sort.selectByVisibleText("Price: High to Low");
		//Check whether it is single dropdown or multi
		System.out.println(sort.isMultiple());
		
		

	}

}
