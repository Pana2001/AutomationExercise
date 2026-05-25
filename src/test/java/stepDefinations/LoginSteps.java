package stepDefinations;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps extends BaseClass{

	LoginPage lp;

	//Login with valid credentials
	@Given("user is on login page")
	public void user_is_on_login_page() {
	driver = setup();
	   lp = new LoginPage(driver);
	   lp.loginPage();
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
	    lp.validLogin("johnson@gmail.com", "John@123");
	}

	@When("clicks on login button")
	public void clicks_on_login_button() {
	    lp.loginBtn();
	}

	@Then("user must login successfully")
	public void user_must_login_successfully() {
		lp.successLogin();
	}

	//Login with invalid credentials
	@When("user enters invalid username and password")
	public void user_enters_invalid_username_and_password() {
	    lp.validLogin("abc@gmail.com", "abc");
	}

	@Then("user must get error message")
	public void user_must_get_error_message() {
	   lp.errorMessage();
	   lp.logoutUser();
	}

	//Verify Logout functionality
	@Given("user is logged in")
	public void user_is_logged_in() {
		lp= new LoginPage(driver);
		lp.loginPage();
		lp.validLogin("johnson@gmail.com", "John@123");
		lp.loginBtn();
	}

	@When("user clicks on logout button")
	public void user_clicks_on_logout_button() {
	    lp.logoutUser();
	}

	@Then("user must logout successfully")
	public void user_must_logout_successfully() {
		lp.logoutSuccess();
	}

	//Verify login error messages
	@When("user clicks on signup button without entering username and password")
	public void user_clicks_on_signup_button_without_entering_username_and_password() {
		lp.validFields();
	}

	@Then("user must get fill fields message")
	public void user_must_get_fill_fields_message() {
		lp.validFieldMsg();
	}


}
