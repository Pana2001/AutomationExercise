package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriver setup() {
		ChromeOptions options = new ChromeOptions();
	    options.addArguments("--headless");
	    options.addArguments("--disable-notifications");
	    options.addArguments("--disable-popup-blocking");

	    if (driver == null) {
	    	WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver(options);
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://automationexercise.com/");
	        try {

	    		driver.switchTo().frame("aswift_1");

	    		driver.switchTo().frame("ad_iframe");

	    		driver.findElement(By.xpath("//span[text()='Close']")).click();

	    		driver.switchTo().defaultContent();

	    		System.out.println("Ad closed");

	    	} catch (Exception e) {

	    		driver.switchTo().defaultContent();

	    		System.out.println("No ads found");
	    	}
	    }
		return driver;
	}

	public void closeB() {
		if(driver != null) {
			driver.quit();
		}
	}

	public static void scrollToElement(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
}
