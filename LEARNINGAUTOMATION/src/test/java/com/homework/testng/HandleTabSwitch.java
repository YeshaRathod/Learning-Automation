package com.homework.testng;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleTabSwitch {
	WebDriver driver;
	
	@BeforeMethod
	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.automationpractice.pl/index.php");
	}
	
	@Test(description = "learning handling tab switch")
	public void handleTabSwitch() {
		driver.findElement(By.xpath(" //*[@id=\"social_block\"]/ul/li[2]/a")).click();
		ArrayList<String> lstList = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(lstList.get(1));
		
	}
	
	@AfterMethod
	public void close() {
		driver.close();
	}
	
}
