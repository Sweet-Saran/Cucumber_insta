package insta.pagefactory.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import insta.baseclass.com.BaseClass;

public class InstaPgFactory extends BaseClass {
	
	public InstaPgFactory() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is null. Ensure BaseClass.launchBrowser() is called first.");
        }
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@name='username']")
	public WebElement loginID;
	 
	@FindBy(xpath = "//input[@aria-label='Password']")
	public WebElement passWord;

	@FindBy(xpath = "//div[text()='Log in']")
	public WebElement clickLogin;

}
