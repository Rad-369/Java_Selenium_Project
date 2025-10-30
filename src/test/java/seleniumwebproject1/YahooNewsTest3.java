package seleniumwebproject1;

import org.testng.SkipException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class YahooNewsTest3 {
	@BeforeTest // **
	public void xyz(){
		System.out.println ("Before Executing Yahoo News Test");
		throw new SkipException("Skipping the test because this is not part of regression test for this release");
		
	}
	
	@Test // **
	public void testNews(){
	System.out.println("ABCDEF");
	//throw new SkipException("Skipping the test because this is not part of regression test for this release");
		
	}
	
	@AfterTest // **
	public void pqr(){
		System.out.println ("After Executing Yahoo News Test");
//		throw new SkipException("Skipping the test because this is not part of regression test for this release");
	}
}
