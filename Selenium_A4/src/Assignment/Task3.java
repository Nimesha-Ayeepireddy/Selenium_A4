package Assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.olivegarden.com/");
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		driver.manage().window().setSize(new Dimension(500,500));
		driver.close();
		

	}

}
