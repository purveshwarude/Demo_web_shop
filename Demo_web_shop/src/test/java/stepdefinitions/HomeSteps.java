package stepdefinitions;

import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeSteps {

ChromeDriver driver;
pages.HomePage home;

@Given("user launch browser")
public void user_launch_browser() {

driver = new ChromeDriver();
driver.manage().window().maximize();

 home = new pages.HomePage(driver);
}

@When("user navigate to demo web shop home page")
public void user_navigate_to_demo_web_shop_home_page() {

home.navigateHome();
}

@Then("user click on Books")
public void user_click_on_books() {

home.clickBooks();
}

@And("user click on Computers")
public void user_click_on_computers() {

home.clickComputers();
}

@And("user click on Electronics")
public void user_click_on_electronics() {

home.clickElectronics();
}

@And("user click on Apparel and Shoes")
public void user_click_on_apparel_and_shoes() {

home.clickApparel();
}
}