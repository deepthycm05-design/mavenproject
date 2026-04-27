package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import swagpagepackage.Homepage;
import swagpagepackage.Loginpage;

public class Baseclass {
	
	public static WebDriver driver;//to access webdriverdriver in all class
	public Homepage abc;
	public Loginpage abcd;
	 
	@BeforeClass
	public void setup() {
		
	driver=new EdgeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
}

}
