package com.classwork.java;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningTabSwitch {

	WebDriver driver;
	public static void main(String[] args) {
		LearningTabSwitch learningTabSwitch = new LearningTabSwitch();
		learningTabSwitch.openWebsite();
		learningTabSwitch.handleTabSwitch();

	}
	
	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.automationpractice.pl/index.php");
	}
	
	public void handleTabSwitch() {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//*[@id='social_block']/ul/li[1]/a")).click();

		ArrayList<String> lstTab = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(lstTab.get(1));
		 System.out.println(driver.getTitle());
	}

}
