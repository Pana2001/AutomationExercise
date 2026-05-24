package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutPage {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//a[contains(text(),'Add to cart')])[1]") WebElement add;
    @FindBy(xpath = "//u[text()='View Cart']") WebElement view;
	@FindBy(xpath = "//a[text()='Proceed To Checkout']") WebElement checkout;
	@FindBy(xpath = "//h2[text()='Address Details']") WebElement checkoutText;
	@FindBy(name = "message") WebElement address;
	@FindBy(xpath = "//h2[text()='Review Your Order']")	WebElement reviewOrder;
	@FindBy(xpath = "//a[text()='Place Order']") WebElement orderBtn;
	@FindBy(xpath = "//b[text()='Order Placed!']") WebElement successMsg;

	public void addProductsIntoCart() {
		add.click();
		view.click();
	}

	public void clickCheckout() {
		checkout.click();
	}

	public void verifyCheckoutPage() {
		Assert.assertTrue(checkoutText.isDisplayed());
	}

	public void enterAddress(String addr) {
		address.sendKeys(addr);
	}

	public void verifyAddressAdded() {
		Assert.assertTrue(address.isDisplayed());
	}

	public void reviewOrder() {
		Assert.assertTrue(reviewOrder.isDisplayed());
	}

	public void placeOrder() {
		orderBtn.click();
	}

	public void verifyOrderPlaced() {
		Assert.assertTrue(successMsg.isDisplayed());
	}
}