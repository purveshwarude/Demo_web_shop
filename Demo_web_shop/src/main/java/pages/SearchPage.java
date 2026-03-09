package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class SearchPage {
ChromeDriver driver;
	

public SearchPage(ChromeDriver driver) {
this.driver = driver;
}
	
//methods

public void search_visible() {
    driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[3]"));
}


public void enter_product_name_in_search_box() {
    driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
}


public void click_on_search() {
    driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[3]/form/input[2]")).click();
   
}


public void relevant_result_appear() throws InterruptedException {
    System.out.println("Result Shown");
    Thread.sleep(1000);
    driver.close();
}

}
