package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningFileUpload {
	
	WebDriver driver;
	public static void main(String[] args) {
		LearningFileUpload learningFileUpload = new LearningFileUpload();
		learningFileUpload.openWebsite("https://demo.automationtesting.in/Register.html");
		learningFileUpload.fileUpload();
	}

	public void openWebsite(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	public void fileUpload() {
		driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\yesha\\Downloads\\unqiue.png");
	}
}
