package com.classwork.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningIFrame {

	WebDriver driver;

	public static void main(String[] args) {
		LearningIFrame learningIFrame = new LearningIFrame();
		learningIFrame.openWebsite();
		learningIFrame.implementIFrame();
	}

	public void openWebsite() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
	}
	
	public void implementIFrame() {
//		Elements inside an iFrame are not directly accessible from the main page. 
//		So this line changes Selenium’s focus from the main page → inside the frame
//		If not then it will show NoSuchElementException.
		driver.switchTo().frame(driver.findElement(By.id("singleframe")));
		
//		Selenium is inside the frame, so find path and perform action.		
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).click();
		
//		driver.switchTo().defaultContent();			If you want to go back to the main webpage:
	}

}
