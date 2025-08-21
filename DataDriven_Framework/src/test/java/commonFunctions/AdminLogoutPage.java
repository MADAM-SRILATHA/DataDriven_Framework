package commonFunctions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLogoutPage {
	@FindBy(xpath="//li[@id='mi_logout']//a[@href='logout.php'][normalize-space()='Logout']") 
	WebElement click_logout;
	
	public void adminLogout() {
		click_logout.click();
	}

}
