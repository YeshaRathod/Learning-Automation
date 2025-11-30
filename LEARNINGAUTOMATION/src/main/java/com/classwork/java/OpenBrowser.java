 package com.classwork.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) {
		OpenBrowser openBrowser = new OpenBrowser();
		openBrowser.openWebsite("https://tutorialsninja.com/demo/");
	}

	public void openWebsite(String url) {
		WebDriver driver = new ChromeDriver(); // web driver - interface not class - ctlr + mouse hover over
												// webdrive/Chromedriver
		driver.manage().window().maximize();
		driver.get(url);
	//	driver.close();  		//to close the current tab
	//	driver.quit();			// It will close all the open tabs
	}
	
	
}
