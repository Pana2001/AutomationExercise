package stepDefinations;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps extends BaseClass{
CartPage cp;
	
@When("user clicks on product")
public void user_clicks_on_product() {
    driver=setup();
    cp = new CartPage(driver);
    
    cp.addProduct();
}

@Then("cart page must open")
public void cart_page_must_open() {
    cp.cartPage();
}

@When("user updates product quantity")
public void user_updates_product_quantity() {
    cp.updateQty();
}

@Then("updated quantity should be displayed")
public void updated_quantity_should_be_displayed() {
   cp.verifyQty();
}

@Given("user added product to cart")
public void user_added_product_to_cart() {
	cp= new CartPage(driver);
	cp.addProduct();
	cp.cartPage();
}

@When("user removes product from cart")
public void user_removes_product_from_cart() {
    cp.removeProduct();
}

@Then("product should be removed")
public void product_should_be_removed() {
   cp.verifyRemoved();
}

@Given("user adds products to cart")
public void user_adds_products_to_cart() {
	
	cp = new CartPage(driver);
	cp.addProduct();
}

@When("user opens cart page")
public void user_opens_cart_page() {
    cp.cartPage();
}

@Then("total amount should be displayed correctly")
public void total_amount_should_be_displayed_correctly() {
    cp.totalPrice();
}


}
