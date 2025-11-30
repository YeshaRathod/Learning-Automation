package cucumber_hw_step_defination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class FileUpload {
	WebDriver driver;
	
	@Given("I am opening chromebrowser and enter url {string}")
	public void i_am_opening_chromebrowser_and_enter_url(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	@Then("upload this file {string}.")
	public void upload_this_file(String string) {
	    driver.findElement(By.id("imagesrc")).sendKeys(string);
	}
	
}
