package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.PageObjectManager;

public class TestContextSetUp {
	// This TestContextSetUp is the Dependency Injection class
	public WebDriver driver;// And this driver is initialized here., NOTE - We need to use the same driver
							// across all the step defs
	public String prodNameLandingPage;// This needs to be used in OffersPage and checkout page in assertion
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;

	public TestContextSetUp() throws IOException {
		testBase = new TestBase();
		pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
		genericUtils = new GenericUtils(testBase.WebDriverManager());
	}
}
