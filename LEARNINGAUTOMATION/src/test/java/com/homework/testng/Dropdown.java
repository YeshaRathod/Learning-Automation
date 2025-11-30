package com.homework.testng;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Dropdown {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo");
	}

	@Test(description = "Learning dropdown using xpath")
	public void implementFindLinks() {
		List<WebElement> lstLinks = driver.findElements(By.xpath("//a"));
		for (WebElement element : lstLinks) {
			System.out.println(element.getText());
			System.out.println(element.getAttribute("href"));
		}
	}

	@AfterMethod
	public void close() {
		driver.close();
	}
}
