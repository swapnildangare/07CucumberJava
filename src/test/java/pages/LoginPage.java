package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	protected WebDriver driver;

	private By txt_username = By.id("name");

	private By txt_password = By.id("password");

	private By btn_login = By.id("login");
	
	private By btn_logout = By.id("logout");
	
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		
		if(driver.getTitle().equals("TestProject Demo")) {
			throw new IllegalStateException("This is not Login Page the current page is"+ driver.getCurrentUrl());
		}
		
	}

	public void enterUsername(String uname) {

		driver.findElement(txt_username).sendKeys(uname);

	}

	public void enterPassword(String pass) {
		driver.findElement(txt_password).sendKeys(pass);
	}

	public void clickLogin() {
		driver.findElement(btn_login).click();
	}
	
	public void checkLogout() {
		driver.findElement(btn_logout).isDisplayed();
	}

	public void loginValidUser(String uname, String pass) {
		driver.findElement(txt_username).sendKeys(uname);
		driver.findElement(txt_password).sendKeys(pass);
		driver.findElement(btn_login).click();
	}

}
