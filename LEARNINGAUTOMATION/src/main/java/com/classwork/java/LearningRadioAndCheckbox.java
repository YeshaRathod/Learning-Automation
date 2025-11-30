package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningRadioAndCheckbox {

	WebDriver driver;

	public static void main(String[] args) {
		LearningRadioAndCheckbox learningRadioAndCheckbox = new LearningRadioAndCheckbox();
		learningRadioAndCheckbox.openWebsite();
		learningRadioAndCheckbox.implementRadioAndCheckbox();
	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
	}

	public void implementRadioAndCheckbox() {
	driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[5]/div/label[1]/input")).click();
	
  }
}