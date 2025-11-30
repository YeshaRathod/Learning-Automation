package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LearningMouseHover {

	WebDriver driver;

	public static void main(String[] args) {
		LearningMouseHover learningMouseHover = new LearningMouseHover();
		learningMouseHover.openWebsite("https://tutorialsninja.com/demo/");
		learningMouseHover.implementMouseHover();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void implementMouseHover() {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.linkText("Desktops"))).perform();
	}

}
