package seleniumwebproject1;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class annotation {
	 @BeforeClass
	 public void launchBrowser()
	 {
		 Reporter.log("lanuch browser",true);
		 Reporter.log("entring application",true);
		 }
	 @AfterMethod
	 public void logoutApp()
	 {
		 Reporter.log("successfully closed application",true);
		 }
	 @BeforeMethod
	 public void enterUrl()
	 {
		 Reporter.log("Enter userName and password",true);
		 Reporter.log("Click on login button",true); }
	 @Test
	 public void validateLoginPage()
	 {
		 Reporter.log("successfully landed to the home page",true);
		 }
	 @AfterClass
	 public void closeBrowser()
	 {
		 Reporter.log("successfully closed browser",true);
		 
	 }
}
