package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterPage {

ChromeDriver driver;

public RegisterPage(ChromeDriver driver) {
this.driver = driver;
}



public void enterPersonalDetails() {

	driver.findElement(By.id("gender-male")).click();
	driver.findElement(By.id("FirstName")).sendKeys("Purvesh");
	driver.findElement(By.id("LastName")).sendKeys("Warude");
	driver.findElement(By.id("Email")).sendKeys("purvesh26@gmail.com");
}

public void enterPassword() {

	driver.findElement(By.id("Password")).sendKeys("patil@1234");
	driver.findElement(By.id("ConfirmPassword")).sendKeys("patil@1234");
}

public void clickRegister() {

	driver.findElement(By.id("register-button")).click();
}

public void registration_should_done() {
	
	System.out.println("Registration Successfull"); 
	driver.quit();
	}

}