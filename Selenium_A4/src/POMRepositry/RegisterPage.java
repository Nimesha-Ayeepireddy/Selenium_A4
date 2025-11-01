package POMRepositry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	

	//Constructor
	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(id="gender-female")
	private WebElement gender;
	
	@FindBy(id="FirstName")
	private WebElement Firstname;
	
	@FindBy(id="LastName")
	private WebElement Lastname;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement password;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confirmpassword;
	
	@FindBy(id="register-button")
	private WebElement registerButton;
	
	public WebElement getGender() {
		return gender;
	}
	public WebElement getFirstname() {
		return Firstname;
	}
	public WebElement getLastname() {
		return Lastname;
	}
	public WebElement getEmail() {
		return email;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getConfirmpassword() {
		return confirmpassword;
	}
	public WebElement getRegisterButton() {
		return registerButton;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
	