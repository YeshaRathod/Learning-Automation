package cucumber_hw_step_defination;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class IFrame {
	WebDriver driver;

	@Given("i am opening and enter URL {string}")
	public void i_am_opening_and_enter_url(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	@Then("find ifrmae and click on it")
	public void find_ifrmae_and_click_on_it() {
		driver.switchTo().frame(driver.findElement(By.id("singleframe")));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,300)");
		driver.findElement(By.xpath("//input[@type='text']")).click();

	}

}
