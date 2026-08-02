package stepDefinitions;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetUp;

public class LandingPageStepDef 
{
	public WebDriver driver;// And this driver is initialized here., NOTE - We need to use the same driver
							// across all the step defs
	public LandingPage landingPage;
	public String prodNameLandingPage;
	TestContextSetUp testContextSetUp;
	PageObjectManager pageObjectManager;
	Logger log=LoggerFactory.getLogger(LandingPageStepDef.class);

	// How to change the state of the variable from one Step Definition to another
	// Step Definition?
	// Since right now driver is in assigned state in landing page and
	// prodNameLandingPage variable is in assigned state only in the landing page,
	// so how to use these in another step definition??
	// How to implement the dependency injection into the cucumber framework
	public LandingPageStepDef(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
		this.landingPage = testContextSetUp.pageObjectManager.getLandingPage();
	}

	@Given("User is on the GreenKart landing page")
	public void user_is_on_the_green_kart_landing_page() throws IOException {
		//testContextSetUp.testBase.WebDriverManager();
		//landingPage.getTitle();
		Assert.assertTrue(landingPage.getTitle().contains("GreenKart"));
	}

	@When("^User searches with shortname as (.+) and extracted actual product name$")
	public void user_searches_with_shortname_as_and_extracted_actual_product_name(String shortname)
			throws InterruptedException {

		landingPage.searchItem(shortname);
		testContextSetUp.genericUtils.applyWait(1000);
		testContextSetUp.prodNameLandingPage = landingPage.getProductName().split("-")[0].trim();
		//System.out.println("Shortname:" + shortname);
		log.info("The extracted text of the desired product is : " + testContextSetUp.prodNameLandingPage);
	}
	@When("User adds {string} items of the selected product to the cart")
	public void user_adds_items_of_the_selected_product_to_the_cart(String quantity) {
	    landingPage.incrementQuantity(Integer.parseInt(quantity));
	    landingPage.addToCart();
	}
}
