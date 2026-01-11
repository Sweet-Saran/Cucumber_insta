package insta.stepdefinition.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import insta.baseclass.com.BaseClass;
import insta.pagefactory.com.InstaHomePg;
import insta.pagefactory.com.InstaPgFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class InstaStepDefinition extends InstaPgFactory{

	WebDriver driver = new ChromeDriver();

	@Given("Launch Browser")
	public static void launch_browser() {
		BaseClass.launchBrowser();
	}
	

	@Given ("To open Instagram Login Page")
	public static void to_open_Instagram_Login_Page() {
		BaseClass.loadURL("url");
		
		InstaPgFactory instalg = new InstaPgFactory();
		instalg.loginID.sendKeys("poornimaallimuthu@gmail.com");
	}
	
	@When ("Login with Username and Password")
	public void login_with_Username_and_Password() {
		InstaPgFactory instalg = new InstaPgFactory();
		instalg.passWord.sendKeys("Santhi@123");
	}
	
    @Then("Click the login button")
    public void click_the_login_button() {
		InstaPgFactory instalg = new InstaPgFactory();
		instalg.clickLogin.click();

	}
}