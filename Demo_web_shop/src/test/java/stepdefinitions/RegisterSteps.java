 package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pages.RegisterPage;
import utilities.DriverFactory;
import utilities.ScreenshotHelper;

public class RegisterSteps {

ChromeDriver driver;
RegisterPage register;
DriverFactory factory = new DriverFactory();

@Given("user launched demoshop website and click on register")
public void user_launched_demoshop_website_and_click_on_register() {

driver = factory.setup();
register = new RegisterPage(driver);

driver.findElement(By.linkText("Register")).click();

}

@When("user enter personal details")
public void user_enter_personal_details() {

register.enterPersonalDetails();

}

@And("user enter password for demoshop")
public void user_enter_password() {

register.enterPassword();

}

@And("user click on register")
public void user_click_on_register() {
register.clickRegister();

}

@Then("registration should be successfully done")
public void registration_should_be_successfully_done() {

	register.registration_should_done();



}

}