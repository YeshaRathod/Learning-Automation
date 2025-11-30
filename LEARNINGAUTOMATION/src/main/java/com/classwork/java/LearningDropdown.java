package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningDropdown {

	WebDriver driver;

	public static void main(String[] args) {
		LearningDropdown learningDropdown = new LearningDropdown();
		learningDropdown.openWebsite("https://tutorialsninja.com/demo/index.php?route=product/category&path=20_27");
		learningDropdown.implementDropdown();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void implementDropdown() {
		Select dropDown = new Select(driver.findElement(By.id("input-sort")));  		// index, value, visible attribute
//		dropDown.selectByIndex(5);
//		dropDown.selectByValue("https://tutorialsninja.com/demo/index.php?route=product/category&path=20_27&sort=p.price&order=ASC");   
		dropDown.selectByVisibleText("Model (A - Z)");

	}

}
