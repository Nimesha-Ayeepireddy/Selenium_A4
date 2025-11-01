package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_014 extends BasseClass {
	@Test
	public void blogTocomment() {
		driver.findElement(By.linkText("Blog")).click();
		driver.findElement(By.linkText("Online Discount Coupons")).click();
		driver.findElement(By.id("AddNewComment_CommentText")).sendKeys("Website working is good");
		driver.findElement(By.name("add-comment")).click();
		//get return message
		String capturethemessage = driver.findElement(By.xpath("//div[text()='Blog comment is successfully added.']")).getTagName();
		Reporter.log(capturethemessage, true);
	}

}
