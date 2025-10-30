package seleniumwebproject1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestAppFF {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver fd = new FirefoxDriver(); 
		fd.get("https://www.amazon.com"); 
		System.out.println(fd.getTitle());
Thread.sleep(5000);
		fd.quit();


	}

}
