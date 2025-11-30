package com.classwok.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LearningFirstScript {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}

//	@Test(description = "search box test case", invocationCount = 3)  It will run same test case 3 times

	@Test(description = "search box test case")
	public void searchBox() {
		WebElement element = driver.findElement(By.name("search"));
		element.click();
		element.sendKeys("mac");
	}

	@Test(description = "search button", dependsOnMethods = "searchBox") // Depends on above test case - search box test
																			// case... If above test case is fail then
																			// this test case will be skip
	public void clickSearchButton() {
		driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg")).click();
	}

//	@AfterMethod
//	public void browserClose() {
//		driver.close();
//	}
}
