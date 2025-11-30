package com.classwork.java;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearningWait {

	WebDriver driver;
	public static void main(String[] args) {
		LearningWait learningWait = new LearningWait();
		learningWait.openWebsite();
		learningWait.checkUsername();
	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
	}

	public void checkUsername() {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		
		//Explicit wait - Only locator specific
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.name("username")));
		
		driver.findElement(By.name("username")).click();
	}
}
