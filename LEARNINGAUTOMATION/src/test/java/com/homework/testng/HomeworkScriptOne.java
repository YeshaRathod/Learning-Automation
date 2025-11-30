package com.homework.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeworkScriptOne {
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=product/category&path=20_27/");
	}
	
	@Test(description = "Learning dropdown using xpath")
	public void implememtDropdown() {
		Select dropdown = new Select(driver.findElement(By.xpath("//select[@id='input-sort']")));
		dropdown.selectByIndex(2);
	}
	
	@Test (description = "Learning navigation method")
	public void navigationMethod() {
		driver.navigate().to("https://www.flipkart.com/");
		driver.navigate().back();
	}
	
	@Test(description = "Learning new tab")
	private void newTab() {
//		driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);
	}
	
//	@AfterMethod
//	public void close() {
//		driver.close();
//	}
}
