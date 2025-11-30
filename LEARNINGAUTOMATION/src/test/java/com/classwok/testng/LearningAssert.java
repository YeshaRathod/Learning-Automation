package com.classwok.testng;

import static org.testng.Assert.assertTrue;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LearningAssert {
	// test case pass or fail decision
	// 2 type - hard & soft
	
	// hard assert(mostly used) - 5 types 
	//1. assert.assertequals
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}
	
	@Test(description = "Validate search suggestion page")
	public void validateSearchSuggestion() {
	//	Assert.assertEquals(driver.getTitle(), "Your Store");
//		Assert.assertNotEquals(driver.getTitle(), "Your Store"); 
//		Assert.assertTrue(driver.getTitle().equals("Your Store"));
//		Assert.assertTrue(driver.findElement(By.name("search")).isDisplayed());
//		Assert.assertFalse(driver.findElement(By.name("search")).isDisplayed()); 	// It will fail, cause he is not expected search box there
		Assert.fail("This is a fail testcase");   // It will directly failed the test case (Ex- Try catch)
	}
}


//Xpath & css problem have to done using testng 