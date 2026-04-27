package swagpagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement addtocart;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement cart;
	
	
	public void cartmethod() {
		addtocart.click();
		cart.click();
	}
	
	public Homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
}
