package com.homework.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenBrowserPracticeWebsite {
	WebDriver driver;
	
	public static void main(String[] args) {
	OpenBrowserPracticeWebsite openBrowserPracticeWebsite = new OpenBrowserPracticeWebsite();
	openBrowserPracticeWebsite.openWebsite();
	}
	
	public void openWebsite() {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("http://www.automationpractice.pl/index.php");
	}
}
