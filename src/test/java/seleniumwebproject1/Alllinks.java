package seleniumwebproject1;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Alllinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);

//driver.manage().timeouts().implicitlyWait(10000, TimeUnit.SECONDS);	

driver.get("http://bbc.com");

	List<WebElement> allLinks = driver.findElements(By.tagName("a")); // "a" (anchor tag) is common property between all the links in the web page (use inspect to check that). You will get all the links in the list.
	System.out.println("Total links -> "+ allLinks.size()); // this will print the total number of tags ex: 299 (as of Oct 30th 2017)

//*******************************	
// Print 100th link (index starts from 0)
	WebElement link100 = allLinks.get(99);
	System.out.println(link100); // this will print the URL (ex:cnn.com/politics)
	System.out.println(link100.getText()); // this will print the name of the link (ex: Politics)
	System.out.println("--- Above is the 100th LINK------");
//*******************************



	// Print all the links in the web page
	for(int i=0;i<allLinks.size();i++){
		System.out.println(allLinks.get(i).getText()+" ---- "+allLinks.get(i).isDisplayed()); //isDisplayed will check whether the element (ex: link) visible to the user or not.
	// Some of the links will come out to be blank due to hidden, no text for the link since it's an image etc.."?" means links are in other language. False will show, if web element is not visible.
	}
	
	driver.quit(); // close the browser

	}

}
