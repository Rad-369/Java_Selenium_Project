package seleniumwebproject1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CNN {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();

		//driver.manage().timeouts().implicitlyWait(400000, TimeUnit.SECONDS); // It will wait 40 seconds if the element is not present for all the "driver" commands, so that you no need to specify "Thread.sleep(40000);" in multiple places (40 seconds).

		driver.get("http://cnn.com"); // this will launch cnn.com website

		// TC#1: check the url of politics link
		String url=driver.findElement(By.xpath("//a[text()='Politics']")).getAttribute("href");
		System.out.println(url); //This will print the URL of Politics (https://www.cnn.com/politics)

		// TC#2: click politics link
		driver.findElement(By.xpath("//a[text()='Politics']")).click();  // This will click Politics link.
		System.out.println(driver.getTitle()); // Get the title of the page

		driver.quit(); // close the browser

	}

}
