package stepDefinations;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.ContactUsPage;

public class ContactUsSteps extends BaseClass {
	ContactUsPage cp;
	
	@Given("user is on contact us page")
	public void user_is_on_contact_us_page() {
		driver = setup();
		cp = new ContactUsPage(driver);
		
		cp.contactPage();
	}

	@When("user enters contact details")
	public void user_enters_contact_details() {
		cp.addDetails("john", "john126@gmail.com", "Testing verification", "Checking if website is tested or not");
	}

	@When("submits contact form")
	public void submits_contact_form() {
		cp.submitForm();
	}

	@Then("contact form should be submitted successfully")
	public void contact_form_should_be_submitted_successfully() {
		cp.verifySuccess();
	}

	@Given("user submits contact form")
	public void user_submits_contact_form() {
		cp.submitForm();
	}

	@When("contact form is submitted")
	public void contact_form_is_submitted() {
		driver = setup();
		cp = new ContactUsPage(driver);
		cp.contactPage();
	}

	@Then("success message should be displayed")
	public void success_message_should_be_displayed() {
		cp.verifySuccess();
	}

	@Given("user is on contact page")
	public void user_is_on_contact_page() {
		driver = setup();
		cp = new ContactUsPage(driver);
		cp.contactPage();
	}

	@When("user uploads file")
	public void user_uploads_file() {
		cp.uploadFile();
	}

	@Then("file should be uploaded successfully")
	public void file_should_be_uploaded_successfully() {
		cp.verifyFileUpload();
	}
}