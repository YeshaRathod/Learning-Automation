package com.homework.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	WebDriver driver;

	public static void main(String[] args) {

		MouseHover mouseHover = new MouseHover();
		mouseHover.openWebsite("http://www.automationpractice.pl/index.php");
		mouseHover.implementMouseHover();
	}

	public void openWebsite(String url) {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	public void implementMouseHover() {
		Actions actions = new Actions(driver);
//		WebElement element = driver.findElement(By.linkText("WOMEN"));
//		System.out.println(element);
//		actions.moveToElement(element).perform();
//		System.out.println("performed");
		actions.moveToElement(driver.findElement(By.linkText("WOMEN"))).perform();    // In website it is bug 
	}
}
