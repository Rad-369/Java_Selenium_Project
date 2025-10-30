package seleniumwebproject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Ebay {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		System.out.println("ebay web site launched");
		Thread.sleep(3000);

		//Xpath for searchBox: //*[@id="twotabsearchtextbox"]
		WebElement searchBox = driver.findElement(By.xpath("//*[@id=\'gh-ac\']"));
		searchBox.sendKeys("iphone"); // sendKeys will type value in //text box
		System.out.println("keyword iphone entered into the text box");
		Thread.sleep(3000);
		// Xpath for goButton: //*[@id="nav-search"]/form/div[2]/div/input
		WebElement searchButton = driver.findElement(By.xpath("//*[@id='gh-search-btn']"));
		
	searchButton.click();
		System.out.println("search button clicked");
		Thread.sleep(8000);
		
// Xpath for ebayLogo: //*[//*[@id="gh-logo"]/g/path[3]"]/a[1]/span[1]
		WebElement logoButton = driver.findElement(By.xpath("//*[@id='gh-logo']"));
		logoButton.click();
		System.out.println("ebay logo button clicked");
		Thread.sleep(5000);
		driver.quit();

	}

}
