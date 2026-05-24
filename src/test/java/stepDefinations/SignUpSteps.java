package stepDefinations;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SignUpPage;

public class SignUpSteps extends BaseClass{

	SignUpPage sp;

	//Register user with valid details
	@Given("user is on register page")
	public void user_is_on_register_page() {
		driver = setup();
		sp  = new SignUpPage(driver);

	    sp.registerPage();
	}

	@When("user enters name")
	public void user_enters_name() {
	    sp.enterName("John");
	}

	@When("enters email")
	public void enters_email() {
	    sp.enterEmail("John"+System.currentTimeMillis()+"@gmail.com");
	}

	@When("clicks on register button")
	public void clicks_on_register_button() {
	    sp.registerBtn();
	}

	@Then("user gets to account creation form")
	public void user_gets_to_account_creation_form() {
	     sp.accountForm();
	}

	//Register using existing email
	@When("user enters existing email")
	public void user_enters_existing_email() {
		sp.enterName("John");
	    sp.enterEmail("john@gmail.com");
	}

	@Then("user gets email existed messsage")
	public void user_gets_email_existed_messsage() {
	    sp.existingEmail();
	}

	//Verify validation message
	@Given("user in on register page")
	public void user_in_on_register_page() {
		sp= new SignUpPage(driver);
	    sp.registerPage();
	}

	@When("user clicks on signup button without entering name and email")
	public void user_clicks_on_signup_button_without_entering_name_and_email() {
		sp.validFields();
	}

	@Then("user gets fill fields message")
	public void user_gets_fill_fields_message() {
		sp.validFieldMsg();
	}


	//Verify successful account creation
	@When("user clicks on signup button entering name and email")
	public void user_clicks_on_signup_button_entering_name_and_email() {
	   sp.enterName("John");
	   sp.enterEmail("john"+System.currentTimeMillis()+"@gmail.com");
	   sp.registerBtn();
	}

	@When("adds additional information")
	public void adds_additional_information() {
		//String pwd, String name, String sirname, String comp
	    sp.additionalDetails("John@123", "John", "Charles", "Wipro");

	    //String address, String st, String ci,String zip, String mob
	    sp.addressDetails("29, Malhar peth", "Maharashtra", "Pune", "415434", "9876543210");
	}

	@When("clicks on create account")
	public void clicks_on_create_account() {
	   sp.createAccount();
	}

	@Then("user gets account created message")
	public void user_gets_account_created_message() {
	    sp.successMsg();
	}


}
