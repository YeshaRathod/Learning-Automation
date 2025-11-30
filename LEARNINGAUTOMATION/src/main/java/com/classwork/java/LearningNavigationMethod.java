package com.classwork.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningNavigationMethod {

	WebDriver driver;
	
	public static void main(String[] args) throws Exception {
		LearningNavigationMethod learningNavigationMethod = new LearningNavigationMethod();
		learningNavigationMethod.openWebsite("https://tutorialsninja.com/demo/");
		learningNavigationMethod.navigationMethod();
	}
	
	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void navigationMethod() throws Exception {
//		Thread.sleep(5000); 		// Not needed in real world - it will wait for seconds which we give
//		driver.navigate().refresh();   // Refresh the page
		driver.navigate().to("https://www.amazon.in/");		
		driver.navigate().back();
		driver.navigate().forward();		//Again go to amazon website - next page
	}

}
