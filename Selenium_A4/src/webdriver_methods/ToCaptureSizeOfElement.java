package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSizeOfElement {

	public static void main(String[] args) throws InterruptedException {
	 ChromeDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 
	 driver.get("https://www.instagram.com/");
	 Thread.sleep(3000);
	 Dimension sizeOfTheElement = driver.findElement(By.xpath("//input[@name='username']")).getSize();
	 System.out.println(sizeOfTheElement);
	 System.out.println(sizeOfTheElement.getWidth());
	 System.out.println(sizeOfTheElement.getHeight());

	}

}
