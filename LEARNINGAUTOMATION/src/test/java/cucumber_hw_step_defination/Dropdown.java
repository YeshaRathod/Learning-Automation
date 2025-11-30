package cucumber_hw_step_defination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Dropdown {
	WebDriver driver;
	@Given("I am opening chromebrowser and enter URL {string}")
	public void i_am_opening_chromebrowser_and_enter_url(String URL) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);
	}
	
	@When("I am clicking on dropdown and select {string} from dropdown")
	public void i_am_clicking_on_dropdown_and_select_from_dropdown(String string) {
		   Select dropdown = new Select(driver.findElement(By.id("input-sort")));
		   dropdown.selectByVisibleText(string);
	}

	@Then("it should open that page")
	public void it_should_open_that_page() {
	    System.out.println(driver.getTitle());
	}
}
