package seleniumwebproject1;

import java.util.List;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Dynamiclinks {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
	
		
		   
		        WebDriver driver = new FirefoxDriver();
		        driver.manage().window().maximize();

		        driver.get("https://www.ebay.com/");

		        WebElement dropList = driver.findElement(By.xpath("//*[@id='gh-cat']"));
		        Select dropdown = new Select(dropList);
		        dropdown.selectByVisibleText("Books");

		        List<WebElement> options = dropList.findElements(By.tagName("option"));
		        System.out.println("Total options -> " + options.size());

		        for (WebElement option : options) {
		            System.out.println(option.getText() + " -- " + option.getAttribute("selected"));
		        }

		        driver.quit();
		    }
		
	}


