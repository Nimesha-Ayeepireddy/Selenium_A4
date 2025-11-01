package webdriver_methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreNavigateMethods {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		//Launch
		
		ChromeDriver driver = new ChromeDriver();
		
		//To maximize
		driver.manage().window().maximize();
		
		//navigate by string url
		
	//	driver.navigate().to("https://www.instagram.com/");
		
		//Navigate using URL url
		//driver.navigate().to(new URL("https://www.instagram.com/"));
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);//wait for 3 sec
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		
		
		//Navigate
		
		Navigation nav = driver.navigate();
		nav.back();//facebook
		Thread.sleep(3000);
		nav.forward();// instagram
		
		
		Thread.sleep(3000);
		nav.refresh();// instagram will be reloaded

	}

}
