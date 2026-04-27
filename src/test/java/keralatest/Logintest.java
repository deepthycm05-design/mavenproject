package keralatest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import keralapage.Loginpage;

public class Logintest {
	
	WebDriver driver;
	Loginpage efg;
	
	@BeforeTest
	
	public void setup() {
		driver=new EdgeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	public void testmethod() {
	efg=new Loginpage(driver);
		efg.setvalues();
		efg.loginbutton();
		
	}

	@Test(priority=2)
	
	public void titleverification() {
		String actualtitle=efg.title();
		String expectedtitle="Kerala property";

		System.out.println(actualtitle);

		if(actualtitle.equalsIgnoreCase(expectedtitle)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	
	@Test(priority=3)
	
	public void loginvalid() {
		String expectedURL="https://keralaproperty.in/member/login/";
		String actualURL=efg.loginvalidation();
		
		if(expectedURL.equals(actualURL)) {
			System.out.println("Login successful");
			
		}
		
		else {
			System.out.println("Login unsuccessful");
		}
	}
	
	@AfterTest
	
	public void teardown() {
		driver.quit();
	}
	
	}

