package swagtestpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import swagpagepackage.Homepage;
import swagpagepackage.Loginpage;

public class Hometest extends Baseclass {

	
@Test(priority=1)	

public void loginmethod() throws Exception {
	abcd=new Loginpage(driver) ;
		abcd.setvalues();
		abcd.submit();
	Thread.sleep(3000);
}
	
	
	@Test(priority=2)
	public void testmethod() {
		 abc=new Homepage(driver);
		 abc.cartmethod();
		 
	}
}
