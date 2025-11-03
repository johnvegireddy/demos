package AutomationTestingHYRDemo.com.demos;

import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class hyrDemo {

	public static void main(String[] args) {
		System.out.println("hi");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com/login");
		//highlight(driver, driver.findElement(By.id("login_field")));
		WebElement user = driver.findElement(By.className("auth-form-header p-0"));
		System.out.println(user.isDisplayed());
		System.out.println("hi");
		
	}
//	public static void highlight(WebDriver driver, WebElement element) {
//		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow'");
//		
//	}

}
