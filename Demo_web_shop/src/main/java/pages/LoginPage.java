package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

ChromeDriver driver;

public LoginPage(ChromeDriver driver){
	this.driver = driver;
}
		
	public void enterEmail() {
		driver.findElement(By.id("Email")).sendKeys("purvesh26@gmail.com");
	}

	public void enterPassword() {
		   driver.findElement(By.id("Password")).sendKeys("patil@1234");
		}
	
	public void clickRememberMe() {
		   driver.findElement(By.id("RememberMe")).click();
		}

	public void clickLoginButton() {
	    
	    driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
	}

	public void verifyLogin() throws InterruptedException {
    System.out.println("Login Successfull");
    Thread.sleep(1000);
    driver.close();
}
	
	
	
	
	//invalid login
	
	public void enterinvalidEmail() {
		driver.findElement(By.id("Email")).sendKeys("purvesh@gmail.com");
	}

	public void enterinvalidPassword() {
		   driver.findElement(By.id("Password")).sendKeys("patil@1234");
		}
	
	public void clickonRememberMe() {
		   driver.findElement(By.id("RememberMe")).click();
		}

	public void clickonLoginButton() {
	    
	    driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
	}

	public void verifyonLogin() throws InterruptedException {
    System.out.println("Login Successfull");
    Thread.sleep(1000);
    driver.close();
}
	
}