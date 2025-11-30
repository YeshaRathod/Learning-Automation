package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningScroll {

	WebDriver driver;
	public static void main(String[] args) {
	LearningScroll learningScroll = new LearningScroll();
	learningScroll.openWebsite();
	learningScroll.manageScroll();
	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}
	
	public void manageScroll() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.linkText("About Us")));
		js.executeScript("arguments[0].click();", driver.findElement(By.linkText("About Us")));
	}
}
