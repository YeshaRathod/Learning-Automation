package com.classwork.java;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningFindLinks {

	WebDriver driver;
	
	public static void main(String[] args) {
		LearningFindLinks learningFindLinks = new LearningFindLinks();
		learningFindLinks.openWebsite("https://tutorialsninja.com/demo/");
		learningFindLinks.implementFindLink();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void implementFindLink() {
		List<WebElement> lstLinks = driver.findElements(By.tagName("a"));
		System.out.println(lstLinks.size());
		for (WebElement element : lstLinks) {
			System.out.println(element.getText());
			System.out.println(element.getAttribute("href"));
		}
	}
}
