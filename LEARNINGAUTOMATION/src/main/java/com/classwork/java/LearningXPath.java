package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningXPath {

	WebDriver driver;

	public static void main(String[] args) {
		LearningXPath learningXPath = new LearningXPath();
		learningXPath.openWebsite();
//		learningXPath.implementAbsoluteXpath();
		learningXPath.implementRelativeXpath();
	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}

//	2 types - Absolute xpath & Relative xpath
//	Absolute xpath we do not need to use
//	Absolute xpath starts with - / & html tag

//	Relative xpath can define using 2 ways - (1) @ & (2) //*[text()='About Us']  
//	Partial Relative Xpath - //*[contains(text(), 'About')]
//	Using operators - //input[@placeholder='Search' and @name='search']
//	input[@placeholder='Search1' or @name='search']

	public void implementAbsoluteXpath() {
		driver.findElement(By.xpath("/html/body/header/div/div/div[2]/div/input")).click();
	}

	public void implementRelativeXpath() {
		driver.findElement(By.xpath("//input[@placeholder='Search']")).click();
	}
}
