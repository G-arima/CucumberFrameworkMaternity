package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CheckOutPage;
import pageObjects.LandingPage;
import utils.TestContextSetUp;

public class CheckOutPageStepDef {
	// public String prodName_checkOutPage;
	public WebDriver driver;
	public LandingPage landingPage;
	public CheckOutPage checkOutPage;
	TestContextSetUp testContextSetUp;

	public CheckOutPageStepDef(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
		this.landingPage = testContextSetUp.pageObjectManager.getLandingPage();
		this.checkOutPage = testContextSetUp.pageObjectManager.getCheckOutPage();
	}

	
	@Then("^User proceeds to checkout and validate (.+) in checkout page$")
	public void user_proceeds_to_checkout_and_validate_name_in_checkout_page(String name) throws InterruptedException {
		
	    landingPage.bag();
	    landingPage.proceedToCheckOut();
	    testContextSetUp.genericUtils.applyWait(2000);
	    String prodNamecheckOutPage=checkOutPage.getProductName().split("-")[0].trim();
	    Assert.assertEquals(prodNamecheckOutPage,testContextSetUp.prodNameLandingPage);
	}
	@Then("verify that user has ability to apply promo code and place order in checkout page")
	public void verify_that_user_has_ability_to_apply_promo_code_and_place_order_in_checkout_page() {
	  Assert.assertTrue(checkOutPage.applyPromoCode());
	  Assert.assertTrue(checkOutPage.placeOrder());
		
	}
}
