package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Loginpage2 {
	
	WebDriver driver;
	
	By txt_usernmae = By.id("username");
	By txt_password = By.id("password");
	By radiobox = By.xpath("(//span[@class='checkmark'])[2]");
	By btn_ok = By.xpath("//button[contains(text(),'Okay')]");
	By sel_dropdown = By.xpath("//select[@class='form-control']");
	By check_term = By.id("terms");
	By btn_signin = By.id("signInBtn");
	By txt_header = By.xpath("//a[contains(text(),'ProtoCommerce Home')]");
	
	public Loginpage2(WebDriver driver){
		this.driver=driver;
	}
	
	public void enterUsername(String username) {
		driver.findElement(txt_usernmae).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(txt_password).sendKeys(password);
	}
	
	public void checkUserRadioButton() {
		driver.findElement(radiobox).click();
	}
	
	public void clickOk() {
		driver.findElement(btn_ok).click();;
	}
	public void dropDown() {
		Select select = new Select(driver.findElement(sel_dropdown));
		select.selectByValue("teach");
	}
	public void checkTerms() {
		driver.findElement(check_term).click();
	}
	public void clickSigin() {
		driver.findElement(btn_signin).click();
	}
	public void homePage() {
		driver.findElement(txt_header);
	}
}
