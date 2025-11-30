package com.homework.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class OpenFirefoxPracticeWebsiteHeadlessWay {

	WebDriver driver;
	public static void main(String[] args) {
		OpenFirefoxPracticeWebsiteHeadlessWay openFirefoxPracticeWebsiteHeadlessWay = new OpenFirefoxPracticeWebsiteHeadlessWay();
		openFirefoxPracticeWebsiteHeadlessWay.openWebsite();
	}
	public void openWebsite() {
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--headless");
		driver = new FirefoxDriver(options);
		driver.get("http://www.automationpractice.pl/index.php");
		System.out.println("Web opened");
	}
}
