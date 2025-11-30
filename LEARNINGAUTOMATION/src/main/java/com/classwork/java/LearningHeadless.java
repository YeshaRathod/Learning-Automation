package com.classwork.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LearningHeadless {

	public static void main(String[] args) {
		LearningHeadless learningHeadless = new LearningHeadless();
		learningHeadless.openWebsite();

	}
	public void openWebsite() {
		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--headless");
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Browser is open");
		
	}
}
