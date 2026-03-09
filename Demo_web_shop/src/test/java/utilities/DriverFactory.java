package utilities;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

	ChromeDriver driver;
	
	
	public ChromeDriver setup(){
		
		ConfigReader config = new ConfigReader();

		driver = new ChromeDriver();
		driver.get(config.getUrl());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		return driver;
	}
}