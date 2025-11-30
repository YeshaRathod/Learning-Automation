package com.homework.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHover {
	WebDriver driver;

	@BeforeMethod
	private void pub() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}

	@Test(description = "Implement mouse hover")
	private void mouseHover() {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.linkText("Laptops & Notebooks"))).perform();
	}
	@AfterMethod
	public void close() {
		driver.close();
	}
}
