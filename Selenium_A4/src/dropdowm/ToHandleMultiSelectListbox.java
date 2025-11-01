package dropdowm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleMultiSelectListbox {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/select-menu");
		//identify listBox
		WebElement listbox = driver.findElement(By.id("cars"));
		//use select class
		Select multiselect = new Select(listbox);
		//Check whether listbox is single or multiselect
		System.out.println(multiselect.isMultiple());//true
		//Select
		multiselect.selectByIndex(0);
		multiselect.selectByValue("audi");
		Thread.sleep(2000);
		//multiselect.deselectByIndex(0);
		//multiselect.deselectByValue("audi");
		multiselect.deselectAll();
		
		

	}

}
