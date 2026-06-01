//package StepDefination;
//
//import java.util.concurrent.TimeUnit;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import pages.LoginPage;
//
//public class LoginDemoStepsPOM {
//
//	WebDriver driver = null;
//	LoginPage login;
//
//	@Given("browser is open with website")
//	public void browser_is_open_with_website() {
//
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
//		driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
//		driver.manage().window().maximize();
//
//	}
//
//	@And("user is on login page of website")
//	public void user_is_on_login_page_of_website() 
//	{
//		driver.navigate().to("https://example.testproject.io/web/");
//
//	}
//	
//	@When("^user enters correct (.*) and (.*)$")
//	public void user_enters_correct_username_and_password(String username, String password) {
//
//	 login = new LoginPage(driver);
//	  
//	  login.enterUsername(username);
//	  login.enterPassword(password);
//	}
//
//	@And("user clicks on login button")
//	public void user_clicks_on_login_button() {
//		
//		login.clickLogin();
//	
//
//	}
//
//	@Then("is navigated to the home page of website")
//	public void is_navigated_to_the_home_page_of_website() {
//
//		login.checkLogout();
//		driver.quit();
//
//	}
//
//}