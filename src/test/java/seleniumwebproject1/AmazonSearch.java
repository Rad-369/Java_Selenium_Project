package seleniumwebproject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AmazonSearch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		System.out.println("amazon web site launched");
		Thread.sleep(3000);

		//Xpath for searchBox: //*[@id="twotabsearchtextbox"]
		WebElement searchBox = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
		searchBox.sendKeys("iphone"); // sendKeys will type value in //text box
		System.out.println("keyword iphone entered into the text box");
		Thread.sleep(3000);
		// Xpath for goButton: //*[@id="nav-search"]/form/div[2]/div/input
		WebElement goButton = driver.findElement(By.xpath("//*[@id='nav-search']"));
		goButton.click();
		System.out.println("GO button clicked");
		Thread.sleep(8000);
		
// Xpath for amzLogo: //*[@id="nav-logo"]/a[1]/span[1]
		WebElement logoButton = driver.findElement(By.xpath("//*[@id='nav-logo']"));
		logoButton.click();
		System.out.println("Amazon logo button clicked");
		Thread.sleep(5000);
		driver.quit();

		
		
		
	}

}
