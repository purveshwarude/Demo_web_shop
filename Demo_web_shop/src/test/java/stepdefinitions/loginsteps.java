package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.DriverFactory;
import utilities.ScreenshotHelper;

public class loginsteps {
	ChromeDriver driver;
	LoginPage login;
	DriverFactory factory = new DriverFactory();

@Given("user launched demoshop website and click on login")
public void user_launched_demoshop_website_and_click_on_login() {

driver = factory.setup();
login = new LoginPage(driver);

driver.findElement(By.linkText("Log in")).click();

}

@When("user enter registered email")
public void user_enter_registered_email() {

login.enterEmail();

}

@And("user enter registered password")
public void user_enter_registered_password() {

login.enterPassword();

}

@And("user click on rememberme checkbox")
public void user_click_on_rememberme_checkbox() {

login.clickRememberMe();

}

@And("user click on loginbutton")
public void user_click_on_loginbutton()  {

login.clickLoginButton();


}

@Then("login should be successfully done")
public void login_should_be_successfully_done() throws InterruptedException{

login.verifyLogin();



}




//invalid login

@When("user enter email")
public void user_enter_email() {

login.enterinvalidEmail();

}

@And("user enter password")
public void user_enter_password() {

login.enterinvalidPassword();

}

@And("user click on checkbox")
public void user_click_checkbox() {

login.clickonRememberMe();

}

@And("user click on loginbtn")
public void user_click_loginbutton() throws InterruptedException {

login.clickonLoginButton();
Thread.sleep(1000);
ScreenshotHelper.captureScreenshot(driver, "LoginPage");

}

@Then("error message should get display")
public void login_done() throws InterruptedException {

login.verifyLogin();


}

}
	
