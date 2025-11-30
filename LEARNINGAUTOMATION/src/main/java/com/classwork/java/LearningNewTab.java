package com.classwork.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningNewTab {

	WebDriver driver;

	public static void main(String[] args) {
		LearningNewTab learningNewTab = new LearningNewTab();
		learningNewTab.openWebsite("https://tutorialsninja.com/demo/");
		learningNewTab.openNewTab();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	public void openNewTab() {
		//driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);

	}
}



// Home work 
// Open amazon web site in edge browser with both way - headless & headed
// Open automation practice website in firefox browser using both way