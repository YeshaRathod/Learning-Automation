package cucumber_hw_step_defination;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LearningCssSelector {

	WebDriver driver;

	@Given("I open Chromebroswer and enter URL {string}")
	public void i_open_chromebroswer_and_enter_url(String URL) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);
	}

	@When("{string} is found")
	public void is_found(String string) {
		
	}

	@Then("iPhone page should open")
	public void i_phone_page_should_open() {

	}

}
