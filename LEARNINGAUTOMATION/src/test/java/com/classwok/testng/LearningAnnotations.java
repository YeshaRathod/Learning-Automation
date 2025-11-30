package com.classwok.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LearningAnnotations {
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("User creation started here");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("Logs captured started here");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("Video recording started here");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Browser open, maximize and url enter code should be here");
	}
	
	@Test(description = "This is a testcase 1.")
	public void testCase1() {
		System.out.println("This is a test case 1");
	}
	
	@Test(description = "This is a test case 2")
	public void testCase2() {
		System.out.println("This is a test case 2");
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("Browser close code should be here");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("Video recording stopped here");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("Logs captured stopped here");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("User should deleted here");    // It will print in last
	}
}
