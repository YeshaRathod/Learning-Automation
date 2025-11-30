package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningTextbox {

	WebDriver driver;

	public static void main(String[] args) {
		LearningTextbox learningTextbox = new LearningTextbox();
		learningTextbox.openWebsite("https://tutorialsninja.com/demo/");
		learningTextbox.implementTextbox();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	public void implementTextbox() {
		WebElement element = driver.findElement(By.name("search"));
		element.click();
		element.sendKeys("iphone");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		} // just for view
		element.clear();
		element.sendKeys("mac");
		System.out.println(element.getAttribute("value")); // It will print mac - returns value which is enter in
															// textbox(here searchbox) - How to get value?
		
	}
}
