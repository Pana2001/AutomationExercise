package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text()=' Products']") WebElement ppage;
	@FindBy(xpath = "//input[@id='search_product']") WebElement productsearch;
	@FindBy(xpath = "//button[@id='submit_search']") WebElement searchbtn;
	@FindBy(xpath = "//h2[text()='Searched Products']") WebElement verify;
	@FindBy(xpath = "//div[@class='choose'][1]") WebElement details;
	@FindBy(xpath = "//button[@class='btn btn-default cart'][1]") WebElement add;
	@FindBy(xpath = "//button[text()='Continue Shopping']") WebElement shop;
	@FindBy(xpath = "//a[@href='#Women']") WebElement cat;
	@FindBy(xpath = "//a[text()='Saree ']") WebElement saree;
	@FindBy(xpath = "//h2[text()='Women - Saree Products']") WebElement categoryp;
	
	
	public void productPage() {
		ppage.click();
	}
	
	public void searchBy(String ele) {
		productsearch.sendKeys(ele);
		searchbtn.click();
	}
	
	public void verifyProduct() {
		Assert.assertTrue(verify.isDisplayed());
	}
	
	public void productDetails() {
		details.click();
	}
	
	public void addButton() {
		add.click();
	}
	
	public void productAdded() {
		Assert.assertTrue(shop.isDisplayed());
		shop.click();
	}
	
	public void selectCategory() {
		cat.click();
		saree.click();
	}
	
	public void categoryVerify() {
		Assert.assertTrue(categoryp.isDisplayed());
	}
}
