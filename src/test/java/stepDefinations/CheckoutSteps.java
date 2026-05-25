package stepDefinations;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;

public class CheckoutSteps extends BaseClass {

	CheckoutPage cp;

	@When("user adds products into cart")
	public void user_adds_products_into_cart() {

		driver = setup();
		cp = new CheckoutPage(driver);

		cp.addProductsIntoCart();
	}

	@When("user clicks on checkout")
	public void user_clicks_on_checkout() {

		cp.clickCheckout();
	}

	@Then("checkout page should be displayed")
	public void checkout_page_should_be_displayed() {

		cp.verifyCheckoutPage();
	}

	@Given("user is on checkout page")
	public void user_is_on_checkout_page() {
		
		cp = new CheckoutPage(driver);
		cp.addProductsIntoCart();
		cp.clickCheckout();
	}

	@When("user enters address")
	public void user_enters_address() {

		cp.enterAddress("Satara, Maharashtra");
	}

	@Then("address should be added")
	public void address_should_be_added() {

		cp.verifyAddressAdded();
	}

	@When("user reviews the order")
	public void user_reviews_the_order() {

		cp.reviewOrder();
	}

	@Then("order details should be details")
	public void order_details_should_be_details() {

		cp.reviewOrder();
	}

	@Given("user has added address details")
	public void user_has_added_address_details() {

		cp.enterAddress("Satara, Maharashtra");
	}

	@Given("user reviews order")
	public void user_reviews_order() {
		cp = new CheckoutPage(driver);
		cp.reviewOrder();
	}

	@When("user places order")
	public void user_places_order() {

		cp.placeOrder();
	}

	@Then("order should be placed successfully")
	public void order_should_be_placed_successfully() {

		cp.verifyOrderPlaced();
	}
}