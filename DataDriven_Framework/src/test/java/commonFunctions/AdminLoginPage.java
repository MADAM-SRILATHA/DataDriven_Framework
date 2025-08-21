package commonFunctions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLoginPage {
	WebDriver driver;
	
	public AdminLoginPage(WebDriver dr) {
		this.driver=dr;
	}

	//define object repository for adminlogin
	
	@FindBy(xpath="//input[@id='username']")
	WebElement ObjUser;
	@FindBy(xpath="//input[@id='password']")
	WebElement Objpass;
	@FindBy(xpath="//button[@id='btnsubmit']")
	WebElement ObjLogin;
	
	//method for login
	
	public void adminLogin(String user, String pass) {
		ObjUser.clear();
		ObjUser.sendKeys(user);
		Objpass.clear();
		Objpass.sendKeys(pass);
		ObjLogin.click();
		
		
	}
}
