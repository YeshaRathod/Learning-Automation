package com.homework.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LearnIFrame {

	WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
	}
	
	@Test(description = "Learning iFrame using xpath")
	public void implementIframe() {
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='singleframe']")));
		driver.findElement(By.xpath("//div[@class='col-xs-6 col-xs-offset-5']")).click();
	}
	@AfterMethod
	public void close() {
		driver.close();
	}
}
