package seleniumwebproject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class YahooMail {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
			
		driver.get("https://mail.yahoo.com");

		String text1 = driver.findElement(By.id("login-username")).getAttribute("placeholder");
		System.out.println(text1); // this will print the default value there in the text box (ex: Username, email, or mobile)
           
		driver.findElement(By.id("login-username")).sendKeys("abc@yahoo.com"); // this will enter abc@yahoo.com in the text box.
		String text2 = driver.findElement(By.id("login-username")).getAttribute("value");
		
		System.out.println(text2); // this will print the value entered in username text box (ex: abc@yahoo.com)
		
		String text3 = driver.findElement(By.id("login-signin")).getAttribute("value");
		
		System.out.println(text3);
		// this will print the name/value in the login/next button (ex: Next)
		
		driver.quit();

	}

}
