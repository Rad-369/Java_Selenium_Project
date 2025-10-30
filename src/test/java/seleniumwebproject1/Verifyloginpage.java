package seleniumwebproject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Verifyloginpage {

@Test
public void validateloginpage() {
	WebDriver driver =new FirefoxDriver();
	driver.get("https://magnus.jalatechnologies.com/");
	
	driver.findElement(By.id("UserName")).sendKeys("training@jalaacademy.com");
	driver.findElement(By.id("Password")).sendKeys("jobprogram");
	driver.findElement(By.id("btnLogin")).click();
			
	String getHomePageTitle = driver.getTitle();
	System.out.println("title is:"+ getHomePageTitle);
	if(getHomePageTitle.equals("Magnus")) {
		System.out.println("TC passed");
	}
	else
	{
		System.out.println("TC Failed");
	}
	
}
	
}
