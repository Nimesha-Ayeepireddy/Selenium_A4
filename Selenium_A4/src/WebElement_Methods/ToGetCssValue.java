package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToGetCssValue {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.actitime.com/");
		Thread.sleep(3000);
		WebElement tryActitimeElement = driver.findElement(By.linkText("Try actiTIME for Free"));
		System.out.println(tryActitimeElement.getCssValue("border-radius"));
		System.out.println(tryActitimeElement.getCssValue("font-size"));
		System.out.println(tryActitimeElement.getCssValue("font-family"));
		System.out.println(tryActitimeElement.getCssValue("background-color"));

	}

}



