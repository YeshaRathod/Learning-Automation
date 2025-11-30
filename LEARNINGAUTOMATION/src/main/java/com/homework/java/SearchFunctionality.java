package com.homework.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class SearchFunctionality {

	WebDriver driver;
	public static void main(String[] args) {
	SearchFunctionality searchFunctionality = new SearchFunctionality();
	searchFunctionality.openWebsite("http://www.automationpractice.pl/index.php");
//	searchFunctionality.searchDress();
//	searchFunctionality.aboutLink();
//	searchFunctionality.ContactUSLink();

	}

	public void openWebsite(String url) {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void searchDress() {
	WebElement element = driver.findElement(By.id("search_query_top"));
	element.click();
	element.sendKeys("dresses");
	driver.findElement(By.name("submit_search")).click();
	}
	
	public void aboutLink() {
		WebElement element = driver.findElement(By.partialLinkText("About us"));
		element.click();
	}
	
	public void ContactUSLink() {
		WebElement element = driver.findElement(By.partialLinkText("Contact us"));
		element.click();
	}
	
}

