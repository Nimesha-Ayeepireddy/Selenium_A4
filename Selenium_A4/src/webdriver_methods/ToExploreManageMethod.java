package webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreManageMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com/");
		//driver.manage().window().maximize();
		//Thread.sleep(3000);
		
		//to fullscreen
		//driver.manage().window().fullscreen();
		//To Capture size of the Browser
		//Dimension sizeOfTheBrowser = driver.manage().window().getSize();
		//System.out.println(sizeOfTheBrowser);
		//System.out.println(sizeOfTheBrowser.getWidth());
		//System.out.println(sizeOfTheBrowser.getHeight());
		
		//To set size to the Browser
		//Dimension d = new Dimension(500, 800);
		//driver.manage().window().setSize(d);
		
		//driver.manage().window().setSize(new Dimension(500,700));
		
		
		//To capture position of the Browser
		
		//*Point positionOfTheBrowser = driver.manage().window().getPosition();
		//*System.out.println(positionOfTheBrowser);
		
		//To set position
		Point P = new Point(150,150);
		driver.manage().window().setPosition(P);
		
		driver.manage().window().setPosition(new Point(150,100));

	}

}
