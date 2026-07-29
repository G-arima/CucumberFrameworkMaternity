package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetUp;

public class OffersPageStepDef 
{
	public WebDriver driver;
	public String offersPageProdName;
	public LandingPage landingPage;
	public OffersPage offersPage;
	TestContextSetUp testContextSetUp;
	PageObjectManager pageObjectManager;

	// Single Responsibilty principle- This class is only responsible for handling
	// the Offers page related stuff
	// loosly coupled- the classes should be loosly coupled that means maintainance
	// should be allowed in classes in the future, we introduced the concept of the
	// dependency injection, put the common variables in a class and then created
	// the constructor of the various step def classes, creating the object of that
	// common variable class and with the object reference call common variables
	// declared in utils package class kept in src/test/java folder,
	// which means if the classes are loosly coupled then moving the methods from
	// one class to another is possible without any failures
	public OffersPageStepDef(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
	this.landingPage = testContextSetUp.pageObjectManager.getLandingPage();
	this.offersPage = testContextSetUp.pageObjectManager.getOffersPage();
	}

	public void switchToOffersPage() {

		
		landingPage.goToOffersLink();
		testContextSetUp.genericUtils.switchToChildWindow();

	}

	@Then("^User searches with same (.+) shortname in the Offers page$")
	public void user_searches_with_same_shortname_in_the_offers_page(String shortname) throws InterruptedException {
		switchToOffersPage();
		offersPage.searchProd(shortname);
		testContextSetUp.genericUtils.applyWait(1000);
		offersPageProdName = offersPage.getProdName();
         
	}

	@Then("User verifies that product name in Offers page is same as landing page")
	public void user_verifies_that_product_name_in_Offers_page_is_same_as_landing_page() {
		Assert.assertEquals(offersPageProdName, testContextSetUp.prodNameLandingPage);

	}
}
