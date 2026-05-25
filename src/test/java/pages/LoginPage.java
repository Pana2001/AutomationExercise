package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//i[@class='fa fa-lock']") WebElement loginbtn;
	@FindBy(xpath = "//input[@data-qa='login-email']") WebElement email;
	@FindBy(xpath = "//input[@data-qa='login-password']") WebElement pass;
	@FindBy(xpath = "//button[@data-qa='login-button']") WebElement btn;
	@FindBy(xpath = "//i[@class='fa fa-lock']") WebElement logout;
	@FindBy(xpath = "//p[text()='Your email or password is incorrect!']") WebElement invalid;

	public void loginPage() {
		loginbtn.click();
	}

	public void validLogin(String mail, String pwd) {
		email.sendKeys(mail);
		pass.sendKeys(pwd);
	}

	public void loginBtn() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", btn);
		btn.click();
	}

	public void successLogin() {
		Assert.assertTrue(logout.isDisplayed());
	}

	public void errorMessage() {
		invalid.isDisplayed();
	}
	
	public void logoutUser() {
		logout.click();
	}
	
	public void logoutSuccess() {
		Assert.assertTrue(loginbtn.isDisplayed());
	}
	
	public void validFields() {
		
		btn.click();
	}
	
	public void validFieldMsg() {
		String str1=email.getAttribute("validationMessage");
		System.out.println(str1);
		Assert.assertTrue(str1.contains("Please fill"));
	}
}
