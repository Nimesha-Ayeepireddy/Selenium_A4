package advanceSelenium;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnDependsOnMethods {
	
	@Test
	public void createAccount(){
		Reporter.log("Account got created", true);
	}
	@Test
	public void editAccount() {
		Reporter.log("Account got edited", true);
		
	} 
	@Test(dependsOnMethods = { "editAccount", "createAccount"})
	public void deleteAccount() {
		Reporter.log("Account got deleted", true);
	}

}
