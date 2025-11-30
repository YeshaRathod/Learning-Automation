package com.homework.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LearningFileUpload {
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
	}
	
	@Test(description = "Learning File upload")
	public void fileUpload() {
		driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\yesha\\OneDrive\\Pictures\\nature.jpg");
	}
	
	@Test(description = "Check Radio button and checkbox")
	public void radioButtonAndCheckbox() {
		driver.findElement(By.xpath("//input[@value='FeMale']")).click();			// why any 2 of 1 is work?
//		driver.findElement(By.id("checkbox2")).click();
	}
	
//	@AfterMethod
//	public void close() {
//		driver.close();
//	}
}
