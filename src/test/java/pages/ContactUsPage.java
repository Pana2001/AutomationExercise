package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ContactUsPage {
	WebDriver driver;
	public ContactUsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()=' Contact us']") WebElement contact;
	@FindBy(xpath = "//input[@data-qa='name']") WebElement name;
	@FindBy(xpath = "//input[@data-qa='email']") WebElement email;
	@FindBy(xpath = "//input[@data-qa='subject']") WebElement sub;
	@FindBy(xpath = "//textarea[@data-qa='message']") WebElement msg;
	@FindBy(xpath = "//input[@name='upload_file']") WebElement file;
	@FindBy(xpath = "//input[@name='submit']") WebElement submit;
	@FindBy(xpath = "//div[@class='status alert alert-success']") WebElement success;

	public void contactPage() {
		contact.click();
	}

	public void addDetails(String n, String mail, String subject, String message) {
		name.sendKeys(n);
		email.sendKeys(mail);
		sub.sendKeys(subject);
		msg.sendKeys(message);
	}

	public void submitForm() {
		submit.click();
		driver.switchTo().alert().accept();
	}

	public void verifySuccess() {
		Assert.assertTrue(success.isDisplayed());
	}

	public void uploadFile() {
		file.sendKeys("C:\\Users\\Admin\\Documents\\testfile.txt");
	}

	public void verifyFileUpload() {
		Assert.assertTrue(file.isDisplayed());
	}
}