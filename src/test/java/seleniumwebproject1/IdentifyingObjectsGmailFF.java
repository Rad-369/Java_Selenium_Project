package seleniumwebproject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class IdentifyingObjectsGmailFF {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver(); //
		
		driver.manage().window().maximize(); // this will maximize the window
				driver.get("http://gmail.com");
				System.out.println("gmail.com opened");
				
		// Below are all new selenium web driver commands
				WebElement emailField =driver.findElement(By.id("identifierId"));//this will identify the email text box
				emailField.clear(); // this will clear the default value in the email id text box.
				System.out.println("Email field cleared");
				
				emailField.sendKeys("qa@gmail.com"); // This will type value in a emailField text box
				System.out.println("qa@gmail.com entered into email field");
				Thread.sleep(3000);
				emailField.clear();
				System.out.println("Email field cleared");
				
				WebElement nextButton = driver.findElement(By.id("identifierNext"));
				nextButton.click();
				Thread.sleep(3000);
				System.out.println("Next button clicked");
				
				driver.quit();
				System.out.println("Browser closed");

	}

}
