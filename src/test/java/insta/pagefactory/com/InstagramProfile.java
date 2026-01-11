package insta.pagefactory.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class InstagramProfile {
	public static void main(String[] args) throws InterruptedException {

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();

		driver.get("https://www.instagram.com/");

		WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
		userName.sendKeys("poornimaallimuthu@gmail.com");

		WebElement passWd = driver.findElement(By.xpath("//input[@aria-label='Password']"));
		passWd.sendKeys("Santhi@123");

		WebElement login = driver.findElement(By.xpath("//div[text()='Log in']"));
		login.click();

		WebElement logo = driver.findElement(By.xpath("//span[text()='Saranya Sweet']"));
		Thread.sleep(10000);
		if (logo.isDisplayed() || logo.isEnabled()) {
			System.out.println(logo.isDisplayed());
		}
	}
}


//a[text()='saranya_smiles_at_u']
//span[text()='Saranya Sweet']