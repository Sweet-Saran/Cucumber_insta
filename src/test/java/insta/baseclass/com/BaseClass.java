package insta.baseclass.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

public static WebDriver driver;

public static void launchBrowser() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
}

public static void loadURL(String url) {
	driver.get("https://www.instagram.com/");
}

public void pageWait() throws InterruptedException {
	Thread.sleep(3000);
}

 public void quitBrowser() {
	 driver.quit();
 }
}
