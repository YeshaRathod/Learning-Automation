package com.homework.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OpenHeadlessWay {
	WebDriver driver;
	
	@BeforeMethod
	@Test(description = "Open website in Headless way")
	public void openHeadlessWay() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		WebDriver driver = new ChromeDriver();
		System.out.println("broswer opended");
	}
}
