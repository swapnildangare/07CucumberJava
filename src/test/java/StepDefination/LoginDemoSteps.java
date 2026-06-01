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
//
//public class LoginDemoSteps {
//
//	WebDriver driver;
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
//	public void user_is_on_login_page_of_website() {
//		driver.navigate().to("https://example.testproject.io/web/");
//
//	}
//
////	@When("user enters correct username and password")
////	public void user_enters_correct_username_and_password() {
////
////		driver.findElement(By.id("name")).sendKeys("Raghav");
////		driver.findElement(By.id("password")).sendKeys("12345");
////
////	}
//	
//	@When("^user enters correct (.*) and (.*)$")
//	public void user_enters_correct_username_and_password(String username, String password) {
//
//		driver.findElement(By.id("name")).sendKeys(username);
//		driver.findElement(By.id("password")).sendKeys(password);
//
//	}
//
//	@And("user clicks on login button")
//	public void user_clicks_on_login_button() {
//
//		driver.findElement(By.id("login")).click();
//
//	}
//
//	@Then("is navigated to the home page of website")
//	public void is_navigated_to_the_home_page_of_website() {
//
//		driver.findElement(By.id("logout")).isDisplayed();
//		driver.quit();
//
//	}
//
//}