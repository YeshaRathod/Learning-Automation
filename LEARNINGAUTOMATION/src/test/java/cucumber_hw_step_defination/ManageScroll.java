package cucumber_hw_step_defination;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class ManageScroll {
	WebDriver driver;
	@Given("I am opening ChromeBrowser and entring Url {string}")
	public void i_am_opening_chrome_browser_and_entring_url(String Url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(Url);
	}

	@Then("scroll to the {string}")
	public void scroll_to_the(String string) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.linkText(string)));
	}

}
