package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToGetBaskinRobbins {

	public static void main(String[] args) {
		
		//Launch browser
		ChromeDriver driver = new ChromeDriver();
		
		//get baskin robbins
		driver.get("https://baskinrobbinsindia.com/");
		
		//get title of baskin robbins
		String titleOfBaskinRobbins = driver.getTitle();
		System.out.println(titleOfBaskinRobbins);
		// capture the url
		String urlOfTheBaskinRobbins = driver.getCurrentUrl();
		System.out.println(urlOfTheBaskinRobbins);
		

	}

}
