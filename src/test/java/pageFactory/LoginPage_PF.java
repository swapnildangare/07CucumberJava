package pageFactory;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginPage_PF {

	@FindBy(id = "name")
	@CacheLookup
	WebElement txt_username;

	@FindBy(id = "password")
	WebElement txt_password;

	@FindBy(id = "login")
	WebElement btn_login;
	
	@FindBy
	WebElement btn_logout;
	
//	@FindBy(partialLinkText = "swapnil")
//	List<WebElement> myLinks;
	
//	@FindBy(how = How.ID, using="name")
//	WebElement abc;
	
	WebDriver driver;
	
	
	public LoginPage_PF(WebDriver driver) {
		 
		this.driver=driver;
	//    PageFactory.initElements(driver,this);
	    
		AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver,30);
		PageFactory.initElements(factory,this);
	    
		
	}

	public void enterUsername(String uname) {
		txt_username.sendKeys(uname);
	}

	public void enterPassword(String pass) {

		txt_password.sendKeys(pass);

	}

	public void clickOnLogin() {
		btn_login.click();
	}

}
