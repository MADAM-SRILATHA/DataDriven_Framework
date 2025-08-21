package commonFunctions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class CustomerPage {

	WebDriver driver;

	public CustomerPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	//define or for supplier module
	@FindBy(xpath="(//a[starts-with(text(),'Customers')])[2]")
	WebElement supplier_link;
	
	@FindBy(xpath="(//span[contains(@data-caption,'Add')])[1]")
	WebElement Add_ClickIcon;
	
	@FindBy(xpath="//input[@id='x_Customer_Number']")
	WebElement customer_number;
	
	@FindBy(xpath="//input[@id='x_Customer_Name']")
	WebElement customer_name;
	
	@FindBy(xpath="//textarea[@id='x_Address']")
	WebElement customer_address;
	
	@FindBy(xpath="//input[@id='x_City']")
	WebElement customer_city;
	
	@FindBy(xpath="//input[@id='x_Country']")
	WebElement customer_country;
	
	@FindBy(xpath="//input[@id='x_Contact_Person']")
	WebElement customer_contactperson;
	
	@FindBy(xpath="//input[@id='x_Phone_Number']")
	WebElement customer_phoneno;
	
	@FindBy(xpath="//input[@id='x__Email']")
	WebElement customer_email;
	
	@FindBy(xpath="//input[@id='x_Mobile_Number']")
	WebElement customer_mobileno;
	
	@FindBy(xpath="//input[@id='x_Notes']")
	WebElement customer_notes;
	
	@FindBy(id="btnAction")
	WebElement click_addbtn;
	
	@FindBy(xpath="//button[starts-with(text(),'OK!')]")
	WebElement click_confirm_ok;
	
	@FindBy(xpath="(//button[starts-with(text(),'OK')])[6]")
	WebElement click_alertok;
	
	//search button
	@FindBy(xpath="(//span[contains(@data-caption,'Search')])[1]")
	WebElement click_searchpanel;
	
	@FindBy(xpath="//input[@id='psearch']")
	WebElement search_textbox;
	
	@FindBy(xpath="//button[@id='btnsubmit']")
	WebElement search_button;
	
	//table data is storing
	@FindBy(xpath="//table[@class='table ewTable']/tbody/tr/td[5]/div/span/span")
	
	// //table[@class='table ewTable']/tbody/tr[1]/td[5]/div/span/span
	WebElement webTable;
	

	//methood for add customer
	public boolean add_Customer(String cname,String address, String city,String country,
			String cperson,String phno,String email, String mnumber,String notes) throws Throwable{
		
		Actions ac=new Actions(driver);
		ac.moveToElement(supplier_link).click().perform();
		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//wait until add + icon clickable
		myWait.until(ExpectedConditions.elementToBeClickable(Add_ClickIcon));
		ac.moveToElement(Add_ClickIcon).click().perform();
		
		//wait until supplier number textbox is visible
		myWait.until(ExpectedConditions.visibilityOf( customer_number));
		
		//capturing supplier number into one variable
		String expected_data=  customer_number.getAttribute("value");
		this.customer_name.sendKeys(cname);
		this.customer_address.sendKeys(address);
		this.customer_city.sendKeys(city);
		this.customer_country.sendKeys(country);
		this.customer_contactperson.sendKeys(cperson);
		this.customer_phoneno.sendKeys(phno);
		this.customer_email.sendKeys(email);
		this.customer_mobileno.sendKeys(mnumber);
		this.customer_notes.sendKeys(notes);
		this.click_addbtn.sendKeys(Keys.ENTER);
		
		//wait until confirm ok is clickable
		//myWait.until(ExpectedConditions.elementToBeClickable(click_confirm_ok));
		Thread.sleep(2000);
		this.click_confirm_ok.click();
		
		//myWait.until(ExpectedConditions.elementToBeClickable(click_alertok));
		Thread.sleep(2000);
		this.click_alertok.click();
		
		myWait.until(ExpectedConditions.visibilityOf(click_searchpanel));
		if(!search_textbox.isDisplayed()) {
			//click on search panel when search textbox is not displayed
			this.click_searchpanel.click();
		}
		Thread.sleep(2000);
		this.search_textbox.clear();
		
		this.search_textbox.sendKeys(expected_data);
		
		this.search_button.click();
		Thread.sleep(2000);
		
		//capturing supplier number cell data
		String act_Data= webTable.getText();
		Reporter.log(expected_data+ " "+act_Data,true);
		if(act_Data.equals(expected_data)){
			return true;
		}
		else {
			return false;
		}
		
		
	}
	
}
