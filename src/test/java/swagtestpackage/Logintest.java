package swagtestpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepackage.Baseclass;
import swagpagepackage.Loginpage;

public class Logintest extends Baseclass {
	
	
@Test(priority=1)
public void testlogin(){
	
	 abcd=new Loginpage(driver);
	abcd.setvalues();
	abcd.submit();
	
}
@Test(priority=2)	
public void titleverification() {
String actualtitle=abcd.title();
String expectedtitle="Swag labs";

System.out.println(actualtitle);

if(actualtitle.equalsIgnoreCase(expectedtitle)) {
	System.out.println("Pass");
}
else {
	System.out.println("Fail");
}
}

}
