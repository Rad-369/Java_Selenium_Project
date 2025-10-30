package seleniumwebproject1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SampleTest {
@Test
public void testReciveMail() {
	// Receiving Email code here...
	System.out.println ("Testing Receiving email - @Test");
	}

@Test
public void testSendMail() {
//Sending Email code here...
	System.out.println ("Testing Sending email - @Test");
	}

@BeforeMethod
public void beforeMethod() {
	 System.out.println ("Execute @Test - @BeforeMethod");
}


@BeforeTest
public void beforeTest()
{
	//Login code…
	  System.out.println ("----------------------");
	  System.out.println ("Login to YahooEmail - @BeforeTest ");
	  System.out.println ("----------------------");
  }

@AfterTest
public void afterTest() {
	//Logout code…	
	  System.out.println ("----------------------");
	  System.out.println ("Logout from YahooEmail-@AfterTest");
	  System.out.println ("----------------------");



}
}
