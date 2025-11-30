package steps_defination;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	WebDriver driver;
	@Given("I open chromebrowser and enter URL {string}")
	public void i_open_chromebrowser_and_enter_url(String URL) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);
	}

	@When("I enter {string} in search textbox")
	public void i_enter_in_search_textbox(String search) {
		WebElement element = driver.findElement(By.name("search"));
		element.click();
		element.sendKeys(search);
	}

	@When("I click on search button")
	public void i_click_on_search_button() {
		driver.findElement(By.cssSelector("button.btn.btn-default")).click();
	}

	@Then("verify that search suggestion page should be open")
	public void verify_that_search_suggestion_page_should_be_open() {
		Assert.assertEquals(driver.getTitle(), "Search - iPhone"); 
	}
}
