package StepDefinitions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.*;

public class GoogleSearchSteps1 {
	
	WebDriver driver = new ChromeDriver() ;
	
	@Given("Browser is open")
	public void Browser_is_open() {
		System.out.println("Iside step: Browser");
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
	}
	@When("user is on google searcch page")
	public void user_is_on_google_searcch_page() {
		System.out.println("Iside step: goole search");
		
		driver.navigate().to("https://google.com/");
		driver.findElement(By.name("q")).sendKeys("Automation step by step");
		
	}
	@And("hit enter")
	public void hit_enter() {
		System.out.println("Iside step: enter");
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	}
	@Then("user is navigate to search result")
	public void user_is_navigate_to_search_result() {
		System.out.println("Iside step: result page");
		driver.findElement(By.xpath("//h3[contains(text(),\'Automation Step by Step: NEVER STOP LEARNING\')]"));
		driver.close();
		driver.quit();
		
	}
	

}
