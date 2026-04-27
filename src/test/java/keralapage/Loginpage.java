package keralapage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ulogin\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"upass\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")WebElement login;
	
	
	public void setvalues() {
		username.sendKeys("Abcdef");
		password.sendKeys("12345");
	}
public void loginbutton() {
	login.click();
}

public String title() {
return driver.getTitle();
}
public String loginvalidation() {
	return driver.getCurrentUrl();
}



public Loginpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
}
