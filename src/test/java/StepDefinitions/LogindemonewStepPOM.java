package StepDefinitions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import Pages.Loginpage2;
import io.cucumber.java.en.*;

public class LogindemonewStepPOM {
	
	WebDriver driver = new ChromeDriver() ;
	
	Loginpage2 login = new Loginpage2(driver);

	@Given("browser is open on new page")
	public void browser_is_open_on_new_page() {
		System.out.println("Iside step: Browser");
		driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
	}

	@And("user is on new login page")
	public void user_is_on_new_login_page() {
		
		driver.navigate().to("https://rahulshettyacademy.com/loginpagePractise/");
		
	}

	@When("^user enter (.*) and (.*) new$")
	public void user_enter_username_and_password_new(String username, String password) throws InterruptedException {
		
		login.enterUsername(username);
		login.enterPassword(password);
		Thread.sleep(2000);
		login.checkUserRadioButton();
		Thread.sleep(3000);
		login.clickOk();
		login.dropDown();
		
		
	}
	
	@And("user click new login")
	public void user_click_new_login() throws InterruptedException {
		
		login.checkTerms();
		login.clickSigin();
		Thread.sleep(3000);
	    
	}


	@Then("user is navigate to the new home page")
	public void user_is_navigate_to_the_new_home_page() {
		
		login.homePage();
		driver.close();
		driver.quit();
		
		
	}



}
