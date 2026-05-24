package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import base.BaseClass;

public class SignUpPage extends BaseClass{
	WebDriver driver;
	public SignUpPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//i[@class='fa fa-lock']") WebElement signbtn;
	@FindBy(xpath = "//input[@placeholder='Name']") WebElement name;
	@FindBy(xpath = "//input[@data-qa='signup-email']") WebElement email;
	@FindBy(xpath = "//button[@data-qa='signup-button']") WebElement btn;
	@FindBy(id = "uniform-id_gender1") WebElement gender;
	@FindBy(xpath = "//input[@id='password']") WebElement pass;
	@FindBy(xpath = "//select[@id='days']") WebElement day;
	@FindBy(xpath = "//select[@id='months']") WebElement month;
	@FindBy(xpath = "//select[@id='years']") WebElement year;
	@FindBy(xpath = "//input[@id='first_name']") WebElement fname;
	@FindBy(xpath = "//input[@id='last_name']") WebElement lname;
	@FindBy(xpath = "//input[@id='company']") WebElement company;
	@FindBy(xpath = "//input[@id='address1']") WebElement add;
	@FindBy(xpath = "//select[@id='country']") WebElement country;
	@FindBy(id = "state") WebElement state;
	@FindBy(xpath = "//input[@id='city']") WebElement city;
	@FindBy(xpath = "//input[@id='zipcode']") WebElement zipcode;
	@FindBy(xpath = "//input[@id='mobile_number']") WebElement mob_no;
	@FindBy(xpath = "//button[@data-qa='create-account']") WebElement create;
	@FindBy(xpath = "//b[text()='Account Created!']") WebElement verify;
	@FindBy(xpath = "//p[text()='Email Address already exist!']") WebElement exist;

	public void registerPage() {
		signbtn.click();
	}

	public void enterName(String n) {
		name.sendKeys(n);
	}

	public void enterEmail(String mail) {
		email.sendKeys(mail);
	}

	public void registerBtn() {
		btn.click();
	}

	public void accountForm() {
		gender.isDisplayed();
	}

	public void existingEmail() {
		Assert.assertTrue(exist.isDisplayed());
//		System.out.println(exist.getText());
	}

	public void validFields() {
		btn.click();
	}

	public void validFieldMsg() {
		String str1=name.getAttribute("validationMessage");
		System.out.println(str1);
		Assert.assertTrue(str1.contains("Please fill"));
	}

	public void additionalDetails(String pwd, String name, String sirname, String comp) {
		gender.click();
		pass.sendKeys(pwd);
		Select s1=new Select(day);
		s1.selectByVisibleText("1");
		Select s2= new Select(month);
		s2.selectByVisibleText("May");
		Select s3= new Select(year);
		s3.selectByVisibleText("2000");
		fname.sendKeys(name);
		lname.sendKeys(sirname);
		company.sendKeys(comp);

	}

	public void addressDetails(String address, String st, String ci,String zip, String mob) {
		add.sendKeys(address);
		Select s1=new Select(country);
		s1.selectByValue("India");
		state.sendKeys(st);
		city.sendKeys(ci);
		zipcode.sendKeys(zip);
		mob_no.sendKeys(mob);
	}

	public void createAccount() {
		BaseClass.scrollToElement(create);
		create.click();
	}

	public void successMsg() {
		Assert.assertTrue(verify.isDisplayed());
		String str=verify.getText();
		Assert.assertEquals(str, "ACCOUNT CREATED!");
	}
}

