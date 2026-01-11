package insta.pagefactory.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import insta.baseclass.com.BaseClass;

public class InstaHomePg extends BaseClass {
//	public static WebDriver driver;
	
	WebDriver driver = new ChromeDriver();

	public void userID() {
		WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
		userName.sendKeys("poornimaallimuthu@gmail.com");
	}
	
	public void passWord() {
		WebElement passWd = driver.findElement(By.xpath("//input[@aria-label='Password']"));
		passWd.sendKeys("Santhi@123");
	}
	
	public void loginBt() {
			WebElement login = driver.findElement(By.xpath("//div[text()='Log in']"));
			login.click();
	}
}
