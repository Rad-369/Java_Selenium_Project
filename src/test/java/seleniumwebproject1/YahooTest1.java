package seleniumwebproject1;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class YahooTest1 {
	@Test
	  public void testReciveMail() {
		// selenium code here...
		System.out.println ("Test - Testing Receiving email");
		}

	  @Test
	  public void testSendMail() {
	  // selenium code here...
	  System.out.println ("Test - Testing Sending email");
	  }



	@BeforeSuite // once before executing all tests in all java files
	public void initializeTest() {
	System.out.println ("BeforeSuite - Test Execution started");
	}

	@AfterSuite
	public void shutDownSelenium() {
	// Stop/shutdown selenium server 
	System.out.println ("AfterSuite - Test Execution stopped");
	}

	@BeforeTest // before executing all test cases
	public void openBrowser () {
	System.out.println ("BeforeTest – Open Browser");
	System.out.println ("__________________________");
	}

	@AfterTest // after executing all test cases
	public void closeBrowser() {
	System.out.println("AfterTest – Close Browser");
	}



	@BeforeMethod // before executing every test
	public void Login() {
	System.out.println ("__________________________");
	System.out.println ("BeforeMethod- Login");
	}

	@AfterMethod
	public void Logout() {
	System.out.println ("AfterMethod - Logout");
	System.out.println ("__________________________");
	
	}
}
