package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningLocators {
	WebDriver driver;

	public static void main(String[] args) {
		LearningLocators learningLocators = new LearningLocators();
		learningLocators.openWebsite("https://tutorialsninja.com/demo/");
		learningLocators.implementLocators();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void implementLocators() {
//		driver.findElement(By.name("search")).click();					//name 
//		driver.findElement(By.id("cart-total")).click();				//id	
//		driver.findElement(By.linkText("About Us")).click();			//link text - which is visible on website
		driver.findElement(By.partialLinkText("About")).click();		//partial link text 
																		//Class name - But we will not use in automation
		
	}
}
