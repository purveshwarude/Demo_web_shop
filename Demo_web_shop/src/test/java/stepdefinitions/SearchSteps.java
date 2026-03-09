package stepdefinitions;

import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;
import utilities.DriverFactory;

public class SearchSteps {
	ChromeDriver driver;
	SearchPage search;
	DriverFactory factory = new DriverFactory();
	
	@Given("user launch demoweb website")
	public void user_launch_demoweb_website() {
			driver = factory.setup();
		  search=new SearchPage(driver);
	}

	@And("search box is visible")
	public void search_box_is_visible() {
	   search.search_visible();
	}

	@When("user Enter product name in search box")
	public void user_enter_product_name_in_search_box() {
	    search.enter_product_name_in_search_box();
	}

	@And("user click on search")
	public void user_click_on_search() {
	   search.click_on_search();
	}

	@Then("relevant result should appear")
	public void relevant_result_should_appear() throws InterruptedException {
		search.relevant_result_appear();
	
	    
	}


}

	