//package StepDefinitions;
//
//import java.util.concurrent.TimeUnit;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//import io.cucumber.java.en.*;
//
//public class LogindemonewStep {
//	
//	WebDriver driver = new ChromeDriver() ;
//
//	@Given("browser is open on new page")
//	public void browser_is_open_on_new_page() {
//		System.out.println("Iside step: Browser");
//		driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
//		driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
//		driver.manage().window().maximize();
//		
//	}
//
//	@And("user is on new login page")
//	public void user_is_on_new_login_page() {
//		
//		driver.navigate().to("https://rahulshettyacademy.com/loginpagePractise/");
//		
//	}
//
//	@When("^user enter (.*) and (.*) new$")
//	public void user_enter_username_and_password_new(String username, String password) throws InterruptedException {
//		
//		driver.findElement(By.id("username")).sendKeys(username);
//		driver.findElement(By.id("password")).sendKeys(password);
//		
//		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[contains(text(),'Okay')]")).click();
//		
//		Select select = new Select(driver.findElement(By.xpath("//select[@class='form-control']")));
//		select.selectByValue("teach");
//		
//		
//	}
//	
//	@And("user click new login")
//	public void user_click_new_login() throws InterruptedException {
//		
//		driver.findElement(By.id("terms")).click();
//		driver.findElement(By.id("signInBtn")).click();
//		Thread.sleep(3000);
//	    
//	}
//
//
//	@Then("user is navigate to the new home page")
//	public void user_is_navigate_to_the_new_home_page() {
//		
//		driver.findElement(By.xpath("//a[contains(text(),'ProtoCommerce Home')]"));
//		
//		driver.close();
//		driver.quit();
//		
//		
//	}
//
//
//
//}
