package com.classwork.java;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningCSS {

	WebDriver driver;

	public static void main(String[] args) {
		LearningCSS learningCSS = new LearningCSS();
		learningCSS.openWebsite();
		learningCSS.implementCSS();

	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	}

//	Rule 1 - If we have to use ID attribute value, then put the # sign first, and then its value.
//	Rule 2 - If we have to use class attribute value, then put the . (dot) sign first, and replace the space with dot(.).
//	Rule 3 - Tag name[attribute = 'attribute_value']
//	Rule 4 - Parent-child relationship, Parent > Child 
//	usage - more then one locators
//	ex- ul.nav.navbar-nav > li > a

	public void implementCSS() {
//		driver.findElement(By.cssSelector("#cart-total")).click();
//		driver.findElement(By.cssSelector("button.btn.btn-default"));

//		driver.findElement(By.cssSelector("input[placeholder='Search']")).click();

		List<WebElement> lstCategory = driver.findElements(By.cssSelector("h4 > a"));
		for (WebElement element : lstCategory) {
			String categories = element.getText();
			if (categories.equals("iPhone")) {
				element.click();
				break;
			} else {
				System.out.println(categories);
			}
		}

	}
}
