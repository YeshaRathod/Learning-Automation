package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningVerification {
	WebDriver driver;

	public static void main(String[] args) {
		LearningVerification learningVerification = new LearningVerification();
		learningVerification.openWebsite("https://tutorialsninja.com/demo/");
		learningVerification.implementVerification();
	}
	
	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void implementVerification() {
		System.out.println(driver.getTitle());  //Print page title - Your Store
		System.out.println(driver.getCurrentUrl());		//Print url - https://tutorialsninja.com/demo/
		
		Boolean display = driver.findElement(By.name("search")).isDisplayed();
		System.out.println(display);			//true
		
		Boolean enable = driver.findElement(By.name("search")).isEnabled();
		System.out.println(enable);				//true
		
	}
}
