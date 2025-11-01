package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddCarttWoodenStreet {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions setting = new ChromeOptions();
		setting.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.woodenstreet.com/");

		// close popup
		driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();

		driver.findElement(By.xpath("//p[text()='Sofas']")).click();
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 1800).perform();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//p[text()='Berlin 3 Seater Sofa (Velvet, Indigo Blue)']")));

		driver.findElement(By.xpath("//p[text()='Berlin 3 Seater Sofa (Velvet, Indigo Blue)']")).click();
		driver.findElement(By.xpath("//button[text()='Add to Cart' and @fdprocessedid='wt5omu']")).click();

	}

}
