package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import base.BaseClass;

public class CartPage {
	WebDriver driver;
	
public CartPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}	

	@FindBy(xpath = "//a[text()=' Products']") WebElement ppage;
	@FindBy(xpath = "//a[@data-product-id='1']") WebElement product;
	@FindBy(xpath = "//u[text()='View Cart']") WebElement cart;
	@FindBy(xpath = "//a[text()='Blue Top']") WebElement proQ;
	@FindBy(xpath = "//input[@id='quantity']") WebElement qty;
	@FindBy(xpath = "//i[@class='fa fa-times']") WebElement deletebtn;
	@FindBy(xpath = "//p[@class='cart_total_price']") WebElement total;
	
	public void addProduct() {
		ppage.click();
		product.click();
	}
	
	public void cartPage() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", cart);
		cart.click();
	}
	
	public void updateQty() {
		proQ.click();
		product.click();
		qty.clear();
		qty.sendKeys("2");
		cart.click();
	}
	
	public void verifyQty() {
		String quantity = qty.getAttribute("value");
		Assert.assertEquals(quantity, "2");
	}
	
	public void removeProduct() {
		deletebtn.click();
	}
	
	public void verifyRemoved() {
		List<WebElement> proQ =
	    driver.findElements(By.xpath("//a[text()='Blue Top']"));
	    Assert.assertTrue(proQ.size() == 0);
	}
	
	public void totalPrice() {
		Assert.assertTrue(total.isDisplayed());
	}
}
