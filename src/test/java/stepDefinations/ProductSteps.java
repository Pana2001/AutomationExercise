package stepDefinations;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.ProductPage;

public class ProductSteps extends BaseClass{
	ProductPage pp ;
	
	@Given("user is on product page")
	public void user_is_on_product_page() {
	    driver = setup();
	    pp =new ProductPage(driver);
	    
	    pp.productPage();
	}

	@When("user searches through keyword")
	public void user_searches_through_keyword() {
	   pp.searchBy("shirt");
	}

	@Then("product must be displayed")
	public void product_must_be_displayed() {
	   pp.verifyProduct();
	}

	@When("user opens prduct details")
	public void user_opens_prduct_details() {
	    pp.productDetails();
	}

	@Then("product information should be displayed")
	public void product_information_should_be_displayed() {
	    pp.verifyProduct();
	}

	@When("user adds product to cart")
	public void user_adds_product_to_cart() {
	   pp = new ProductPage(driver);
	   pp.productPage();
	   pp.addButton();
	}

	@Then("product should be added to cart")
	public void product_should_be_added_to_cart() {
	    pp.productAdded();
	}

	@When("user selects product category")
	public void user_selects_product_category() {
	    pp.selectCategory();
	}

	@Then("product information should be displayed accordingly")
	public void product_information_should_be_displayed_accordingly() {
	    pp.categoryVerify();
	}


}
