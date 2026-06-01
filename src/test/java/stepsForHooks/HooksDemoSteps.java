package stepsForHooks;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HooksDemoSteps {
	
	WebDriver driver = null;
	
	@Before(order=1)
	public void browserSetup() {
		
		System.out.println("I am inside browser setup");
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		 
		 driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		 driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		 driver.manage().window().maximize();
	}
	
	@Before(value="smoke",order=1)
	public void setup2() {
		System.out.println("setup2");
	}
	
	@After
	public void teardown() {
		
		driver.close();
		driver.quit();
		
	}
	
	@BeforeStep
	public static void beforeSteps() {
		System.out.println("inside before setup");
	}
	
	@AfterStep
	public static void afterSteps() {
		System.out.println("after before setup");
	}
	
	@Given("user is on login page1")
	public void user_is_on_login_page1() {
	
	}

	@When("user enters valid username1 and password1")
	public void user_enters_valid_username1_and_password1() {

	}

	@And("clicks on login1 button")
	public void clicks_on_login1_button() {
	 
	}

	@Then("user is navigated to the home1 page")
	public void user_is_navigated_to_the_home1_page() {
	
	}

}
