package StepDefinitions;

import io.cucumber.java.en.*;

public class LoginStep {


	@Given("user is on login page")
	public void user_is_on_login_page() {
		System.out.println("Inside step-user is on login page");
		
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() {
		System.out.println("Inside step-user enter username and password");
		
	}

	@And("click on login button")
	public void click_on_login_button() {
		System.out.println("Inside step-click on login button");
		
	}

	@Then("user is navigate to the home page")
	public void user_is_navigate_to_the_home_page() {
		System.out.println("Inside step-user navigate to home page");
		
	}



}
