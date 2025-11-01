package WebElement_Methods;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreBooleanMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.instagram.com/");
		//Thread.sleep(3000);
		/*WebElement loginbutton = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println("....Before Entering Data.....");
		System.out.println(loginbutton.isDisplayed());//true(loginpage is displayed)
		System.out.println(loginbutton.isEnabled());//false  (loginPage is not selected)
		System.out.println("===========================================");
		
		
		System.out.println("....After Entering Data.....");
		driver.findElement(By.name("username")).sendKeys("Nimesha@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Nimesha_123");
		
		
		
		
		System.out.println(loginbutton.isDisplayed());//true
		System.out.println(loginbutton.isEnabled());//false*/
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		WebElement radioButton = driver.findElement(By.id("pollanswers-1"));
		System.out.println(".....Before Clicking.....");
		System.out.println(radioButton.isSelected());//false
		radioButton.click();//select that radioButton
		
		System.out.println("..... After Clicking.....");
		System.out.println(radioButton.isSelected());//True
		
	
		
		
		
				
	

	}

}
