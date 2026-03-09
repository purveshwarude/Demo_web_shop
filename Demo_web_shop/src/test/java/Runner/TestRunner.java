package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
features="C:\\Users\\User\\purveshcorejava\\Demo_web_shop\\src\\test\\resources\\Demoweb_features",
glue="stepdefinitions",
plugin={"pretty","html:target/cucumber-report.html"},
monochrome=true
)

public class TestRunner {

}